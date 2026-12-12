package juego.logica;

public class Enemigo extends ObjetoJuego {

    protected int vida;
    protected int velocidad;
    protected int puntos;
    protected int objetivoX;
    protected int objetivoY;
    protected int tiempoRodeo;
    protected int destinoRodeoX;
    protected int destinoRodeoY;
    protected int direccionVertical;
    protected int direccionHorizontal;
    protected int pasosDeSalida;

    public Enemigo(int x, int y, int ancho, int alto, String imagenKey, int vida, int velocidad, int puntos) {
        super(x, y, ancho, alto, imagenKey);
        this.vida = vida;
        this.velocidad = velocidad;
        this.puntos = puntos;
        this.objetivoX = x;
        this.objetivoY = y;
        this.tiempoRodeo = 0;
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
            rodear(mapa);
            return;
        }
        actualizar(jugador);
        if (estabaEnMuro || !mapa.hayMuro(getBounds())) {
            return;
        }
        int nuevoX = x;
        int nuevoY = y;
        y = anteriorY;
        boolean puedeHorizontal = x != anteriorX && !mapa.hayMuro(getBounds());
        x = anteriorX;
        y = nuevoY;
        boolean puedeVertical = y != anteriorY && !mapa.hayMuro(getBounds());
        if (puedeVertical) {
            return;
        }
        if (puedeHorizontal && nuevoY == anteriorY) {
            x = nuevoX;
            y = anteriorY;
            return;
        }
        x = anteriorX;
        y = anteriorY;
        if (nuevoY != anteriorY) {
            buscarHuecoEnFila(mapa, nuevoY < anteriorY);
        } else {
            buscarHuecoEnColumna(mapa, nuevoX < anteriorX);
        }
    }

    private void buscarHuecoEnFila(MapaTiles mapa, boolean haciaArriba) {
        int tamano = mapa.getTamanoTile();
        int filaBloqueo;
        if (haciaArriba) {
            filaBloqueo = (y - 1) / tamano;
            direccionVertical = -1;
        } else {
            filaBloqueo = (y + alto) / tamano;
            direccionVertical = 1;
        }
        int filaActual = getCentroY() / tamano;
        int columnaActual = getCentroX() / tamano;
        int centroFila = filaActual * tamano + (tamano - alto) / 2;
        boolean izquierdaAbierta = true;
        boolean derechaAbierta = true;
        for (int distancia = 1; distancia < mapa.getColumnas(); distancia++) {
            int izquierda = columnaActual - distancia;
            int derecha = columnaActual + distancia;
            if (izquierdaAbierta && mapa.getTile(filaActual, izquierda) == MapaTiles.MURO) {
                izquierdaAbierta = false;
            }
            if (derechaAbierta && mapa.getTile(filaActual, derecha) == MapaTiles.MURO) {
                derechaAbierta = false;
            }
            if (izquierdaAbierta && columnaLibre(mapa, izquierda, filaActual, filaBloqueo)) {
                iniciarRodeo(izquierda * tamano + (tamano - ancho) / 2, centroFila, tamano);
                return;
            }
            if (derechaAbierta && columnaLibre(mapa, derecha, filaActual, filaBloqueo)) {
                iniciarRodeo(derecha * tamano + (tamano - ancho) / 2, centroFila, tamano);
                return;
            }
        }
    }

    private void buscarHuecoEnColumna(MapaTiles mapa, boolean haciaIzquierda) {
        int tamano = mapa.getTamanoTile();
        int columnaBloqueo;
        if (haciaIzquierda) {
            columnaBloqueo = (x - 1) / tamano;
            direccionHorizontal = -1;
        } else {
            columnaBloqueo = (x + ancho) / tamano;
            direccionHorizontal = 1;
        }
        int filaActual = getCentroY() / tamano;
        int columnaActual = getCentroX() / tamano;
        int centroColumna = columnaActual * tamano + (tamano - ancho) / 2;
        boolean arribaAbierta = true;
        boolean abajoAbierta = true;
        for (int distancia = 1; distancia < mapa.getFilas(); distancia++) {
            int arriba = filaActual - distancia;
            int abajo = filaActual + distancia;
            if (arribaAbierta && mapa.getTile(arriba, columnaActual) == MapaTiles.MURO) {
                arribaAbierta = false;
            }
            if (abajoAbierta && mapa.getTile(abajo, columnaActual) == MapaTiles.MURO) {
                abajoAbierta = false;
            }
            if (arribaAbierta && filaLibre(mapa, arriba, columnaActual, columnaBloqueo)) {
                iniciarRodeo(centroColumna, arriba * tamano + (tamano - alto) / 2, tamano);
                direccionVertical = 0;
                return;
            }
            if (abajoAbierta && filaLibre(mapa, abajo, columnaActual, columnaBloqueo)) {
                iniciarRodeo(centroColumna, abajo * tamano + (tamano - alto) / 2, tamano);
                direccionVertical = 0;
                return;
            }
        }
    }

    private boolean columnaLibre(MapaTiles mapa, int columna, int filaActual, int filaBloqueo) {
        if (columna < 0 || columna >= mapa.getColumnas()) {
            return false;
        }
        return mapa.getTile(filaActual, columna) != MapaTiles.MURO && mapa.getTile(filaBloqueo, columna) != MapaTiles.MURO;
    }

    private boolean filaLibre(MapaTiles mapa, int fila, int columnaActual, int columnaBloqueo) {
        if (fila < 0 || fila >= mapa.getFilas()) {
            return false;
        }
        return mapa.getTile(fila, columnaActual) != MapaTiles.MURO && mapa.getTile(fila, columnaBloqueo) != MapaTiles.MURO;
    }

    private void iniciarRodeo(int destinoX, int destinoY, int tamano) {
        destinoRodeoX = destinoX;
        destinoRodeoY = destinoY;
        pasosDeSalida = tamano + alto;
        tiempoRodeo = 180;
    }

    private void rodear(MapaTiles mapa) {
        tiempoRodeo = tiempoRodeo - 1;
        int paso = velocidad;
        if (paso < 2) {
            paso = 2;
        }
        int anteriorX = x;
        int anteriorY = y;
        if (x != destinoRodeoX || y != destinoRodeoY) {
            x = acercar(x, destinoRodeoX, paso);
            y = acercar(y, destinoRodeoY, paso);
        } else if (direccionVertical != 0) {
            y = y + paso * direccionVertical;
            pasosDeSalida = pasosDeSalida - paso;
        } else {
            x = x + paso * direccionHorizontal;
            pasosDeSalida = pasosDeSalida - paso;
        }
        if (mapa.hayMuro(getBounds())) {
            x = anteriorX;
            y = anteriorY;
            tiempoRodeo = 0;
        }
        if (pasosDeSalida <= 0) {
            tiempoRodeo = 0;
        }
    }

    private int acercar(int valor, int destino, int paso) {
        if (valor < destino) {
            valor = valor + paso;
            if (valor > destino) {
                valor = destino;
            }
        } else if (valor > destino) {
            valor = valor - paso;
            if (valor < destino) {
                valor = destino;
            }
        }
        return valor;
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
