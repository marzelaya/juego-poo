package juego.logica;

import java.util.ArrayList;

public class Oleada {

    private int distancia;
    private String materia;
    private String[] tipos;
    private int[] posicionesX;
    private boolean aparecida;

    public Oleada(int distancia, String materia, String[] tipos, int[] posicionesX) {
        this.distancia = distancia;
        this.materia = materia;
        this.tipos = tipos;
        this.posicionesX = posicionesX;
        this.aparecida = false;
    }

    public boolean debeAparecer(int distanciaRecorrida) {
        return !aparecida && distanciaRecorrida >= distancia;
    }

    public void aparecer(int yAparicion, int anchoMapa, ArrayList<Enemigo> enemigos) {
        for (int i = 0; i < tipos.length; i++) {
            int posicionX = posicionesX[i];
            int posicionY = yAparicion - i * 20;
            if (tipos[i].equals("matematica")) {
                enemigos.add(new EnemigoMatematica(posicionX, posicionY));
            } else if (tipos[i].equals("calculo")) {
                enemigos.add(new EnemigoCalculo(posicionX, posicionY));
            } else if (tipos[i].equals("fisica")) {
                enemigos.add(new EnemigoFisica(posicionX, posicionY));
            } else if (tipos[i].equals("boss")) {
                enemigos.add(new BossPOO(posicionX, yAparicion, anchoMapa));
            }
        }
        aparecida = true;
    }

    public String getMateria() {
        return materia;
    }

    public int getDistancia() {
        return distancia;
    }
}
