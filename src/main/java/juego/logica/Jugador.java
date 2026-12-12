package juego.logica;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Jugador extends ObjetoJuego {

    private int velocidad;
    private int vidas;
    private int puntos;
    private boolean arriba;
    private boolean abajo;
    private boolean izquierda;
    private boolean derecha;
    private boolean disparando;
    private int esperaDisparo;
    private int tiempoInvulnerable;
    private boolean escudo;
    private int tiempoTriple;
    private boolean modoDios;

    public Jugador(int x, int y) {
        super(x, y, 32, 32, "jugador");
        velocidad = 4;
        vidas = 4;
        puntos = 0;
        esperaDisparo = 0;
        tiempoInvulnerable = 0;
        escudo = false;
        tiempoTriple = 0;
        modoDios = false;
    }

    @Override
    public void actualizar() {
        if (esperaDisparo > 0) {
            esperaDisparo = esperaDisparo - 1;
        }
        if (tiempoInvulnerable > 0) {
            tiempoInvulnerable = tiempoInvulnerable - 1;
        }
        if (tiempoTriple > 0) {
            tiempoTriple = tiempoTriple - 1;
        }
    }

    public boolean recibirGolpe() {
        if (tiempoInvulnerable > 0 || modoDios) {
            return false;
        }
        if (escudo) {
            escudo = false;
            tiempoInvulnerable = 60;
            return false;
        }
        vidas = vidas - 1;
        tiempoInvulnerable = 90;
        return true;
    }

    public boolean esInvulnerable() {
        return tiempoInvulnerable > 0;
    }

    @Override
    public void dibujar(GraphicsContext g, GestorImagenes gestor, int camaraY) {
        if (tiempoInvulnerable > 0 && (tiempoInvulnerable / 6) % 2 == 0) {
            return;
        }
        super.dibujar(g, gestor, camaraY);
        int yPantalla = y - camaraY;
        if (escudo) {
            g.setFill(Color.rgb(80, 160, 255, 0.25));
            g.fillOval(x - 8, yPantalla - 8, ancho + 16, alto + 16);
            g.setStroke(Color.rgb(120, 200, 255));
            g.setLineWidth(2);
            g.strokeOval(x - 8, yPantalla - 8, ancho + 16, alto + 16);
        }
        if (modoDios) {
            g.setStroke(Color.GOLD);
            g.setLineWidth(2);
            g.strokeOval(x - 4, yPantalla - 4, ancho + 8, alto + 8);
        }
    }

    public void activarEscudo() {
        escudo = true;
    }

    public void activarTriple(int tiempo) {
        tiempoTriple = tiempo;
    }

    public boolean tieneEscudo() {
        return escudo;
    }

    public boolean tieneTriple() {
        return tiempoTriple > 0;
    }

    public int getTiempoTriple() {
        return tiempoTriple;
    }

    public void setModoDios(boolean valor) {
        modoDios = valor;
    }

    public boolean esModoDios() {
        return modoDios;
    }

    public void mover(MapaTiles mapa, int limiteArriba, int limiteAbajo) {
        int dx = 0;
        int dy = 0;
        if (arriba) {
            dy = dy - velocidad;
        }
        if (abajo) {
            dy = dy + velocidad;
        }
        if (izquierda) {
            dx = dx - velocidad;
        }
        if (derecha) {
            dx = dx + velocidad;
        }

        int anteriorX = x;
        x = x + dx;
        if (x < 0) {
            x = 0;
        }
        if (x + ancho > mapa.getAnchoPixeles()) {
            x = mapa.getAnchoPixeles() - ancho;
        }
        if (mapa.hayMuro(getBounds())) {
            x = anteriorX;
        }

        int anteriorY = y;
        y = y + dy;
        if (y < limiteArriba) {
            y = limiteArriba;
        }
        if (y + alto > limiteAbajo) {
            y = limiteAbajo - alto;
        }
        if (mapa.hayMuro(getBounds())) {
            y = anteriorY;
        }
    }

    public Bala disparar() {
        if (disparando && esperaDisparo == 0) {
            esperaDisparo = 10;
            return new Bala(getCentroX() - 4, y + alto - 14);
        }
        return null;
    }

    public void setArriba(boolean valor) {
        arriba = valor;
    }

    public void setAbajo(boolean valor) {
        abajo = valor;
    }

    public void setIzquierda(boolean valor) {
        izquierda = valor;
    }

    public void setDerecha(boolean valor) {
        derecha = valor;
    }

    public void setDisparando(boolean valor) {
        disparando = valor;
    }

    public void sumarVidas(int cantidad) {
        vidas = vidas + cantidad;
    }

    public void perderVida() {
        vidas = vidas - 1;
    }

    public void sumarPuntos(int cantidad) {
        puntos = puntos + cantidad;
    }

    public int getVidas() {
        return vidas;
    }

    public int getPuntos() {
        return puntos;
    }
}
