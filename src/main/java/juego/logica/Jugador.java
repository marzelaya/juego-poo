package juego.logica;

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

    public Jugador(int x, int y) {
        super(x, y, 32, 32, "jugador");
        velocidad = 4;
        vidas = 3;
        puntos = 0;
        esperaDisparo = 0;
    }

    @Override
    public void actualizar() {
        if (esperaDisparo > 0) {
            esperaDisparo = esperaDisparo - 1;
        }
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
            esperaDisparo = 12;
            return new Bala(getCentroX() - 4, y - 14);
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
