package juego.logica;

public class Enemigo extends ObjetoJuego {

    protected int vida;
    protected int velocidad;
    protected int puntos;
    protected int objetivoX;
    protected int objetivoY;

    public Enemigo(int x, int y, int ancho, int alto, String imagenKey, int vida, int velocidad, int puntos) {
        super(x, y, ancho, alto, imagenKey);
        this.vida = vida;
        this.velocidad = velocidad;
        this.puntos = puntos;
        this.objetivoX = x;
        this.objetivoY = y;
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
