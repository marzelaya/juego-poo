package juego.logica;

public class Bala extends ObjetoJuego {

    private int velocidad;

    public Bala(int x, int y, int velocidad) {
        super(x, y, 8, 14, "bala");
        this.velocidad = velocidad;
    }

    public Bala(int x, int y) {
        this(x, y, 10);
    }

    @Override
    public void actualizar() {
        y = y - velocidad;
    }
}
