package juego.logica;

public class Enemigo extends ObjetoJuego {

    protected int vida;
    protected int velocidad;
    protected int puntos;
    protected int objetivoX;
    protected int objetivoY;
    protected int jugadorX;
    protected int tiempoDesvio;
    protected int direccionDesvio;
    protected int jugadorY;

    public Enemigo(int x, int y, int ancho, int alto, String imagenKey, int vida, int velocidad, int puntos) {
        super(x, y, ancho, alto, imagenKey);
        this.vida = vida;
        this.velocidad = velocidad;
        this.puntos = puntos;
        this.objetivoX = x;
        this.objetivoY = y;
        this.jugadorX = x;
        this.jugadorY = y;
        this.tiempoDesvio = 0;
        this.direccionDesvio = 1;
    }

    public Enemigo(int x, int y) {
        this(x, y, 32, 32, "enemigo1", 1, 2, 100);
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

    public void actualizar(Jugador jugador) {
        jugadorX = jugador.getCentroX();
        jugadorY = jugador.getCentroY();
        objetivoX = jugadorX;
        objetivoY = jugadorY;
        actualizar();
    }

    public void actualizar(Jugador jugador, MapaTiles mapa) {
        jugadorX = jugador.getCentroX();
        jugadorY = jugador.getCentroY();
        objetivoX = jugadorX;
        objetivoY = jugadorY;
        int anteriorX = x;
        int anteriorY = y;
        boolean estabaEnMuro = mapa.hayMuro(getBounds());
        if (tiempoDesvio > 0 && !estabaEnMuro) {
            desviarse(mapa);
            return;
        }
        actualizar();
        if (estabaEnMuro || !mapa.hayMuro(getBounds())) {
            return;
        }
        int nuevoX = x;
        int nuevoY = y;
        y = anteriorY;
        if (x != anteriorX && !mapa.hayMuro(getBounds())) {
            return;
        }
        x = anteriorX;
        y = nuevoY;
        if (y != anteriorY && !mapa.hayMuro(getBounds())) {
            return;
        }
        y = anteriorY;
        tiempoDesvio = 60;
        direccionDesvio = direccionDesvio * -1;
    }

    private void desviarse(MapaTiles mapa) {
        tiempoDesvio = tiempoDesvio - 1;
        int anteriorX = x;
        x = x + velocidad * direccionDesvio;
        if (mapa.hayMuro(getBounds())) {
            x = anteriorX;
            direccionDesvio = direccionDesvio * -1;
        }
        int anteriorY = y;
        if (jugadorY < getCentroY()) {
            y = y - velocidad;
        } else if (jugadorY > getCentroY()) {
            y = y + velocidad;
        }
        if (mapa.hayMuro(getBounds())) {
            y = anteriorY;
        }
    }

    public void separarDe(Enemigo otro, MapaTiles mapa) {
        int anteriorX = x;
        int anteriorY = y;
        if (getCentroX() < otro.getCentroX()) {
            x = x - 2;
        } else {
            x = x + 2;
        }
        if (getCentroY() < otro.getCentroY()) {
            y = y - 2;
        } else {
            y = y + 2;
        }
        if (mapa.hayMuro(getBounds())) {
            x = anteriorX;
            y = anteriorY;
        }
    }

    public void recibirDanio(int danio) {
        vida = vida - danio;
        if (vida <= 0) {
            desactivar();
        }
    }

    public ProyectilEnemigo disparar() {
        return null;
    }

    public Enemigo invocar() {
        return null;
    }

    public int getVida() {
        return vida;
    }

    public int getPuntos() {
        return puntos;
    }
}
