package juego.logica;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Random;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

public class Juego {

    public static final int ANCHO = 480;
    public static final int ALTO = 640;
    public static final int INICIO = 0;
    public static final int JUGANDO = 1;
    public static final int VICTORIA = 2;
    public static final int GAME_OVER = 3;
    public static final int DISTANCIA_OBSTACULOS = 250;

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
    private int estado;
    private GestorPuntuaciones gestorPuntuaciones;
    private Sonido sonido;
    private boolean esperandoNombre;
    private boolean recordGuardado;
    private boolean enterAnterior;
    private Rectangle botonJugar;
    private Rectangle botonReiniciar;
    private Rectangle botonMenu;
    private Random azar;
    private int siguienteObstaculo;

    public Juego() {
        gestor = new GestorImagenes();
        gestor.cargarImagenes();
        mapa = new MapaTiles();
        balas = new ArrayList<Bala>();
        enemigos = new ArrayList<Enemigo>();
        obstaculos = new ArrayList<Obstaculo>();
        items = new ArrayList<Item>();
        proyectiles = new ArrayList<ProyectilEnemigo>();
        gestorPuntuaciones = new GestorPuntuaciones("puntuaciones.txt");
        sonido = new Sonido();
        azar = new Random();
        botonJugar = new Rectangle(ANCHO / 2 - 80, 250, 160, 50);
        botonReiniciar = new Rectangle(ANCHO / 2 - 170, 560, 160, 50);
        botonMenu = new Rectangle(ANCHO / 2 + 10, 560, 160, 50);
        reiniciarPartida();
        estado = INICIO;
    }

    public void reiniciarPartida() {
        balas.clear();
        enemigos.clear();
        obstaculos.clear();
        items.clear();
        proyectiles.clear();
        camaraY = mapa.getAltoPixeles() - ALTO;
        distanciaRecorrida = 0;
        siguienteObstaculo = DISTANCIA_OBSTACULOS;
        jugador = new Jugador(ANCHO / 2 - 16, mapa.getAltoPixeles() - 80);
        colocarObjetosIniciales();
        gestorOleadas = new GestorOleadas(mapa.getAltoPixeles() - ALTO - 30);
        jugando = true;
        gameOver = false;
        victoria = false;
        esperandoNombre = false;
        recordGuardado = false;
        estado = JUGANDO;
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
        boolean enter = teclas[KeyCode.ENTER.ordinal()];
        boolean enterNuevo = enter && !enterAnterior;
        enterAnterior = enter;

        if (estado == INICIO) {
            if (enterNuevo) {
                reiniciarPartida();
            }
        } else if (estado == JUGANDO) {
            actualizarPartida(teclas);
        } else if (!esperandoNombre) {
            if (enterNuevo || teclas[KeyCode.R.ordinal()]) {
                reiniciarPartida();
            } else if (teclas[KeyCode.ESCAPE.ordinal()]) {
                estado = INICIO;
            }
        }
    }

    public void clic(double mouseX, double mouseY) {
        int px = (int) mouseX;
        int py = (int) mouseY;
        if (estado == INICIO) {
            if (botonJugar.contains(px, py)) {
                reiniciarPartida();
            }
        } else if (estado == VICTORIA || estado == GAME_OVER) {
            if (esperandoNombre) {
                return;
            }
            if (botonReiniciar.contains(px, py)) {
                reiniciarPartida();
            } else if (botonMenu.contains(px, py)) {
                estado = INICIO;
            }
        }
    }

    private void terminarPartida() {
        if (victoria) {
            estado = VICTORIA;
            sonido.reproducir("victoria");
        } else {
            estado = GAME_OVER;
            sonido.reproducir("gameover");
        }
        jugador.setArriba(false);
        jugador.setAbajo(false);
        jugador.setIzquierda(false);
        jugador.setDerecha(false);
        jugador.setDisparando(false);
        esperandoNombre = gestorPuntuaciones.entraEnTop(getPuntos());
    }

    public boolean necesitaNombre() {
        return esperandoNombre;
    }

    public void registrarRecord(String nombre) {
        if (!esperandoNombre) {
            return;
        }
        gestorPuntuaciones.agregar(nombre, getPuntos());
        esperandoNombre = false;
        recordGuardado = true;
    }

    private void actualizarPartida(boolean[] teclas) {
        if (!jugando) {
            return;
        }
        leerTeclas(teclas);
        jugador.actualizar();
        jugador.mover(mapa, camaraY, camaraY + ALTO);
        actualizarCamara();
        revisarNuevosObstaculos();

        Bala nueva = jugador.disparar();
        if (nueva != null) {
            balas.add(nueva);
            sonido.reproducir("disparo");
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
            terminarPartida();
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

    private void revisarNuevosObstaculos() {
        while (distanciaRecorrida >= siguienteObstaculo) {
            generarObstaculo();
            siguienteObstaculo = siguienteObstaculo + DISTANCIA_OBSTACULOS;
        }
    }

    private void generarObstaculo() {
        int y = camaraY - 60;
        if (y < ALTO / 2) {
            return;
        }
        int anchoMapa = mapa.getAnchoPixeles();
        for (int intento = 0; intento < 15; intento++) {
            int x = azar.nextInt(anchoMapa - 40);
            Obstaculo nuevo = new Obstaculo(x, y);
            if (posicionValida(nuevo)) {
                obstaculos.add(nuevo);
                return;
            }
        }
    }

    private boolean posicionValida(Obstaculo nuevo) {
        Rectangle area = nuevo.getBounds();
        if (mapa.hayMuro(area)) {
            return false;
        }
        Rectangle margen = new Rectangle(area.x - 20, area.y - 20, area.width + 40, area.height + 40);
        for (int i = 0; i < obstaculos.size(); i++) {
            if (margen.intersects(obstaculos.get(i).getBounds())) {
                return false;
            }
        }
        return hayPasoLibre(nuevo);
    }

    private boolean hayPasoLibre(Obstaculo nuevo) {
        int tamano = mapa.getTamanoTile();
        Rectangle area = nuevo.getBounds();
        int libresSeguidas = 0;
        for (int columna = 0; columna < mapa.getColumnas(); columna++) {
            Rectangle franja = new Rectangle(columna * tamano, area.y, tamano, area.height);
            boolean libre = !mapa.hayMuro(franja) && !franja.intersects(area);
            for (int i = 0; i < obstaculos.size() && libre; i++) {
                if (franja.intersects(obstaculos.get(i).getBounds())) {
                    libre = false;
                }
            }
            if (libre) {
                libresSeguidas = libresSeguidas + 1;
                if (libresSeguidas * tamano >= jugador.getAncho() + 16) {
                    return true;
                }
            } else {
                libresSeguidas = 0;
            }
        }
        return false;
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
                        sonido.reproducir("explosion");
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
        if (estado == INICIO) {
            pintarInicio(g);
        } else {
            pintarPartida(g);
            pintarHud(g);
            if (estado == VICTORIA) {
                pintarFinal(g, "¡Aprobaste POO!", "Venciste al Boss de POO", Color.GOLD);
            } else if (estado == GAME_OVER) {
                pintarFinal(g, "GAME OVER", "Reprobaste " + getMateriaActual(), Color.RED);
            }
        }
    }

    private void pintarInicio(GraphicsContext g) {
        g.setFill(Color.rgb(10, 20, 50));
        g.fillRect(0, 0, ANCHO, ALTO);
        g.setTextAlign(TextAlignment.CENTER);
        g.setFill(Color.GOLD);
        g.setFont(Font.font("Arial", 30));
        g.fillText("Sobreviviendo a", ANCHO / 2, 110);
        g.fillText("Sistemas UNAH", ANCHO / 2, 150);
        g.setFill(Color.WHITE);
        g.setFont(Font.font("Arial", 14));
        g.fillText("Flechas o WASD para moverte, Espacio para disparar", ANCHO / 2, 200);
        pintarBoton(g, botonJugar, "JUGAR");
        g.setFont(Font.font("Arial", 12));
        g.setFill(Color.LIGHTGRAY);
        g.fillText("(o presiona Enter)", ANCHO / 2, 320);
        pintarTop(g, 360);
        g.setTextAlign(TextAlignment.LEFT);
    }

    private void pintarHud(GraphicsContext g) {
        g.setFill(Color.rgb(0, 0, 0, 0.6));
        g.fillRect(0, 0, ANCHO, 30);
        g.setFont(Font.font("Arial", 16));
        g.setTextAlign(TextAlignment.LEFT);
        g.setFill(Color.WHITE);
        g.fillText("Puntos: " + getPuntos(), 10, 21);
        g.setTextAlign(TextAlignment.CENTER);
        g.setFill(Color.LIGHTGREEN);
        g.fillText(getMateriaActual(), ANCHO / 2, 21);
        g.setTextAlign(TextAlignment.RIGHT);
        g.setFill(Color.PINK);
        g.fillText("Vidas: " + jugador.getVidas(), ANCHO - 10, 21);
        g.setTextAlign(TextAlignment.LEFT);
    }

    private void pintarFinal(GraphicsContext g, String titulo, String subtitulo, Color color) {
        g.setFill(Color.rgb(0, 0, 0, 0.85));
        g.fillRect(0, 30, ANCHO, ALTO - 30);
        g.setTextAlign(TextAlignment.CENTER);
        g.setFill(color);
        g.setFont(Font.font("Arial", 36));
        g.fillText(titulo, ANCHO / 2, 100);
        g.setFill(Color.WHITE);
        g.setFont(Font.font("Arial", 16));
        g.fillText(subtitulo, ANCHO / 2, 130);
        g.fillText("Puntuacion final: " + getPuntos(), ANCHO / 2, 160);
        if (recordGuardado) {
            g.setFill(Color.GOLD);
            g.fillText("¡Nuevo record guardado!", ANCHO / 2, 185);
        }
        pintarTop(g, 215);
        if (!esperandoNombre) {
            pintarBoton(g, botonReiniciar, "REINICIAR");
            pintarBoton(g, botonMenu, "MENU");
        }
        g.setTextAlign(TextAlignment.LEFT);
    }

    private void pintarTop(GraphicsContext g, int inicioY) {
        ArrayList<Puntuacion> lista = gestorPuntuaciones.getLista();
        g.setTextAlign(TextAlignment.CENTER);
        g.setFill(Color.GOLD);
        g.setFont(Font.font("Arial", 20));
        g.fillText("TOP 10", ANCHO / 2, inicioY);
        g.setFont(Font.font("Monospaced", 15));
        if (lista.size() == 0) {
            g.setFill(Color.LIGHTGRAY);
            g.fillText("Aun no hay puntuaciones", ANCHO / 2, inicioY + 30);
            return;
        }
        for (int i = 0; i < lista.size(); i++) {
            Puntuacion p = lista.get(i);
            String posicion = (i + 1) + ".";
            while (posicion.length() < 4) {
                posicion = posicion + " ";
            }
            String nombre = p.getNombre();
            while (nombre.length() < 16) {
                nombre = nombre + " ";
            }
            String puntos = "" + p.getPuntos();
            while (puntos.length() < 7) {
                puntos = " " + puntos;
            }
            g.setFill(Color.WHITE);
            g.fillText(posicion + nombre + puntos, ANCHO / 2, inicioY + 28 + i * 22);
        }
    }

    private void pintarBoton(GraphicsContext g, Rectangle boton, String texto) {
        g.setFill(Color.rgb(40, 90, 200));
        g.fillRoundRect(boton.x, boton.y, boton.width, boton.height, 15, 15);
        g.setStroke(Color.WHITE);
        g.setLineWidth(2);
        g.strokeRoundRect(boton.x, boton.y, boton.width, boton.height, 15, 15);
        g.setFill(Color.WHITE);
        g.setFont(Font.font("Arial", 20));
        g.setTextAlign(TextAlignment.CENTER);
        g.fillText(texto, boton.x + boton.width / 2, boton.y + boton.height / 2 + 7);
    }

    private void pintarPartida(GraphicsContext g) {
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

    public int getEstado() {
        return estado;
    }

    public GestorPuntuaciones getGestorPuntuaciones() {
        return gestorPuntuaciones;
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
