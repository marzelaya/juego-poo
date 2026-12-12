package juego.logica;

public class Item extends ObjetoJuego {

    private String tipo;
    private int valor;

    public Item(int x, int y, String tipo, int valor) {
        super(x, y, 24, 24, "item_" + tipo);
        this.tipo = tipo;
        this.valor = valor;
    }

    public Item(int x, int y, String tipo) {
        this(x, y, tipo, 0);
        if (tipo.equals("cafe")) {
            valor = 1;
        } else {
            valor = 50;
        }
    }

    @Override
    public void actualizar() {
    }

    public void aplicar(Jugador jugador) {
        if (tipo.equals("cafe")) {
            jugador.sumarVidas(valor);
        } else if (tipo.equals("escudo")) {
            jugador.activarEscudo(300);
        } else if (tipo.equals("triple")) {
            jugador.activarTriple(600);
        } else {
            jugador.sumarPuntos(valor);
        }
        desactivar();
    }

    public String getTipo() {
        return tipo;
    }
}
