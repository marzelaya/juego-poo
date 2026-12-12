# Juego POO

Videojuego 2D de scroll vertical en Java con JavaFX (Canvas y AnimationTimer).

## Ejecutar

```
mvn javafx:run
```

Ejecutar desde la raíz del proyecto para que se encuentre la carpeta `recursos/`.

## Estructura

- `juego.ventana`: `Main` y `VentanaJuego` (ventana, teclas y ciclo de juego).
- `juego.logica`: `Juego`, `ObjetoJuego`, `Jugador`, `Enemigo`, `Bala`, `Obstaculo`, `Item`, `MapaTiles`, `GestorImagenes`.
- `recursos/`: imágenes `.png`. Para cambiar un sprite, reemplazar el archivo con el mismo nombre.

## Controles

Flechas o WASD para moverse en 8 direcciones, barra espaciadora para disparar.
