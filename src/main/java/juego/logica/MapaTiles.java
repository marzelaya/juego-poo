package juego.logica;

import java.awt.Rectangle;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class MapaTiles {

    public static final int PISO = 0;
    public static final int MURO = 1;
    public static final int ZONA_ESPECIAL = 2;

    private int[][] mapa;
    private int tamanoTile;

    public MapaTiles(int tamanoTile) {
        this.tamanoTile = tamanoTile;
        crearMapa();
    }

    public MapaTiles() {
        this(48);
    }

    private void crearMapa() {
        int[][] datos = {
            {1, 1, 1, 1, 0, 0, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {1, 0, 2, 2, 0, 0, 2, 2, 0, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 0, 0, 0, 0, 1, 1, 1},
            {0, 0, 0, 0, 1, 1, 0, 0, 0, 0},
            {0, 1, 0, 0, 1, 1, 0, 0, 1, 0},
            {0, 1, 0, 0, 0, 0, 0, 0, 1, 0},
            {0, 0, 0, 1, 1, 1, 1, 0, 0, 0},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {1, 0, 1, 0, 1, 1, 0, 1, 0, 1},
            {1, 0, 1, 0, 0, 0, 0, 1, 0, 1},
            {1, 0, 0, 0, 2, 2, 0, 0, 0, 1},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 1, 1, 0, 0, 1, 1, 0, 0, 0},
            {0, 1, 0, 0, 0, 0, 0, 0, 1, 0},
            {0, 0, 0, 1, 1, 1, 1, 0, 0, 0},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {1, 0, 2, 2, 0, 0, 0, 2, 2, 1},
            {1, 0, 0, 0, 1, 1, 0, 0, 0, 1},
            {1, 1, 1, 0, 0, 0, 0, 1, 1, 1},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 1, 1, 0, 0, 1, 1, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {1, 0, 0, 1, 1, 1, 1, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {0, 0, 0, 1, 0, 0, 1, 0, 0, 0},
            {0, 1, 1, 1, 0, 0, 1, 1, 1, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {1, 1, 0, 0, 2, 2, 0, 0, 1, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {1, 0, 1, 1, 0, 0, 1, 1, 0, 1},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 1, 1, 0, 1, 1, 0, 1, 1, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {1, 1, 1, 0, 0, 0, 0, 1, 1, 1},
            {0, 0, 0, 0, 1, 1, 0, 0, 0, 0},
            {1, 1, 0, 0, 0, 0, 0, 0, 1, 1},
            {0, 0, 0, 1, 1, 0, 0, 0, 0, 0},
            {0, 1, 0, 0, 0, 0, 1, 1, 1, 0},
            {0, 1, 1, 1, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 1, 1, 0, 1, 0},
            {1, 0, 1, 1, 0, 0, 0, 0, 1, 1},
            {1, 0, 0, 0, 0, 2, 2, 0, 0, 1},
            {1, 1, 1, 0, 0, 0, 0, 1, 0, 1},
            {0, 0, 0, 0, 1, 0, 0, 1, 0, 0},
            {0, 1, 1, 0, 1, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 1, 1, 0, 0},
            {1, 1, 0, 0, 1, 0, 0, 0, 0, 1},
            {1, 0, 0, 0, 1, 0, 2, 2, 0, 1},
            {1, 0, 1, 1, 1, 0, 0, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 0, 1, 1, 1},
            {0, 0, 1, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 1, 1, 1, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {1, 1, 0, 2, 2, 2, 2, 0, 1, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {1, 0, 1, 1, 0, 0, 1, 1, 0, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 0, 0, 0, 0, 1, 1, 1},
            {0, 0, 0, 0, 1, 1, 0, 0, 0, 0},
            {0, 1, 1, 0, 0, 0, 0, 1, 1, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {1, 0, 0, 2, 2, 2, 2, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {1, 1, 0, 0, 0, 0, 0, 0, 1, 1}
        };
        mapa = datos;
    }

    public void dibujar(GraphicsContext g, GestorImagenes gestor, int camaraY, int altoPantalla) {
        int filaInicio = camaraY / tamanoTile;
        int filaFin = (camaraY + altoPantalla) / tamanoTile;
        if (filaInicio < 0) {
            filaInicio = 0;
        }
        if (filaFin > getFilas() - 1) {
            filaFin = getFilas() - 1;
        }
        for (int fila = filaInicio; fila <= filaFin; fila++) {
            for (int columna = 0; columna < getColumnas(); columna++) {
                int tipo = mapa[fila][columna];
                Image imagen = gestor.getImagen("tile" + tipo);
                int xPantalla = columna * tamanoTile;
                int yPantalla = fila * tamanoTile - camaraY;
                if (imagen != null) {
                    g.drawImage(imagen, xPantalla, yPantalla, tamanoTile, tamanoTile);
                } else {
                    g.setFill(Color.GRAY);
                    g.fillRect(xPantalla, yPantalla, tamanoTile, tamanoTile);
                }
            }
        }
    }

    public int getTile(int fila, int columna) {
        if (fila < 0 || fila >= getFilas() || columna < 0 || columna >= getColumnas()) {
            return MURO;
        }
        return mapa[fila][columna];
    }

    public int getTileEnPixel(int px, int py) {
        return getTile(py / tamanoTile, px / tamanoTile);
    }

    public boolean hayMuro(Rectangle area) {
        int columnaInicio = area.x / tamanoTile;
        int columnaFin = (area.x + area.width - 1) / tamanoTile;
        int filaInicio = area.y / tamanoTile;
        int filaFin = (area.y + area.height - 1) / tamanoTile;
        for (int fila = filaInicio; fila <= filaFin; fila++) {
            for (int columna = columnaInicio; columna <= columnaFin; columna++) {
                if (getTile(fila, columna) == MURO) {
                    return true;
                }
            }
        }
        return false;
    }

    public int[][] calcularDistancias(int filaDestino, int columnaDestino) {
        int filas = getFilas();
        int columnas = getColumnas();
        int[][] distancias = new int[filas][columnas];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                distancias[i][j] = -1;
            }
        }
        if (getTile(filaDestino, columnaDestino) == MURO) {
            return distancias;
        }
        int[] colaFilas = new int[filas * columnas];
        int[] colaColumnas = new int[filas * columnas];
        int inicio = 0;
        int fin = 0;
        colaFilas[fin] = filaDestino;
        colaColumnas[fin] = columnaDestino;
        fin = fin + 1;
        distancias[filaDestino][columnaDestino] = 0;
        int[] cambioFila = {-1, 1, 0, 0};
        int[] cambioColumna = {0, 0, -1, 1};
        while (inicio < fin) {
            int fila = colaFilas[inicio];
            int columna = colaColumnas[inicio];
            inicio = inicio + 1;
            for (int i = 0; i < 4; i++) {
                int nuevaFila = fila + cambioFila[i];
                int nuevaColumna = columna + cambioColumna[i];
                if (getTile(nuevaFila, nuevaColumna) != MURO && distancias[nuevaFila][nuevaColumna] == -1) {
                    distancias[nuevaFila][nuevaColumna] = distancias[fila][columna] + 1;
                    colaFilas[fin] = nuevaFila;
                    colaColumnas[fin] = nuevaColumna;
                    fin = fin + 1;
                }
            }
        }
        return distancias;
    }

    public int getFilas() {
        return mapa.length;
    }

    public int getColumnas() {
        return mapa[0].length;
    }

    public int getTamanoTile() {
        return tamanoTile;
    }

    public int getAnchoPixeles() {
        return getColumnas() * tamanoTile;
    }

    public int getAltoPixeles() {
        return getFilas() * tamanoTile;
    }
}
