package juego.logica;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class BossPOO extends Enemigo {

    private int vidaMaxima;
    private int direccion;
    private int limiteDerecho;
    private int esperaDisparo;
    private int esperaInvocacion;

    public BossPOO(int x, int y, int limiteDerecho) {
        super(x, y, 96, 96, "boss_poo", 35, 2, 2000);
        this.vidaMaxima = vida;
        this.limiteDerecho = limiteDerecho;
        direccion = 1;
        esperaDisparo = 70;
        esperaInvocacion = 240;
    }

    @Override
    public void actualizar() {
        x = x + velocidad * direccion;
        if (x <= 0) {
            x = 0;
            direccion = 1;
        }
        if (x + ancho >= limiteDerecho) {
            x = limiteDerecho - ancho;
            direccion = -1;
        }
        if (vida <= vidaMaxima / 2) {
            velocidad = 3;
        }
        if (esperaDisparo > 0) {
            esperaDisparo = esperaDisparo - 1;
        }
        if (esperaInvocacion > 0) {
            esperaInvocacion = esperaInvocacion - 1;
        }
    }

    @Override
    public ProyectilEnemigo disparar() {
        if (esperaDisparo == 0) {
            if (vida <= vidaMaxima / 2) {
                esperaDisparo = 50;
            } else {
                esperaDisparo = 70;
            }
            return new ProyectilEnemigo(getCentroX() - 11, y + alto, objetivoX, objetivoY, 5);
        }
        return null;
    }

    @Override
    public Enemigo invocar() {
        if (esperaInvocacion == 0) {
            esperaInvocacion = 240;
            return new EnemigoMatematica(getCentroX() - 16, y + alto + 4);
        }
        return null;
    }

    @Override
    public void actualizar(Jugador jugador, MapaTiles mapa, int[][] distancias) {
        actualizar(jugador);
    }

    @Override
    public void dibujar(GraphicsContext g, GestorImagenes gestor, int camaraY) {
        super.dibujar(g, gestor, camaraY);
        int yPantalla = y - camaraY;
        int anchoVida = ancho * vida / vidaMaxima;
        g.setFill(Color.DARKGRAY);
        g.fillRect(x, yPantalla - 14, ancho, 8);
        g.setFill(Color.RED);
        g.fillRect(x, yPantalla - 14, anchoVida, 8);
        g.setStroke(Color.WHITE);
        g.setLineWidth(1);
        g.strokeRect(x, yPantalla - 14, ancho, 8);
        g.setFill(Color.WHITE);
        g.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        g.fillText("POO", x + 34, yPantalla - 18);
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }
}
