package juego.logica;

import java.awt.Rectangle;
import java.util.ArrayList;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

public class Pantallas {

    private Juego juego;
    private Rectangle botonJugar;
    private Rectangle botonInstrucciones;
    private Rectangle botonCambiarInicio;
    private Rectangle botonSiguiente;
    private Rectangle botonVolver;
    private Rectangle botonSeguir;
    private Rectangle botonCambiar;
    private Rectangle botonMenu;
    private String[] historia;

    public Pantallas(Juego juego) {
        this.juego = juego;
        int centro = Juego.ANCHO / 2;
        botonJugar = new Rectangle(centro - 110, 215, 220, 44);
        botonInstrucciones = new Rectangle(centro - 110, 267, 220, 44);
        botonCambiarInicio = new Rectangle(centro - 110, 319, 220, 44);
        botonSiguiente = new Rectangle(centro - 190, 580, 180, 44);
        botonVolver = new Rectangle(centro + 10, 580, 180, 44);
        botonSeguir = new Rectangle(12, 580, 145, 46);
        botonCambiar = new Rectangle(167, 580, 145, 46);
        botonMenu = new Rectangle(322, 580, 145, 46);
        historia = new String[] {
            "Eres un estudiante de primer ingreso de Ingenieria en Sistemas de la UNAH.",
            "Para graduarte debes cruzar el campus de abajo hacia arriba, semestre tras semestre. No se puede volver atras: el tiempo solo avanza.",
            "Los libros de Matematicas, Calculo y Fisica cobraron vida y te persiguen para reprobarte. Te lanzan ceros y te rodean en los pasillos.",
            "Al final del recorrido te espera el catedratico de Programacion Orientada a Objetos, el jefe final. Si lo vences, apruebas la clase.",
            "Solo tienes tus lapices, el cafe de la cafeteria y las guias de estudio. ¡Sobrevive y aprueba!"
        };
    }

    public void pintarFondo(GraphicsContext g) {
        g.setFill(Color.rgb(12, 22, 48));
        g.fillRect(0, 0, Juego.ANCHO, Juego.ALTO);
        g.setStroke(Color.rgb(25, 40, 80));
        g.setLineWidth(1);
        for (int x = 0; x < Juego.ANCHO; x = x + 32) {
            g.strokeLine(x, 0, x, Juego.ALTO);
        }
        for (int y = 0; y < Juego.ALTO; y = y + 32) {
            g.strokeLine(0, y, Juego.ANCHO, y);
        }
    }

    public void pintarInicio(GraphicsContext g) {
        pintarFondo(g);
        int centro = Juego.ANCHO / 2;
        dibujarImagen(g, "enemigo1", 20, 30, 44, 44);
        dibujarImagen(g, "enemigo2", 416, 30, 44, 44);
        dibujarImagen(g, "enemigo3", 20, 150, 40, 40);
        dibujarImagen(g, "jugador", 420, 150, 40, 40);
        g.setTextAlign(TextAlignment.CENTER);
        g.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        g.setFill(Color.rgb(0, 0, 0, 0.5));
        g.fillText("Sobreviviendo a", centro + 2, 82);
        g.fillText("Sistemas UNAH", centro + 2, 122);
        g.setFill(Color.GOLD);
        g.fillText("Sobreviviendo a", centro, 80);
        g.fillText("Sistemas UNAH", centro, 120);
        g.setFont(Font.font("Arial", 14));
        g.setFill(Color.LIGHTBLUE);
        g.fillText("¿Podras llegar hasta POO sin reprobar?", centro, 150);
        g.setFill(Color.WHITE);
        g.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        if (juego.getNombreJugador() != null) {
            g.fillText("Jugador: " + juego.getNombreJugador(), centro, 195);
        } else {
            g.fillText("Jugador: (se pide al lograr un record)", centro, 195);
        }
        pintarBoton(g, botonJugar, "JUGAR", 20);
        pintarBoton(g, botonInstrucciones, "INSTRUCCIONES", 17);
        pintarBoton(g, botonCambiarInicio, "CAMBIAR JUGADOR", 16);
        pintarTop(g, 400, 18);
        g.setTextAlign(TextAlignment.LEFT);
    }

    public void pintarInstrucciones(GraphicsContext g, int pagina) {
        pintarFondo(g);
        if (pagina == 0) {
            pintarHistoria(g);
            pintarBoton(g, botonSiguiente, "COMO JUGAR  >", 17);
        } else {
            pintarComoJugar(g);
            pintarBoton(g, botonSiguiente, "<  HISTORIA", 17);
        }
        pintarBoton(g, botonVolver, "VOLVER", 17);
        g.setTextAlign(TextAlignment.LEFT);
    }

    private void pintarHistoria(GraphicsContext g) {
        int centro = Juego.ANCHO / 2;
        g.setTextAlign(TextAlignment.CENTER);
        g.setFill(Color.GOLD);
        g.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        g.fillText("La historia", centro, 55);
        dibujarImagen(g, "boss_poo", centro - 48, 70, 96, 96);
        g.setTextAlign(TextAlignment.LEFT);
        g.setFont(Font.font("Arial", 15));
        g.setFill(Color.WHITE);
        int y = 195;
        for (int i = 0; i < historia.length; i++) {
            y = escribirParrafo(g, historia[i], 30, y, 50);
            y = y + 12;
        }
    }

    private void pintarComoJugar(GraphicsContext g) {
        int centro = Juego.ANCHO / 2;
        g.setTextAlign(TextAlignment.CENTER);
        g.setFill(Color.GOLD);
        g.setFont(Font.font("Arial", FontWeight.BOLD, 26));
        g.fillText("Como jugar", centro, 38);
        g.setFont(Font.font("Arial", 14));
        g.setFill(Color.WHITE);
        g.fillText("Flechas o WASD: moverte en 8 direcciones", centro, 62);
        g.fillText("Espacio: lanzar lapices hacia arriba", centro, 80);
        g.setTextAlign(TextAlignment.LEFT);

        g.setFill(Color.LIGHTGREEN);
        g.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        g.fillText("LO BUENO (tocalo)", 20, 110);
        pintarFila(g, "item_cafe", 118, "Cafe: recupera 1 vida");
        pintarFila(g, "item_escudo", 150, "Tutoria: escudo que aguanta 1 golpe");
        pintarFila(g, "item_triple", 182, "Calculadora: 3 lapices a la vez por 10 s");
        pintarFila(g, "item_puntos", 214, "Guia de estudio A+: +50 puntos extra");

        g.setFill(Color.rgb(255, 110, 110));
        g.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        g.fillText("LO MALO (no lo toques)", 20, 266);
        pintarFila(g, "enemigo1", 274, "Matematicas: 1 lapiz, 100 puntos");
        pintarFila(g, "enemigo2", 306, "Calculo: 2 lapices, zigzag, 200 puntos");
        pintarFila(g, "enemigo3", 338, "Fisica: 3 lapices, te embiste, 300 puntos");
        pintarFila(g, "proyectil", 370, "Ceros: proyectiles que te quitan 1 vida");
        pintarFila(g, "obstaculo", 402, "Computadora: tocarla es GAME OVER (rompela)");
        pintarFila(g, "tile1", 434, "Pared: nadie la atraviesa, ni los ceros");
        pintarFila(g, "boss_poo", 466, "Catedratico de POO: 35 lapices, 2000 puntos");

        g.setFill(Color.LIGHTBLUE);
        g.setFont(Font.font("Arial", 13));
        g.fillText("Empiezas con 4 vidas. Tocar un libro o un cero quita 1.", 20, 520);
        g.fillText("Tras un golpe parpadeas; si un libro se te pega, disparale.", 20, 538);
        g.setFill(Color.GOLD);
        g.fillText("Tecla G: modo dios para pruebas (no cuenta para el Top 10).", 20, 560);
    }

    private void pintarFila(GraphicsContext g, String imagen, int y, String texto) {
        dibujarImagen(g, imagen, 24, y, 30, 30);
        g.setFill(Color.WHITE);
        g.setFont(Font.font("Arial", 14));
        g.fillText(texto, 66, y + 20);
    }

    private int escribirParrafo(GraphicsContext g, String texto, int x, int y, int maximoLetras) {
        String[] palabras = texto.split(" ");
        String linea = "";
        for (int i = 0; i < palabras.length; i++) {
            String prueba;
            if (linea.length() == 0) {
                prueba = palabras[i];
            } else {
                prueba = linea + " " + palabras[i];
            }
            if (prueba.length() > maximoLetras && linea.length() > 0) {
                g.fillText(linea, x, y);
                y = y + 20;
                linea = palabras[i];
            } else {
                linea = prueba;
            }
        }
        if (linea.length() > 0) {
            g.fillText(linea, x, y);
            y = y + 20;
        }
        return y;
    }

    public void pintarHud(GraphicsContext g) {
        g.setFill(Color.rgb(10, 15, 35, 0.8));
        g.fillRect(0, 0, Juego.ANCHO, 34);
        g.setStroke(Color.GOLD);
        g.setLineWidth(1);
        g.strokeLine(0, 34, Juego.ANCHO, 34);
        g.setTextAlign(TextAlignment.LEFT);
        g.setFont(Font.font("Arial", FontWeight.BOLD, 17));
        g.setFill(Color.WHITE);
        g.fillText("" + juego.getPuntos(), 10, 24);
        g.setTextAlign(TextAlignment.CENTER);
        g.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        g.setFill(Color.LIGHTGREEN);
        g.fillText(juego.getMateriaActual(), Juego.ANCHO / 2, 22);
        int iconoX = 8;
        if (juego.isModoDios()) {
            g.setTextAlign(TextAlignment.LEFT);
            g.setFill(Color.GOLD);
            g.setFont(Font.font("Arial", FontWeight.BOLD, 13));
            g.fillText("MODO DIOS", iconoX, 54);
            iconoX = iconoX + 84;
        }
        Jugador jugador = juego.getJugador();
        if (jugador.tieneEscudo()) {
            pintarPoder(g, "item_escudo", iconoX, -1);
            iconoX = iconoX + 60;
        }
        if (jugador.tieneTriple()) {
            pintarPoder(g, "item_triple", iconoX, jugador.getTiempoTriple());
        }
        g.setTextAlign(TextAlignment.CENTER);
        int vidas = juego.getJugador().getVidas();
        if (vidas <= 5) {
            for (int i = 0; i < vidas; i++) {
                dibujarImagen(g, "corazon", Juego.ANCHO - 26 - i * 22, 8, 18, 18);
            }
        } else {
            dibujarImagen(g, "corazon", Juego.ANCHO - 26, 8, 18, 18);
            g.setTextAlign(TextAlignment.RIGHT);
            g.setFill(Color.WHITE);
            g.setFont(Font.font("Arial", FontWeight.BOLD, 16));
            g.fillText("x" + vidas, Juego.ANCHO - 30, 24);
        }
        g.setTextAlign(TextAlignment.LEFT);
    }

    private void pintarPoder(GraphicsContext g, String imagen, int x, int tiempo) {
        g.setFill(Color.rgb(10, 15, 35, 0.7));
        g.fillRoundRect(x, 38, 54, 24, 8, 8);
        dibujarImagen(g, imagen, x + 3, 40, 20, 20);
        g.setTextAlign(TextAlignment.LEFT);
        g.setFill(Color.WHITE);
        g.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        if (tiempo >= 0) {
            g.fillText((tiempo / 60 + 1) + "s", x + 27, 55);
        } else {
            g.fillText("1 golpe", x + 25, 55);
        }
    }

    public void pintarFinal(GraphicsContext g, String titulo, String subtitulo, Color color) {
        int centro = Juego.ANCHO / 2;
        g.setFill(Color.rgb(8, 12, 30, 0.88));
        g.fillRect(0, 35, Juego.ANCHO, Juego.ALTO - 35);
        g.setTextAlign(TextAlignment.CENTER);
        g.setFill(color);
        g.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        g.fillText(titulo, centro, 90);
        g.setFill(Color.WHITE);
        g.setFont(Font.font("Arial", 16));
        g.fillText(subtitulo, centro, 118);
        g.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        g.fillText("Puntuacion final: " + juego.getPuntos(), centro, 148);
        g.setFont(Font.font("Arial", 15));
        String nombre = juego.getNombreJugador();
        if (juego.isUsoModoDios()) {
            g.setFill(Color.GOLD);
            g.fillText("Usaste modo dios: este puntaje no cuenta", centro, 174);
        } else if (juego.necesitaNombre()) {
            g.setFill(Color.GOLD);
            g.fillText("¡Nuevo record! Escribe tu nombre", centro, 174);
        } else if (juego.isRecordGuardado()) {
            g.setFill(Color.GOLD);
            g.fillText("¡Nuevo record para " + nombre + "!", centro, 174);
        } else if (nombre != null) {
            Puntuacion mejor = juego.getGestorPuntuaciones().buscar(nombre);
            g.setFill(Color.LIGHTGRAY);
            if (mejor != null) {
                g.fillText(nombre + ", tu mejor marca sigue siendo " + mejor.getPuntos(), centro, 174);
            } else {
                g.fillText("Jugando como " + nombre, centro, 174);
            }
        }
        pintarTop(g, 210, 20);
        if (!juego.necesitaNombre()) {
            if (nombre != null) {
                pintarBoton(g, botonSeguir, "SEGUIR COMO", nombre, 13);
            } else {
                pintarBoton(g, botonSeguir, "JUGAR OTRA", 15);
            }
            pintarBoton(g, botonCambiar, "CAMBIAR", "JUGADOR", 13);
            pintarBoton(g, botonMenu, "MENU", 16);
        }
        g.setTextAlign(TextAlignment.LEFT);
    }

    public void pintarTop(GraphicsContext g, int inicioY, int separacion) {
        ArrayList<Puntuacion> lista = juego.getGestorPuntuaciones().getLista();
        int centro = Juego.ANCHO / 2;
        g.setTextAlign(TextAlignment.CENTER);
        g.setFill(Color.GOLD);
        g.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        g.fillText("TOP 10", centro, inicioY);
        g.setFont(Font.font("Monospaced", FontWeight.BOLD, 15));
        if (lista.size() == 0) {
            g.setFill(Color.LIGHTGRAY);
            g.fillText("Aun no hay puntuaciones", centro, inicioY + 28);
            return;
        }
        String nombreActual = juego.getNombreJugador();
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
            int y = inicioY + 24 + i * separacion;
            if (nombreActual != null && p.getNombre().equalsIgnoreCase(nombreActual)) {
                g.setFill(Color.rgb(255, 215, 0, 0.25));
                g.fillRect(centro - 140, y - 14, 280, separacion - 1);
                g.setFill(Color.GOLD);
            } else if (i % 2 == 0) {
                g.setFill(Color.WHITE);
            } else {
                g.setFill(Color.rgb(200, 210, 230));
            }
            g.fillText(posicion + nombre + puntos, centro, y);
        }
    }

    public void pintarBoton(GraphicsContext g, Rectangle boton, String texto, int tamano) {
        pintarBoton(g, boton, texto, null, tamano);
    }

    public void pintarBoton(GraphicsContext g, Rectangle boton, String texto, String segundaLinea, int tamano) {
        g.setFill(Color.rgb(0, 0, 0, 0.4));
        g.fillRoundRect(boton.x + 3, boton.y + 4, boton.width, boton.height, 16, 16);
        g.setFill(Color.rgb(40, 90, 200));
        g.fillRoundRect(boton.x, boton.y, boton.width, boton.height, 16, 16);
        g.setFill(Color.rgb(70, 125, 235));
        g.fillRoundRect(boton.x + 3, boton.y + 3, boton.width - 6, boton.height / 2 - 3, 12, 12);
        g.setStroke(Color.WHITE);
        g.setLineWidth(2);
        g.strokeRoundRect(boton.x, boton.y, boton.width, boton.height, 16, 16);
        g.setFill(Color.WHITE);
        g.setFont(Font.font("Arial", FontWeight.BOLD, tamano));
        g.setTextAlign(TextAlignment.CENTER);
        int centroX = boton.x + boton.width / 2;
        if (segundaLinea == null) {
            g.fillText(texto, centroX, boton.y + boton.height / 2 + tamano / 3);
        } else {
            g.fillText(texto, centroX, boton.y + boton.height / 2 - 4);
            g.setFill(Color.GOLD);
            g.fillText(segundaLinea, centroX, boton.y + boton.height / 2 + tamano);
        }
    }

    private void dibujarImagen(GraphicsContext g, String clave, int x, int y, int ancho, int alto) {
        Image imagen = juego.getGestor().getImagen(clave);
        if (imagen != null) {
            g.drawImage(imagen, x, y, ancho, alto);
        }
    }

    public Rectangle getBotonJugar() {
        return botonJugar;
    }

    public Rectangle getBotonInstrucciones() {
        return botonInstrucciones;
    }

    public Rectangle getBotonCambiarInicio() {
        return botonCambiarInicio;
    }

    public Rectangle getBotonSiguiente() {
        return botonSiguiente;
    }

    public Rectangle getBotonVolver() {
        return botonVolver;
    }

    public Rectangle getBotonSeguir() {
        return botonSeguir;
    }

    public Rectangle getBotonCambiar() {
        return botonCambiar;
    }

    public Rectangle getBotonMenu() {
        return botonMenu;
    }
}
