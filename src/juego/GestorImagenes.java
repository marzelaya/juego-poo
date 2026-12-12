package juego;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import javax.imageio.ImageIO;

public class GestorImagenes {

    private HashMap<String, Image> imagenes;
    private String carpeta;

    public GestorImagenes(String carpeta) {
        this.carpeta = carpeta;
        imagenes = new HashMap<String, Image>();
    }

    public GestorImagenes() {
        this("recursos");
    }

    public void cargarImagenes() {
        crearPlaceholders();
        File directorio = new File(carpeta);
        File[] archivos = directorio.listFiles();
        if (archivos == null) {
            return;
        }
        for (int i = 0; i < archivos.length; i++) {
            String nombre = archivos[i].getName();
            if (nombre.toLowerCase().endsWith(".png")) {
                try {
                    Image imagen = ImageIO.read(archivos[i]);
                    String clave = nombre.substring(0, nombre.length() - 4);
                    imagenes.put(clave, imagen);
                } catch (IOException e) {
                    System.out.println("No se pudo cargar " + nombre);
                }
            }
        }
    }

    public Image getImagen(String clave) {
        return imagenes.get(clave);
    }

    public int getCantidad() {
        return imagenes.size();
    }

    private void crearPlaceholders() {
        File directorio = new File(carpeta);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }
        crearCuadro("tile0", 48, 48, new Color(200, 200, 190), new Color(170, 170, 160));
        crearCuadro("tile1", 48, 48, new Color(110, 70, 40), new Color(70, 40, 20));
        crearCuadro("tile2", 48, 48, new Color(120, 180, 230), new Color(80, 140, 200));
        crearCuadro("jugador", 32, 32, new Color(40, 90, 200), Color.WHITE);
        crearCuadro("obstaculo", 40, 40, new Color(90, 90, 90), Color.BLACK);
        crearCuadro("enemigo1", 32, 32, new Color(200, 40, 40), Color.BLACK);
        crearCuadro("enemigo2", 32, 32, new Color(230, 130, 20), Color.BLACK);
        crearCuadro("enemigo3", 32, 32, new Color(150, 40, 180), Color.BLACK);
        crearCirculo("bala", 8, 14, Color.YELLOW);
        crearCirculo("item_cafe", 24, 24, new Color(120, 70, 30));
        crearCirculo("item_puntos", 24, 24, new Color(240, 200, 0));
    }

    private void crearCuadro(String clave, int ancho, int alto, Color relleno, Color borde) {
        File archivo = new File(carpeta, clave + ".png");
        if (archivo.exists()) {
            return;
        }
        BufferedImage imagen = new BufferedImage(ancho, alto, BufferedImage.TYPE_INT_ARGB);
        Graphics g = imagen.getGraphics();
        g.setColor(relleno);
        g.fillRect(0, 0, ancho, alto);
        g.setColor(borde);
        g.drawRect(0, 0, ancho - 1, alto - 1);
        g.dispose();
        guardar(imagen, archivo);
    }

    private void crearCirculo(String clave, int ancho, int alto, Color relleno) {
        File archivo = new File(carpeta, clave + ".png");
        if (archivo.exists()) {
            return;
        }
        BufferedImage imagen = new BufferedImage(ancho, alto, BufferedImage.TYPE_INT_ARGB);
        Graphics g = imagen.getGraphics();
        g.setColor(relleno);
        g.fillOval(0, 0, ancho - 1, alto - 1);
        g.setColor(Color.BLACK);
        g.drawOval(0, 0, ancho - 1, alto - 1);
        g.dispose();
        guardar(imagen, archivo);
    }

    private void guardar(BufferedImage imagen, File archivo) {
        try {
            ImageIO.write(imagen, "png", archivo);
        } catch (IOException e) {
            System.out.println("No se pudo crear " + archivo.getName());
        }
    }
}
