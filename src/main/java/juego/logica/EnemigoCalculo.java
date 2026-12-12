package juego.logica;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class EnemigoCalculo extends Enemigo {

    private int contador;
    private int direccionZigzag;

    public EnemigoCalculo(int x, int y) {
        super(x, y, 32, 32, "enemigo2", 2, 3, 200);
        contador = 0;
        direccionZigzag = 1;
    }

    @Override
    public void actualizar() {
        contador = contador + 1;
        if (contador >= 20) {
            contador = 0;
            direccionZigzag = direccionZigzag * -1;
        }
        if (objetivoX > getCentroX() + 4) {
            x = x + velocidad;
        } else if (objetivoX < getCentroX() - 4) {
            x = x - velocidad;
        } else {
            x = x + direccionZigzag * 2;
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
        int yPantalla = y - camaraY;
        g.setFill(Color.WHITE);
        g.setFont(Font.font("Arial", FontWeight.BOLD, 11));
        g.fillText("CAL", x + 5, yPantalla + 20);
        g.setFill(Color.LIMEGREEN);
        for (int i = 0; i < vida; i++) {
            g.fillRect(x + i * 8, yPantalla - 6, 6, 4);
        }
    }
}
