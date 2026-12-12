package juego;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;

public abstract class ObjetoJuego {

    protected int x;
    protected int y;
    protected int ancho;
    protected int alto;
    protected String imagenKey;
    protected boolean activo;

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

    public void dibujar(Graphics g, GestorImagenes gestor, int camaraY) {
        Image imagen = gestor.getImagen(imagenKey);
        int yPantalla = y - camaraY;
        if (imagen != null) {
            g.drawImage(imagen, x, yPantalla, ancho, alto, null);
        } else {
            g.setColor(Color.MAGENTA);
            g.fillRect(x, yPantalla, ancho, alto);
        }
    }

    public void dibujar(Graphics g, GestorImagenes gestor) {
        dibujar(g, gestor, 0);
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

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }

    public int getCentroX() {
        return x + ancho / 2;
    }

    public int getCentroY() {
        return y + alto / 2;
    }
}
