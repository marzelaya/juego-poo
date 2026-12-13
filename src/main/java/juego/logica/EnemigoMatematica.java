package juego.logica;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class EnemigoMatematica extends Enemigo {

    public EnemigoMatematica(int x, int y) {
        super(x, y, 32, 32, "enemigo1", 1, 2, 100);
    }

    @Override
    public void dibujar(GraphicsContext g, GestorImagenes gestor, int camaraY) {
        super.dibujar(g, gestor, camaraY);
        g.setFill(Color.LIMEGREEN);
        for (int i = 0; i < vida; i++) {
            g.fillRect(x + i * 8, y - camaraY - 6, 6, 4);
        }
    }
}
