package juego.logica;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class EnemigoMatematica extends Enemigo {

    public EnemigoMatematica(int x, int y) {
        super(x, y, 32, 32, "enemigo1", 1, 2, 100);
    }

    @Override
    public void actualizar() {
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
    }

    @Override
    public void dibujar(GraphicsContext g, GestorImagenes gestor, int camaraY) {
        super.dibujar(g, gestor, camaraY);
        g.setFill(Color.WHITE);
        g.setFont(Font.font("Arial", FontWeight.BOLD, 11));
        g.fillText("MAT", x + 5, y - camaraY + 20);
    }
}
