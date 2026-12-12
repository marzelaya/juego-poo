package juego.logica;

import java.util.ArrayList;

public class GestorOleadas {

    private ArrayList<Oleada> oleadas;
    private String materiaActual;
    private boolean bossAparecido;

    public GestorOleadas(int distanciaFinal) {
        oleadas = new ArrayList<Oleada>();
        materiaActual = "Matematicas y Geometria";
        bossAparecido = false;
        crearOleadas(distanciaFinal);
    }

    private void crearOleadas(int distanciaFinal) {
        oleadas.add(new Oleada(0, "Matematicas y Geometria",
                new String[] {"matematica", "matematica", "matematica"},
                new int[] {100, 224, 348}));
        oleadas.add(new Oleada(150, "Matematicas y Geometria",
                new String[] {"matematica", "matematica", "matematica", "matematica"},
                new int[] {60, 160, 290, 390}));
        oleadas.add(new Oleada(320, "Calculo I y II",
                new String[] {"calculo", "matematica", "calculo"},
                new int[] {80, 224, 370}));
        oleadas.add(new Oleada(480, "Calculo I y II",
                new String[] {"calculo", "calculo", "calculo"},
                new int[] {120, 224, 330}));
        oleadas.add(new Oleada(650, "Fisica I y II",
                new String[] {"fisica", "fisica"},
                new int[] {110, 340}));
        oleadas.add(new Oleada(820, "Fisica I y II",
                new String[] {"fisica", "calculo", "calculo", "fisica"},
                new int[] {60, 170, 280, 390}));
        oleadas.add(new Oleada(1000, "Fisica I y II",
                new String[] {"fisica", "fisica", "fisica"},
                new int[] {90, 224, 360}));
        oleadas.add(new Oleada(1150, "Repaso general",
                new String[] {"matematica", "calculo", "fisica", "calculo", "matematica"},
                new int[] {40, 130, 224, 320, 410}));
        oleadas.add(new Oleada(1300, "Algebra Lineal",
                new String[] {"matematica", "calculo", "matematica", "calculo"},
                new int[] {60, 170, 290, 390}));
        oleadas.add(new Oleada(1480, "Algebra Lineal",
                new String[] {"calculo", "calculo", "matematica", "matematica", "calculo"},
                new int[] {40, 130, 224, 320, 410}));
        oleadas.add(new Oleada(1660, "Ecuaciones Diferenciales",
                new String[] {"calculo", "fisica", "calculo"},
                new int[] {80, 224, 370}));
        oleadas.add(new Oleada(1840, "Ecuaciones Diferenciales",
                new String[] {"fisica", "calculo", "fisica", "calculo"},
                new int[] {60, 170, 290, 390}));
        oleadas.add(new Oleada(2020, "Fisica III",
                new String[] {"fisica", "fisica", "fisica", "fisica"},
                new int[] {60, 170, 290, 390}));
        oleadas.add(new Oleada(2200, "Repaso final",
                new String[] {"matematica", "calculo", "fisica", "fisica", "calculo", "matematica"},
                new int[] {30, 110, 190, 270, 350, 420}));
        oleadas.add(new Oleada(distanciaFinal, "Programacion Orientada a Objetos",
                new String[] {"boss"},
                new int[] {192}));
    }

    public void revisar(int distanciaRecorrida, int camaraY, int anchoMapa, ArrayList<Enemigo> enemigos) {
        for (int i = 0; i < oleadas.size(); i++) {
            Oleada oleada = oleadas.get(i);
            if (oleada.debeAparecer(distanciaRecorrida)) {
                if (oleada.getMateria().equals("Programacion Orientada a Objetos")) {
                    oleada.aparecer(camaraY + 40, anchoMapa, enemigos);
                    bossAparecido = true;
                } else {
                    oleada.aparecer(camaraY - 40, anchoMapa, enemigos);
                }
                materiaActual = oleada.getMateria();
            }
        }
    }

    public String getMateriaActual() {
        return materiaActual;
    }

    public boolean isBossAparecido() {
        return bossAparecido;
    }
}
