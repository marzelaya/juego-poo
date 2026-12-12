package juego.logica;

public class Enemigo extends ObjetoJuego {

    protected int vida;
    protected int velocidad;
    protected int puntos;
    protected int objetivoX;
    protected int objetivoY;
    protected int tiempoRodeo;
    protected int direccionRodeo;

    public Enemigo(int x, int y, int ancho, int alto, String imagenKey, int vida, int velocidad, int puntos) {
        super(x, y, ancho, alto, imagenKey);
        this.vida = vida;
        this.velocidad = velocidad;
        this.puntos = puntos;
        this.objetivoX = x;
        this.objetivoY = y;
        this.tiempoRodeo = 0;
        this.direccionRodeo = 1;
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
        objetivoX = jugador.getCentroX();
        objetivoY = jugador.getCentroY();
        actualizar();
    }

    public void actualizar(Jugador jugador, MapaTiles mapa) {
        int anteriorX = x;
        int anteriorY = y;
        boolean estabaEnMuro = mapa.hayMuro(getBounds());
        if (tiempoRodeo > 0 && !estabaEnMuro) {
            rodear(jugador, mapa);
            return;
        }
        actualizar(jugador);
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
        x = anteriorX;
        y = anteriorY;
        if (nuevoX < anteriorX) {
            direccionRodeo = -1;
        } else if (nuevoX > anteriorX) {
            direccionRodeo = 1;
        }
        tiempoRodeo = 45;
    }

    private void rodear(Jugador jugador, MapaTiles mapa) {
        tiempoRodeo = tiempoRodeo - 1;
        int paso = velocidad;
        if (paso < 2) {
            paso = 2;
        }
        int anteriorX = x;
        x = x + paso * direccionRodeo;
        if (mapa.hayMuro(getBounds())) {
            x = anteriorX;
            direccionRodeo = direccionRodeo * -1;
        }
        int anteriorY = y;
        if (jugador.getCentroY() > getCentroY()) {
            y = y + paso;
        } else if (jugador.getCentroY() < getCentroY()) {
            y = y - paso;
        }
        if (mapa.hayMuro(getBounds())) {
            y = anteriorY;
        } else if (y != anteriorY) {
            tiempoRodeo = 0;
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
