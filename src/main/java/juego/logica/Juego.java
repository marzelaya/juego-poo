package juego.logica;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Random;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;

public class Juego {

    public static final int ANCHO = 480;
    public static final int ALTO = 640;
    public static final int INICIO = 0;
    public static final int JUGANDO = 1;
    public static final int VICTORIA = 2;
    public static final int GAME_OVER = 3;
    public static final int INSTRUCCIONES = 4;
    public static final int PEDIR_PARA_RECORD = 1;
    public static final int PEDIR_PARA_CAMBIAR = 2;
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
    private Pantallas pantallas;
    private int motivoNombre;
    private boolean recordGuardado;
    private boolean enterAnterior;
    private boolean escapeAnterior;
    private boolean teclaDiosAnterior;
    private boolean modoDios;
    private boolean usoModoDios;
    private String nombreJugador;
    private int paginaInstrucciones;
    private int estadoAntesDeCambiar;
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
        pantallas = new Pantallas(this);
        nombreJugador = gestorPuntuaciones.cargarUltimoJugador();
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
        motivoNombre = 0;
        recordGuardado = false;
        jugador.setModoDios(modoDios);
        usoModoDios = modoDios;
        estado = JUGANDO;
    }

    private void colocarObjetosIniciales() {
        int base = mapa.getAltoPixeles();
        obstaculos.add(new Obstaculo(200, base - 400));
        obstaculos.add(new Obstaculo(400, base - 906, 5));
        items.add(new Item(150, base - 300, "cafe"));
        items.add(new Item(330, base - 650, "puntos"));
        items.add(new Item(100, base - 1100, "puntos", 100));
        colocarItemEnTile(60, 5, "triple");
        colocarItemEnTile(56, 4, "cafe");
        colocarItemEnTile(53, 8, "escudo");
        colocarItemEnTile(48, 3, "cafe");
        colocarItemEnTile(45, 6, "triple");
        colocarItemEnTile(40, 8, "cafe");
        colocarItemEnTile(37, 4, "escudo");
        colocarItemEnTile(32, 4, "cafe");
        colocarItemEnTile(25, 4, "escudo");
        colocarItemEnTile(21, 2, "triple");
        colocarItemEnTile(17, 5, "cafe");
        colocarItemEnTile(9, 5, "cafe");
        colocarItemEnTile(7, 6, "triple");
        colocarItemEnTile(3, 2, "cafe");
        colocarItemEnTile(3, 7, "escudo");
    }

    private void colocarItemEnTile(int fila, int columna, String tipo) {
        int tamano = mapa.getTamanoTile();
        if (mapa.getTile(fila, columna) == MapaTiles.MURO) {
            return;
        }
        int x = columna * tamano + (tamano - 24) / 2;
        int y = fila * tamano + (tamano - 24) / 2;
        items.add(new Item(x, y, tipo));
    }

    public void actualizar(boolean[] teclas) {
        boolean enter = teclas[KeyCode.ENTER.ordinal()];
        boolean enterNuevo = enter && !enterAnterior;
        enterAnterior = enter;
        boolean escape = teclas[KeyCode.ESCAPE.ordinal()];
        boolean escapeNuevo = escape && !escapeAnterior;
        escapeAnterior = escape;

        if (necesitaNombre()) {
            return;
        }
        if (estado == INICIO) {
            if (enterNuevo) {
                reiniciarPartida();
            } else if (teclas[KeyCode.I.ordinal()]) {
                abrirInstrucciones();
            }
        } else if (estado == INSTRUCCIONES) {
            if (enterNuevo) {
                if (paginaInstrucciones == 0) {
                    paginaInstrucciones = 1;
                } else {
                    estado = INICIO;
                }
            } else if (escapeNuevo) {
                estado = INICIO;
            }
        } else if (estado == JUGANDO) {
            actualizarPartida(teclas);
        } else {
            if (enterNuevo) {
                reiniciarPartida();
            } else if (escapeNuevo) {
                estado = INICIO;
            }
        }
    }

    public void clic(double mouseX, double mouseY) {
        int px = (int) mouseX;
        int py = (int) mouseY;
        if (necesitaNombre()) {
            return;
        }
        if (estado == INICIO) {
            if (pantallas.getBotonJugar().contains(px, py)) {
                reiniciarPartida();
            } else if (pantallas.getBotonInstrucciones().contains(px, py)) {
                abrirInstrucciones();
            } else if (pantallas.getBotonCambiarInicio().contains(px, py)) {
                pedirCambioDeJugador();
            }
        } else if (estado == INSTRUCCIONES) {
            if (pantallas.getBotonSiguiente().contains(px, py)) {
                if (paginaInstrucciones == 0) {
                    paginaInstrucciones = 1;
                } else {
                    paginaInstrucciones = 0;
                }
            } else if (pantallas.getBotonVolver().contains(px, py)) {
                estado = INICIO;
            }
        } else if (estado == VICTORIA || estado == GAME_OVER) {
            if (pantallas.getBotonSeguir().contains(px, py)) {
                reiniciarPartida();
            } else if (pantallas.getBotonCambiar().contains(px, py)) {
                pedirCambioDeJugador();
            } else if (pantallas.getBotonMenu().contains(px, py)) {
                estado = INICIO;
            }
        }
    }

    private void abrirInstrucciones() {
        paginaInstrucciones = 0;
        estado = INSTRUCCIONES;
    }

    private void pedirCambioDeJugador() {
        estadoAntesDeCambiar = estado;
        motivoNombre = PEDIR_PARA_CAMBIAR;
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
        if (usoModoDios) {
            recordGuardado = false;
        } else if (nombreJugador != null) {
            recordGuardado = gestorPuntuaciones.agregar(nombreJugador, getPuntos());
        } else if (gestorPuntuaciones.entraEnTop(getPuntos())) {
            motivoNombre = PEDIR_PARA_RECORD;
        }
    }

    public boolean necesitaNombre() {
        return motivoNombre != 0;
    }

    public String getMensajeDialogo() {
        if (motivoNombre == PEDIR_PARA_RECORD) {
            return "¡Entraste al Top 10 con " + getPuntos() + " puntos!";
        }
        return "¿Quien va a jugar ahora?";
    }

    public void registrarNombre(String nombre) {
        int motivo = motivoNombre;
        motivoNombre = 0;
        if (nombre == null || nombre.trim().length() == 0) {
            return;
        }
        nombreJugador = gestorPuntuaciones.limpiarNombre(nombre);
        Puntuacion existente = gestorPuntuaciones.buscar(nombreJugador);
        if (existente != null) {
            nombreJugador = existente.getNombre();
        }
        gestorPuntuaciones.guardarUltimoJugador(nombreJugador);
        if (motivo == PEDIR_PARA_RECORD) {
            recordGuardado = gestorPuntuaciones.agregar(nombreJugador, getPuntos());
        } else if (motivo == PEDIR_PARA_CAMBIAR) {
            if (estadoAntesDeCambiar == VICTORIA || estadoAntesDeCambiar == GAME_OVER) {
                reiniciarPartida();
            }
        }
    }

    private void actualizarPartida(boolean[] teclas) {
        if (!jugando) {
            return;
        }
        boolean teclaDios = teclas[KeyCode.G.ordinal()];
        if (teclaDios && !teclaDiosAnterior) {
            modoDios = !modoDios;
            jugador.setModoDios(modoDios);
            if (modoDios) {
                usoModoDios = true;
            }
        }
        teclaDiosAnterior = teclaDios;
        leerTeclas(teclas);
        jugador.actualizar();
        jugador.mover(mapa, camaraY, camaraY + ALTO);
        actualizarCamara();
        revisarNuevosObstaculos();

        Bala nueva = jugador.disparar();
        if (nueva != null) {
            balas.add(nueva);
            if (jugador.tieneTriple()) {
                balas.add(new Bala(nueva.getX() - 14, nueva.getY() + 8));
                balas.add(new Bala(nueva.getX() + 14, nueva.getY() + 8));
            }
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

        int tamano = mapa.getTamanoTile();
        int[][] distancias = mapa.calcularDistancias(jugador.getCentroY() / tamano, jugador.getCentroX() / tamano);
        int cantidadEnemigos = enemigos.size();
        for (int i = 0; i < cantidadEnemigos; i++) {
            Enemigo enemigo = enemigos.get(i);
            enemigo.actualizar(jugador, mapa, distancias);
            ProyectilEnemigo proyectil = enemigo.disparar();
            if (proyectil != null) {
                proyectiles.add(proyectil);
            }
            Enemigo invocado = enemigo.invocar();
            if (invocado != null) {
                enemigos.add(invocado);
            }
        }
        separarEnemigos();

        for (int i = 0; i < proyectiles.size(); i++) {
            ProyectilEnemigo proyectil = proyectiles.get(i);
            proyectil.actualizar();
            if (proyectil.getY() > camaraY + ALTO || proyectil.getY() + proyectil.getAlto() < camaraY
                    || proyectil.getX() < -proyectil.getAncho() || proyectil.getX() > ANCHO
                    || mapa.hayMuro(proyectil.getBounds())) {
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

    private void separarEnemigos() {
        for (int i = 0; i < enemigos.size(); i++) {
            Enemigo primero = enemigos.get(i);
            if (primero instanceof BossPOO) {
                continue;
            }
            for (int j = i + 1; j < enemigos.size(); j++) {
                Enemigo segundo = enemigos.get(j);
                if (!(segundo instanceof BossPOO) && primero.colisionaCon(segundo)) {
                    primero.separarDe(segundo, mapa);
                    segundo.separarDe(primero, mapa);
                }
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
                boolean esJefe = enemigo instanceof BossPOO;
                boolean teniaEscudo = jugador.tieneEscudo();
                boolean golpeado = jugador.recibirGolpe();
                boolean rompioEscudo = teniaEscudo && !jugador.tieneEscudo();
                if (rompioEscudo && !esJefe) {
                    enemigo.desactivar();
                    jugador.sumarPuntos(enemigo.getPuntos());
                    sonido.reproducir("explosion");
                } else if (golpeado && !esJefe) {
                    enemigo.desactivar();
                } else if (!esJefe) {
                    enemigo.empujar(jugador, mapa);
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
            if (obstaculo.estaActivo() && jugador.colisionaCon(obstaculo) && !modoDios) {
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
            pantallas.pintarInicio(g);
        } else if (estado == INSTRUCCIONES) {
            pantallas.pintarInstrucciones(g, paginaInstrucciones);
        } else {
            pintarPartida(g);
            pantallas.pintarHud(g);
            if (estado == VICTORIA) {
                pantallas.pintarFinal(g, "¡Aprobaste POO!", "Venciste al catedratico de POO", Color.GOLD);
            } else if (estado == GAME_OVER) {
                pantallas.pintarFinal(g, "GAME OVER", "Reprobaste " + getMateriaActual(), Color.rgb(255, 80, 80));
            }
        }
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

    public String getNombreJugador() {
        return nombreJugador;
    }

    public boolean isModoDios() {
        return modoDios;
    }

    public boolean isUsoModoDios() {
        return usoModoDios;
    }

    public boolean isRecordGuardado() {
        return recordGuardado;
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
