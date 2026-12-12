package juego.logica;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class GestorPuntuaciones {

    private static final int MAXIMO = 10;
    private static final String ARCHIVO_JUGADOR = "ultimo_jugador.txt";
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
        quitarRepetidos();
        ordenar();
        recortar();
    }

    private void quitarRepetidos() {
        for (int i = 0; i < lista.size(); i++) {
            for (int j = lista.size() - 1; j > i; j--) {
                if (lista.get(i).getNombre().equalsIgnoreCase(lista.get(j).getNombre())) {
                    if (lista.get(j).getPuntos() > lista.get(i).getPuntos()) {
                        lista.get(i).setPuntos(lista.get(j).getPuntos());
                    }
                    lista.remove(j);
                }
            }
        }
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

    public boolean entraEnTop(String nombre, int puntos) {
        Puntuacion existente = buscar(nombre);
        if (existente != null) {
            return puntos > existente.getPuntos();
        }
        return entraEnTop(puntos);
    }

    public Puntuacion buscar(String nombre) {
        String limpio = limpiarNombre(nombre);
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getNombre().equalsIgnoreCase(limpio)) {
                return lista.get(i);
            }
        }
        return null;
    }

    public String limpiarNombre(String nombre) {
        if (nombre == null || nombre.trim().length() == 0) {
            return "Anonimo";
        }
        String limpio = nombre.trim().replace(";", " ");
        if (limpio.length() > 15) {
            limpio = limpio.substring(0, 15);
        }
        return limpio;
    }

    public boolean agregar(String nombre, int puntos) {
        String limpio = limpiarNombre(nombre);
        Puntuacion existente = buscar(limpio);
        if (existente != null) {
            if (puntos <= existente.getPuntos()) {
                return false;
            }
            existente.setPuntos(puntos);
        } else {
            if (!entraEnTop(puntos)) {
                return false;
            }
            lista.add(new Puntuacion(limpio, puntos));
        }
        ordenar();
        recortar();
        guardar();
        return true;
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

    public String cargarUltimoJugador() {
        File archivo = new File(ARCHIVO_JUGADOR);
        if (!archivo.exists()) {
            return null;
        }
        String nombre = null;
        BufferedReader lector = null;
        try {
            lector = new BufferedReader(new FileReader(archivo));
            String linea = lector.readLine();
            if (linea != null && linea.trim().length() > 0) {
                nombre = limpiarNombre(linea);
            }
        } catch (IOException e) {
            System.out.println("No se pudo leer " + ARCHIVO_JUGADOR);
        } finally {
            if (lector != null) {
                try {
                    lector.close();
                } catch (IOException e) {
                }
            }
        }
        return nombre;
    }

    public void guardarUltimoJugador(String nombre) {
        FileWriter escritor = null;
        try {
            escritor = new FileWriter(ARCHIVO_JUGADOR);
            escritor.write(nombre + "\n");
        } catch (IOException e) {
            System.out.println("No se pudo guardar " + ARCHIVO_JUGADOR);
        } finally {
            if (escritor != null) {
                try {
                    escritor.close();
                } catch (IOException e) {
                }
            }
        }
    }

    public ArrayList<Puntuacion> getLista() {
        return lista;
    }
}
