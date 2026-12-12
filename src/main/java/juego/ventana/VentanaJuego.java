package juego.ventana;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.TextInputDialog;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import juego.logica.Juego;

public class VentanaJuego extends Application {

    private Juego juego;
    private GraphicsContext graficos;
    private boolean[] teclas;
    private AnimationTimer ciclo;
    private Stage ventanaPrincipal;
    private boolean dialogoAbierto;

    @Override
    public void start(Stage ventana) {
        ventanaPrincipal = ventana;
        juego = new Juego();
        teclas = new boolean[KeyCode.values().length];

        Canvas lienzo = new Canvas(Juego.ANCHO, Juego.ALTO);
        graficos = lienzo.getGraphicsContext2D();
        Group raiz = new Group();
        raiz.getChildren().add(lienzo);
        Scene escena = new Scene(raiz, Juego.ANCHO, Juego.ALTO);

        escena.setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent evento) {
                teclas[evento.getCode().ordinal()] = true;
            }
        });

        escena.setOnKeyReleased(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent evento) {
                teclas[evento.getCode().ordinal()] = false;
            }
        });

        lienzo.setOnMouseClicked(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent evento) {
                juego.clic(evento.getX(), evento.getY());
            }
        });

        ventana.setTitle("Sobreviviendo a Sistemas UNAH");
        ventana.setScene(escena);
        ventana.setResizable(false);
        ventana.show();

        ciclo = new AnimationTimer() {
            @Override
            public void handle(long ahora) {
                juego.actualizar(teclas);
                juego.pintar(graficos);
                if (juego.necesitaNombre() && !dialogoAbierto) {
                    pedirNombre();
                }
            }
        };
        ciclo.start();
    }

    private void pedirNombre() {
        dialogoAbierto = true;
        ciclo.stop();
        Platform.runLater(new Runnable() {
            @Override
            public void run() {
                TextInputDialog dialogo = new TextInputDialog("Jugador");
                dialogo.initOwner(ventanaPrincipal);
                dialogo.setTitle("Nuevo record");
                dialogo.setHeaderText("¡Entraste al Top 10 con " + juego.getPuntos() + " puntos!");
                dialogo.setContentText("Escribe tu nombre:");
                dialogo.showAndWait();
                String nombre = dialogo.getResult();
                juego.registrarRecord(nombre);
                for (int i = 0; i < teclas.length; i++) {
                    teclas[i] = false;
                }
                dialogoAbierto = false;
                ciclo.start();
            }
        });
    }
}
