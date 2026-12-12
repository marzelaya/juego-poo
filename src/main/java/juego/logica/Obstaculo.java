package juego.logica;

public class Obstaculo extends ObjetoJuego {

    private int resistencia;

    public Obstaculo(int x, int y, int resistencia) {
        super(x, y, 40, 40, "obstaculo");
        this.resistencia = resistencia;
    }

    public Obstaculo(int x, int y) {
        this(x, y, 3);
    }

    @Override
    public void actualizar() {
    }

    public void recibirImpacto() {
        resistencia = resistencia - 1;
        if (resistencia <= 0) {
            desactivar();
        }
    }
}
