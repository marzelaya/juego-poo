# Juego POO

Videojuego 2D de scroll vertical en Java con JavaFX (Canvas y AnimationTimer).

## Ejecutar

```
mvn javafx:run
```

Ejecutar desde la raíz del proyecto para que se encuentre la carpeta `recursos/`.

## Estructura

- `juego.ventana`: `Main` y `VentanaJuego` (ventana, teclas y ciclo de juego).
- `juego.logica`: `Juego`, `ObjetoJuego`, `Jugador`, `Enemigo`, `Bala`, `Obstaculo`, `Item`, `MapaTiles`, `GestorImagenes`, `EnemigoMatematica`, `EnemigoCalculo`, `EnemigoFisica`, `BossPOO`, `ProyectilEnemigo`, `Oleada`, `GestorOleadas`, `GestorPuntuaciones`, `Puntuacion`, `Sonido`, `Pantallas`.
- `recursos/`: imágenes `.png`. Para cambiar un sprite, reemplazar el archivo con el mismo nombre.
- `recursos/sonidos/`: efectos `.wav` (disparo, explosion, victoria, gameover). Si falta alguno, el juego sigue sin sonido.

## Controles

Flechas o WASD para moverse en 8 direcciones, barra espaciadora para disparar. Tecla G: activa o desactiva el modo dios para pruebas (no se pierden vidas ni se pierde con las computadoras; esa partida no cuenta para el Top 10). En los menús: clic en los botones, Enter para jugar o reiniciar, Escape para volver al inicio.

## Enemigos y oleadas

Las oleadas aparecen según `distanciaRecorrida`, siempre en el mismo orden: Matemáticas y Geometría, Cálculo I y II, Física I y II, Repaso general, Álgebra Lineal, Ecuaciones Diferenciales, Física III, Repaso final y al final el jefe de Programación Orientada a Objetos.

- Matemáticas: 1 disparo, persigue al jugador.
- Cálculo: 2 disparos, más rápido y en zigzag.
- Física: 3 disparos, dispara proyectiles y embiste cuando está cerca.
- Jefe POO: 70 de vida, se mueve horizontalmente arriba, dispara e invoca enemigos de Matemáticas.

Cada 250 píxeles de distancia recorrida aparece un obstáculo nuevo en una posición aleatoria arriba de la pantalla, sin caer sobre muros ni tapar todo el paso. Se guarda en el `ArrayList` de obstáculos y se elimina cuando sale por abajo de la pantalla. Chocar con un obstáculo es Game Over. Tocar un enemigo o un proyectil (los ceros) quita una vida. El jugador empieza con 4 vidas. Los enemigos y los ceros no atraviesan las paredes. Para perseguir al jugador, cada enemigo se mueve en x y en y hacia él. Si al moverse choca con una pared, prueba moverse solo en x o solo en y para deslizarse por la pared; si las dos direcciones están bloqueadas, camina de lado durante un momento hasta encontrar por dónde pasar. Si un enemigo se te pega mientras eres invulnerable, se queda encima; los lápices salen desde el jugador, así que también le pegan. La zona del jefe es abierta, con pocos lugares para cubrirse.

## Ítems y habilidades

Están colocados en posiciones fijas del mapa:

- Café: recupera 1 vida.
- Tutoría (escudo azul): aguanta el siguiente golpe; si te lo da un libro, el libro se destruye.
- Calculadora: dispara 3 lápices hacia arriba durante 10 segundos.
- Guía A+: puntos extra.

## Puntuaciones y jugador

Las 10 mejores puntuaciones se guardan en `puntuaciones.txt` en la raíz del proyecto, una por línea con el formato `Nombre;Puntos`, ordenadas de mayor a menor con ordenamiento burbuja. Los nombres no se repiten: si un jugador vuelve a entrar con el mismo nombre (sin importar mayúsculas), se actualiza su registro solo si mejoró su puntaje.

La primera vez que se logra un récord aparece un cuadro de diálogo para escribir el nombre. Ese nombre se recuerda en `ultimo_jugador.txt`, así que en las siguientes partidas el récord se guarda solo. Al terminar se puede elegir "Seguir como" el mismo jugador, "Cambiar jugador" (pide otro nombre) o volver al menú.

## Pantallas

- Inicio: título, botones Jugar, Instrucciones y Cambiar jugador, y el Top 10.
- Instrucciones: la historia del juego y qué cosas son buenas o malas (el café recupera 1 vida, la guía A+ da 50 puntos, los libros y los ceros quitan vida, tocar una computadora es Game Over).
- Durante el juego: puntos, materia actual y corazones de vida.
- Victoria y Game Over con el Top 10.
