package juego.logica;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class GestorPuntuaciones {

    private static final int MAXIMO = 10;
    private String rutaArchivo;
    private ArrayList<Puntuacion> lista;

    public GestorPuntuaciones(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        this.lista = new ArrayList<Puntuacion>();
        cargar();
    }

    public void cargar() {
        lista.clear();
        File archivo = new File(rutaArchivo);
        if (!archivo.exists()) {
            return;
        }
        BufferedReader lector = null;
        try {
            lector = new BufferedReader(new FileReader(archivo));
            String linea = lector.readLine();
            while (linea != null) {
                String[] partes = linea.split(";");
                if (partes.length == 2) {
                    try {
                        String nombre = partes[0].trim();
                        int puntos = Integer.parseInt(partes[1].trim());
                        lista.add(new Puntuacion(nombre, puntos));
                    } catch (NumberFormatException e) {
                    }
                }
                linea = lector.readLine();
            }
        } catch (IOException e) {
            System.out.println("No se pudo leer " + rutaArchivo);
        } finally {
            if (lector != null) {
                try {
                    lector.close();
                } catch (IOException e) {
                }
            }
        }
        ordenar();
        recortar();
    }

    public void guardar() {
        FileWriter escritor = null;
        try {
            escritor = new FileWriter(rutaArchivo);
            for (int i = 0; i < lista.size(); i++) {
                Puntuacion p = lista.get(i);
                escritor.write(p.getNombre() + ";" + p.getPuntos() + "\n");
            }
        } catch (IOException e) {
            System.out.println("No se pudo guardar " + rutaArchivo);
        } finally {
            if (escritor != null) {
                try {
                    escritor.close();
                } catch (IOException e) {
                }
            }
        }
    }

    public boolean entraEnTop(int puntos) {
        if (puntos <= 0) {
            return false;
        }
        if (lista.size() < MAXIMO) {
            return true;
        }
        return puntos > lista.get(lista.size() - 1).getPuntos();
    }

    public void agregar(String nombre, int puntos) {
        if (nombre == null || nombre.trim().length() == 0) {
            nombre = "Anonimo";
        }
        nombre = nombre.trim().replace(";", " ");
        if (nombre.length() > 15) {
            nombre = nombre.substring(0, 15);
        }
        lista.add(new Puntuacion(nombre, puntos));
        ordenar();
        recortar();
        guardar();
    }

    private void ordenar() {
        for (int i = 0; i < lista.size() - 1; i++) {
            for (int j = 0; j < lista.size() - 1 - i; j++) {
                if (lista.get(j).getPuntos() < lista.get(j + 1).getPuntos()) {
                    Puntuacion temporal = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, temporal);
                }
            }
        }
    }

    private void recortar() {
        while (lista.size() > MAXIMO) {
            lista.remove(lista.size() - 1);
        }
    }

    public ArrayList<Puntuacion> getLista() {
        return lista;
    }
}
