package juego.logica;

import java.io.File;
import java.util.HashMap;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Sonido {

    private HashMap<String, Clip> sonidos;

    public Sonido() {
        sonidos = new HashMap<String, Clip>();
        cargar("disparo", "recursos/sonidos/disparo.wav");
        cargar("explosion", "recursos/sonidos/explosion.wav");
        cargar("victoria", "recursos/sonidos/victoria.wav");
        cargar("gameover", "recursos/sonidos/gameover.wav");
    }

    private void cargar(String nombre, String ruta) {
        try {
            File archivo = new File(ruta);
            if (!archivo.exists()) {
                return;
            }
            AudioInputStream entrada = AudioSystem.getAudioInputStream(archivo);
            Clip clip = AudioSystem.getClip();
            clip.open(entrada);
            sonidos.put(nombre, clip);
        } catch (Exception e) {
        }
    }

    public void reproducir(String nombre) {
        try {
            Clip clip = sonidos.get(nombre);
            if (clip == null) {
                return;
            }
            if (clip.isRunning()) {
                clip.stop();
            }
            clip.setFramePosition(0);
            clip.start();
        } catch (Exception e) {
        }
    }
}
