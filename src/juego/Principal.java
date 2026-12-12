package juego;

import javax.swing.JFrame;

public class Principal {

    public static void main(String[] args) {
        JFrame ventana = new JFrame("Juego POO");
        PanelJuego panel = new PanelJuego();
        ventana.add(panel);
        ventana.pack();
        ventana.setResizable(false);
        ventana.setLocationRelativeTo(null);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setVisible(true);
        panel.requestFocusInWindow();
        panel.iniciar();
    }
}
