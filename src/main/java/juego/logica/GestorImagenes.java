package juego.logica;

import java.io.File;
import java.util.HashMap;
import javafx.scene.image.Image;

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
        File directorio = new File(carpeta);
        File[] archivos = directorio.listFiles();
        if (archivos == null) {
            System.out.println("No se encontro la carpeta " + carpeta);
            return;
        }
        for (int i = 0; i < archivos.length; i++) {
            String nombre = archivos[i].getName();
            if (nombre.toLowerCase().endsWith(".png")) {
                Image imagen = new Image(archivos[i].toURI().toString());
                String clave = nombre.substring(0, nombre.length() - 4);
                imagenes.put(clave, imagen);
            }
        }
    }

    public Image getImagen(String clave) {
        return imagenes.get(clave);
    }

    public boolean existe(String clave) {
        return imagenes.containsKey(clave);
    }

    public int getCantidad() {
        return imagenes.size();
    }
}
