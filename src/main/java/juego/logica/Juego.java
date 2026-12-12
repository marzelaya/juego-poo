package juego.logica;

import java.util.ArrayList;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;

public class Juego {

    public static final int ANCHO = 480;
    public static final int ALTO = 640;

    private GestorImagenes gestor;
    private MapaTiles mapa;
    private Jugador jugador;
    private ArrayList<Bala> balas;
    private ArrayList<Enemigo> enemigos;
    private ArrayList<Obstaculo> obstaculos;
    private ArrayList<Item> items;
    private ArrayList<ProyectilEnemigo> proyectiles;
    private GestorOleadas gestorOleadas;
    private int camaraY;
    private int distanciaRecorrida;
    private boolean jugando;
    private boolean gameOver;
    private boolean victoria;

    public Juego() {
        gestor = new GestorImagenes();
        gestor.cargarImagenes();
        mapa = new MapaTiles();
        balas = new ArrayList<Bala>();
        enemigos = new ArrayList<Enemigo>();
        obstaculos = new ArrayList<Obstaculo>();
        items = new ArrayList<Item>();
        proyectiles = new ArrayList<ProyectilEnemigo>();
        reiniciarPartida();
    }

    public void reiniciarPartida() {
        balas.clear();
        enemigos.clear();
        obstaculos.clear();
        items.clear();
        proyectiles.clear();
        camaraY = mapa.getAltoPixeles() - ALTO;
        distanciaRecorrida = 0;
        jugador = new Jugador(ANCHO / 2 - 16, mapa.getAltoPixeles() - 80);
        colocarObjetosIniciales();
        gestorOleadas = new GestorOleadas(mapa.getAltoPixeles() - ALTO - 30);
        jugando = true;
        gameOver = false;
        victoria = false;
    }

    private void colocarObjetosIniciales() {
        int base = mapa.getAltoPixeles();
        obstaculos.add(new Obstaculo(200, base - 400));
        obstaculos.add(new Obstaculo(400, base - 906, 5));
        items.add(new Item(150, base - 300, "cafe"));
        items.add(new Item(330, base - 650, "puntos"));
        items.add(new Item(100, base - 1100, "puntos", 100));
    }

    public void actualizar(boolean[] teclas) {
        if (!jugando) {
            return;
        }
        leerTeclas(teclas);
        jugador.actualizar();
        jugador.mover(mapa, camaraY, camaraY + ALTO);
        actualizarCamara();

        Bala nueva = jugador.disparar();
        if (nueva != null) {
            balas.add(nueva);
        }

        for (int i = 0; i < balas.size(); i++) {
            Bala bala = balas.get(i);
            bala.actualizar();
            if (bala.getY() + bala.getAlto() < camaraY || mapa.hayMuro(bala.getBounds())) {
                bala.desactivar();
            }
        }

        gestorOleadas.revisar(distanciaRecorrida, camaraY, mapa.getAnchoPixeles(), enemigos);

        int cantidadEnemigos = enemigos.size();
        for (int i = 0; i < cantidadEnemigos; i++) {
            Enemigo enemigo = enemigos.get(i);
            enemigo.actualizar(jugador);
            ProyectilEnemigo proyectil = enemigo.disparar();
            if (proyectil != null) {
                proyectiles.add(proyectil);
            }
            Enemigo invocado = enemigo.invocar();
            if (invocado != null) {
                enemigos.add(invocado);
            }
        }

        for (int i = 0; i < proyectiles.size(); i++) {
            ProyectilEnemigo proyectil = proyectiles.get(i);
            proyectil.actualizar();
            if (proyectil.getY() > camaraY + ALTO || proyectil.getY() + proyectil.getAlto() < camaraY
                    || proyectil.getX() < -proyectil.getAncho() || proyectil.getX() > ANCHO) {
                proyectil.desactivar();
            }
        }

        revisarColisiones();
        limpiarInactivos();

        if (jugador.getVidas() <= 0) {
            gameOver = true;
        }
        if (gameOver || victoria) {
            jugando = false;
        }
    }

    private void leerTeclas(boolean[] teclas) {
        jugador.setArriba(teclas[KeyCode.UP.ordinal()] || teclas[KeyCode.W.ordinal()]);
        jugador.setAbajo(teclas[KeyCode.DOWN.ordinal()] || teclas[KeyCode.S.ordinal()]);
        jugador.setIzquierda(teclas[KeyCode.LEFT.ordinal()] || teclas[KeyCode.A.ordinal()]);
        jugador.setDerecha(teclas[KeyCode.RIGHT.ordinal()] || teclas[KeyCode.D.ordinal()]);
        jugador.setDisparando(teclas[KeyCode.SPACE.ordinal()]);
    }

    private void actualizarCamara() {
        int lineaAvance = camaraY + ALTO / 3;
        if (jugador.getY() < lineaAvance) {
            int nuevaCamara = jugador.getY() - ALTO / 3;
            if (nuevaCamara < 0) {
                nuevaCamara = 0;
            }
            if (nuevaCamara < camaraY) {
                distanciaRecorrida = distanciaRecorrida + (camaraY - nuevaCamara);
                camaraY = nuevaCamara;
            }
        }
    }

    private void revisarColisiones() {
        for (int i = 0; i < balas.size(); i++) {
            Bala bala = balas.get(i);
            for (int j = 0; j < enemigos.size(); j++) {
                Enemigo enemigo = enemigos.get(j);
                if (bala.estaActivo() && enemigo.estaActivo() && bala.colisionaCon(enemigo)) {
                    bala.desactivar();
                    enemigo.recibirDanio(1);
                    if (!enemigo.estaActivo()) {
                        jugador.sumarPuntos(enemigo.getPuntos());
                        if (enemigo instanceof BossPOO) {
                            victoria = true;
                        }
                    }
                }
            }
        }

        for (int i = 0; i < enemigos.size(); i++) {
            Enemigo enemigo = enemigos.get(i);
            if (enemigo.estaActivo() && jugador.colisionaCon(enemigo)) {
                if (jugador.recibirGolpe() && !(enemigo instanceof BossPOO)) {
                    enemigo.desactivar();
                }
            }
        }

        for (int i = 0; i < proyectiles.size(); i++) {
            ProyectilEnemigo proyectil = proyectiles.get(i);
            if (proyectil.estaActivo() && jugador.colisionaCon(proyectil)) {
                proyectil.desactivar();
                jugador.recibirGolpe();
            }
        }

        for (int i = 0; i < balas.size(); i++) {
            Bala bala = balas.get(i);
            for (int j = 0; j < obstaculos.size(); j++) {
                Obstaculo obstaculo = obstaculos.get(j);
                if (bala.estaActivo() && obstaculo.estaActivo() && bala.colisionaCon(obstaculo)) {
                    bala.desactivar();
                    obstaculo.recibirImpacto();
                }
            }
        }

        for (int i = 0; i < obstaculos.size(); i++) {
            Obstaculo obstaculo = obstaculos.get(i);
            if (obstaculo.estaActivo() && jugador.colisionaCon(obstaculo)) {
                gameOver = true;
            }
        }

        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            if (item.estaActivo() && jugador.colisionaCon(item)) {
                item.aplicar(jugador);
            }
        }
    }

    private void limpiarInactivos() {
        int limiteAbajo = camaraY + ALTO;
        for (int i = balas.size() - 1; i >= 0; i--) {
            if (!balas.get(i).estaActivo()) {
                balas.remove(i);
            }
        }
        for (int i = enemigos.size() - 1; i >= 0; i--) {
            Enemigo enemigo = enemigos.get(i);
            if (!enemigo.estaActivo() || enemigo.getY() > limiteAbajo + 200) {
                enemigos.remove(i);
            }
        }
        for (int i = proyectiles.size() - 1; i >= 0; i--) {
            if (!proyectiles.get(i).estaActivo()) {
                proyectiles.remove(i);
            }
        }
        for (int i = obstaculos.size() - 1; i >= 0; i--) {
            Obstaculo obstaculo = obstaculos.get(i);
            if (!obstaculo.estaActivo() || obstaculo.getY() > limiteAbajo) {
                obstaculos.remove(i);
            }
        }
        for (int i = items.size() - 1; i >= 0; i--) {
            Item item = items.get(i);
            if (!item.estaActivo() || item.getY() > limiteAbajo) {
                items.remove(i);
            }
        }
    }

    public void pintar(GraphicsContext g) {
        g.setFill(Color.BLACK);
        g.fillRect(0, 0, ANCHO, ALTO);
        mapa.dibujar(g, gestor, camaraY, ALTO);
        for (int i = 0; i < obstaculos.size(); i++) {
            obstaculos.get(i).dibujar(g, gestor, camaraY);
        }
        for (int i = 0; i < items.size(); i++) {
            items.get(i).dibujar(g, gestor, camaraY);
        }
        for (int i = 0; i < enemigos.size(); i++) {
            enemigos.get(i).dibujar(g, gestor, camaraY);
        }
        for (int i = 0; i < balas.size(); i++) {
            balas.get(i).dibujar(g, gestor, camaraY);
        }
        for (int i = 0; i < proyectiles.size(); i++) {
            proyectiles.get(i).dibujar(g, gestor, camaraY);
        }
        jugador.dibujar(g, gestor, camaraY);
    }

    public Jugador getJugador() {
        return jugador;
    }

    public MapaTiles getMapa() {
        return mapa;
    }

    public GestorImagenes getGestor() {
        return gestor;
    }

    public int getCamaraY() {
        return camaraY;
    }

    public int getDistanciaRecorrida() {
        return distanciaRecorrida;
    }

    public boolean estaJugando() {
        return jugando;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isVictoria() {
        return victoria;
    }

    public String getMateriaActual() {
        return gestorOleadas.getMateriaActual();
    }

    public int getPuntos() {
        return jugador.getPuntos();
    }

    public ArrayList<Enemigo> getEnemigos() {
        return enemigos;
    }

    public ArrayList<ProyectilEnemigo> getProyectiles() {
        return proyectiles;
    }
}
