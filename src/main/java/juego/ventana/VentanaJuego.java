package juego.ventana;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import juego.logica.Juego;

public class VentanaJuego extends Application {

    private Juego juego;
    private GraphicsContext graficos;
    private boolean[] teclas;

    @Override
    public void start(Stage ventana) {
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

        ventana.setTitle("Juego POO");
        ventana.setScene(escena);
        ventana.setResizable(false);
        ventana.show();

        AnimationTimer ciclo = new AnimationTimer() {
            @Override
            public void handle(long ahora) {
                juego.actualizar(teclas);
                juego.pintar(graficos);
            }
        };
        ciclo.start();
    }
}
