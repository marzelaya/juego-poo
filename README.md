# Juego POO

Videojuego 2D de scroll vertical en Java con JavaFX (Canvas y AnimationTimer).

## Ejecutar

```
mvn javafx:run
```

Ejecutar desde la raíz del proyecto para que se encuentre la carpeta `recursos/`.

## Estructura

- `juego.ventana`: `Main` y `VentanaJuego` (ventana, teclas y ciclo de juego).
- `juego.logica`: `Juego`, `ObjetoJuego`, `Jugador`, `Enemigo`, `Bala`, `Obstaculo`, `Item`, `MapaTiles`, `GestorImagenes`, `EnemigoMatematica`, `EnemigoCalculo`, `EnemigoFisica`, `BossPOO`, `ProyectilEnemigo`, `Oleada`, `GestorOleadas`.
- `recursos/`: imágenes `.png`. Para cambiar un sprite, reemplazar el archivo con el mismo nombre.

## Controles

Flechas o WASD para moverse en 8 direcciones, barra espaciadora para disparar.

## Enemigos y oleadas

Las oleadas aparecen según `distanciaRecorrida`, siempre en el mismo orden: Matemáticas y Geometría, Cálculo I y II, Física I y II, un repaso general y al final el jefe de Programación Orientada a Objetos.

- Matemáticas: 1 disparo, persigue al jugador.
- Cálculo: 2 disparos, más rápido y en zigzag.
- Física: 3 disparos, dispara proyectiles y embiste cuando está cerca.
- Jefe POO: 40 de vida, se mueve horizontalmente arriba, dispara e invoca enemigos de Matemáticas.

Chocar con un obstáculo es Game Over. Tocar un enemigo o un proyectil quita una vida.
