package juego;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import javax.swing.JPanel;

public class PanelJuego extends JPanel implements Runnable, KeyListener {

    public static final int ANCHO = 480;
    public static final int ALTO = 640;

    private GestorImagenes gestor;
    private MapaTiles mapa;
    private Jugador jugador;
    private ArrayList<Bala> balas;
    private ArrayList<Enemigo> enemigos;
    private ArrayList<Obstaculo> obstaculos;
    private ArrayList<Item> items;
    private int camaraY;
    private int distanciaRecorrida;
    private boolean jugando;
    private Thread hilo;

    public PanelJuego() {
        setPreferredSize(new Dimension(ANCHO, ALTO));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        gestor = new GestorImagenes();
        gestor.cargarImagenes();
        mapa = new MapaTiles();
        balas = new ArrayList<Bala>();
        enemigos = new ArrayList<Enemigo>();
        obstaculos = new ArrayList<Obstaculo>();
        items = new ArrayList<Item>();
        reiniciarPartida();
    }

    public void reiniciarPartida() {
        balas.clear();
        enemigos.clear();
        obstaculos.clear();
        items.clear();
        camaraY = mapa.getAltoPixeles() - ALTO;
        distanciaRecorrida = 0;
        jugador = new Jugador(ANCHO / 2 - 16, mapa.getAltoPixeles() - 80);
        colocarObjetosIniciales();
        jugando = true;
    }

    private void colocarObjetosIniciales() {
        int base = mapa.getAltoPixeles();
        obstaculos.add(new Obstaculo(200, base - 400));
        obstaculos.add(new Obstaculo(400, base - 906, 5));
        items.add(new Item(150, base - 300, "cafe"));
        items.add(new Item(330, base - 650, "puntos"));
        items.add(new Item(100, base - 1100, "puntos", 100));
    }

    public void iniciar() {
        hilo = new Thread(this);
        hilo.start();
    }

    @Override
    public void run() {
        while (jugando) {
            actualizar();
            repaint();
            try {
                Thread.sleep(16);
            } catch (InterruptedException e) {
                jugando = false;
            }
        }
    }

    private void actualizar() {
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

        for (int i = 0; i < enemigos.size(); i++) {
            enemigos.get(i).actualizar(jugador);
        }

        revisarColisiones();
        limpiarInactivos();

        if (jugador.getVidas() <= 0) {
            jugando = false;
        }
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
                obstaculo.desactivar();
                jugador.perderVida();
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
            if (!enemigos.get(i).estaActivo()) {
                enemigos.remove(i);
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

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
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
        jugador.dibujar(g, gestor, camaraY);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        cambiarTecla(e.getKeyCode(), true);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        cambiarTecla(e.getKeyCode(), false);
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    private void cambiarTecla(int codigo, boolean presionada) {
        if (codigo == KeyEvent.VK_UP || codigo == KeyEvent.VK_W) {
            jugador.setArriba(presionada);
        } else if (codigo == KeyEvent.VK_DOWN || codigo == KeyEvent.VK_S) {
            jugador.setAbajo(presionada);
        } else if (codigo == KeyEvent.VK_LEFT || codigo == KeyEvent.VK_A) {
            jugador.setIzquierda(presionada);
        } else if (codigo == KeyEvent.VK_RIGHT || codigo == KeyEvent.VK_D) {
            jugador.setDerecha(presionada);
        } else if (codigo == KeyEvent.VK_SPACE) {
            jugador.setDisparando(presionada);
        }
    }

    public Jugador getJugador() {
        return jugador;
    }

    public MapaTiles getMapa() {
        return mapa;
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
}
