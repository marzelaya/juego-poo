package juego.logica;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class EnemigoFisica extends Enemigo {

    private static final int DISTANCIA_EMBESTIDA = 160;

    private boolean embistiendo;
    private int esperaDisparo;

    public EnemigoFisica(int x, int y) {
        super(x, y, 36, 36, "enemigo3", 3, 2, 300);
        embistiendo = false;
        esperaDisparo = 90;
    }

    @Override
    public void actualizar() {
        int distanciaX = objetivoX - getCentroX();
        int distanciaY = objetivoY - getCentroY();
        int distancia = (int) Math.sqrt(distanciaX * distanciaX + distanciaY * distanciaY);
        if (distancia < DISTANCIA_EMBESTIDA) {
            embistiendo = true;
            velocidad = 5;
        } else {
            embistiendo = false;
            velocidad = 2;
        }
        if (objetivoX > getCentroX()) {
            x = x + velocidad;
        } else if (objetivoX < getCentroX()) {
            x = x - velocidad;
        }
        if (objetivoY > getCentroY()) {
            y = y + velocidad;
        } else if (objetivoY < getCentroY()) {
            y = y - velocidad;
        }
        if (esperaDisparo > 0) {
            esperaDisparo = esperaDisparo - 1;
        }
    }

    @Override
    public ProyectilEnemigo disparar() {
        if (esperaDisparo == 0 && !embistiendo) {
            esperaDisparo = 120;
            return new ProyectilEnemigo(getCentroX() - 5, getCentroY(), objetivoX, objetivoY, 4);
        }
        return null;
    }

    @Override
    public void dibujar(GraphicsContext g, GestorImagenes gestor, int camaraY) {
        super.dibujar(g, gestor, camaraY);
        int yPantalla = y - camaraY;
        if (embistiendo) {
            g.setStroke(Color.RED);
            g.setLineWidth(2);
            g.strokeRect(x - 2, yPantalla - 2, ancho + 4, alto + 4);
        }
        g.setFill(Color.WHITE);
        g.setFont(Font.font("Arial", FontWeight.BOLD, 11));
        g.fillText("FIS", x + 9, yPantalla + 22);
        g.setFill(Color.LIMEGREEN);
        for (int i = 0; i < vida; i++) {
            g.fillRect(x + i * 8, yPantalla - 6, 6, 4);
        }
    }
}
