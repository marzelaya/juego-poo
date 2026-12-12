package juego.logica;

public class ProyectilEnemigo extends ObjetoJuego {

    private int velocidadX;
    private int velocidadY;

    public ProyectilEnemigo(int x, int y, int destinoX, int destinoY, int rapidez) {
        super(x, y, 10, 10, "proyectil");
        int distanciaX = destinoX - x;
        int distanciaY = destinoY - y;
        double distancia = Math.sqrt(distanciaX * distanciaX + distanciaY * distanciaY);
        if (distancia == 0) {
            velocidadX = 0;
            velocidadY = rapidez;
        } else {
            velocidadX = (int) Math.round(distanciaX / distancia * rapidez);
            velocidadY = (int) Math.round(distanciaY / distancia * rapidez);
        }
        if (velocidadX == 0 && velocidadY == 0) {
            velocidadY = rapidez;
        }
    }

    @Override
    public void actualizar() {
        x = x + velocidadX;
        y = y + velocidadY;
    }
}
