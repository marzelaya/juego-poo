package juego.logica;

import java.awt.Rectangle;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public abstract class ObjetoJuego {

    public int x;
    public int y;
    public int ancho;
    public int alto;
    public String imagenKey;
    public boolean activo;

    public ObjetoJuego(int x, int y, int ancho, int alto, String imagenKey) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.imagenKey = imagenKey;
        this.activo = true;
    }

    public ObjetoJuego(int x, int y, String imagenKey) {
        this(x, y, 32, 32, imagenKey);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, ancho, alto);
    }

    public abstract void actualizar();

    public void dibujar(GraphicsContext g, GestorImagenes gestor, int camaraY) {
        Image imagen = gestor.getImagen(imagenKey);
        int yPantalla = y - camaraY;
        if (imagen != null) {
            g.drawImage(imagen, x, yPantalla, ancho, alto);
        } else {
            g.setFill(Color.MAGENTA);
            g.fillRect(x, yPantalla, ancho, alto);
        }
    }

    public boolean colisionaCon(ObjetoJuego otro) {
        return getBounds().intersects(otro.getBounds());
    }

    public boolean estaActivo() {
        return activo;
    }

    public void desactivar() {
        activo = false;
    }

    public int getCentroX() {
        return x + ancho / 2;
    }

    public int getCentroY() {
        return y + alto / 2;
    }
}
