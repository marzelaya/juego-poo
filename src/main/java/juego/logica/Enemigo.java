package juego.logica;

public class Enemigo extends ObjetoJuego {

    protected int vida;
    protected int velocidad;
    protected int puntos;
    protected int objetivoX;
    protected int objetivoY;
    protected int tiempoAturdido;
    protected int jugadorX;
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

    public void actualizar(Jugador jugador, MapaTiles mapa, int[][] distancias) {
        if (tiempoAturdido > 0) {
            tiempoAturdido = tiempoAturdido - 1;
            return;
        }
        jugadorX = jugador.getCentroX();
        jugadorY = jugador.getCentroY();
        elegirObjetivo(mapa, distancias);
        int anteriorX = x;
        int anteriorY = y;
        boolean estabaEnMuro = mapa.hayMuro(getBounds());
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
        x = anteriorX;
        y = anteriorY;
    }

    private void elegirObjetivo(MapaTiles mapa, int[][] distancias) {
        objetivoX = jugadorX;
        objetivoY = jugadorY;
        int tamano = mapa.getTamanoTile();
        if (getCentroY() < 0 || getCentroX() < 0) {
            return;
        }
        int fila = getCentroY() / tamano;
        int columna = getCentroX() / tamano;
        if (fila >= mapa.getFilas() || columna >= mapa.getColumnas()) {
            return;
        }
        if (mapa.hayMuro(getBounds()) || distancias[fila][columna] <= 1) {
            return;
        }
        int[] cambioFila = {-1, 1, 0, 0};
        int[] cambioColumna = {0, 0, -1, 1};
        int mejor = distancias[fila][columna];
        for (int i = 0; i < 4; i++) {
            int otraFila = fila + cambioFila[i];
            int otraColumna = columna + cambioColumna[i];
            if (otraFila >= 0 && otraFila < mapa.getFilas() && otraColumna >= 0 && otraColumna < mapa.getColumnas()) {
                int distancia = distancias[otraFila][otraColumna];
                if (distancia >= 0 && distancia < mejor) {
                    mejor = distancia;
                    objetivoX = otraColumna * tamano + tamano / 2;
                    objetivoY = otraFila * tamano + tamano / 2;
                }
            }
        }
    }

    public void empujar(Jugador jugador, MapaTiles mapa) {
        int direccionX = 0;
        int direccionY = 0;
        if (getCentroX() < jugador.getCentroX()) {
            direccionX = -1;
        } else if (getCentroX() > jugador.getCentroX()) {
            direccionX = 1;
        }
        if (getCentroY() < jugador.getCentroY()) {
            direccionY = -1;
        } else {
            direccionY = 1;
        }
        for (int i = 0; i < 12; i++) {
            int anteriorX = x;
            x = x + direccionX * 4;
            if (mapa.hayMuro(getBounds())) {
                x = anteriorX;
            }
            int anteriorY = y;
            y = y + direccionY * 4;
            if (mapa.hayMuro(getBounds())) {
                y = anteriorY;
            }
        }
        tiempoAturdido = 30;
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

    public boolean estaAturdido() {
        return tiempoAturdido > 0;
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
