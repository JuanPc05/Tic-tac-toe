## Juego de tic-tac-toe

## Pasos a seguir

1. Necesitamos un tablero de 3x3. Lo crearemos importando algunas librerías y usando componentes de Swing.
2. Haremos que en cada turno se alterne entre un jugador y el otro para controlar quién está jugando en cada turno.
3. Cuando se llene el tablero sin ganador, habrá un empate.

### ¿Cuáles serán las clases a utilizar?

1. **Java Swing**: Es una biblioteca gráfica (GUI) incluida en Java que permite crear interfaces de usuario de escritorio.

   Componentes típicos de Swing:

    - `JFrame` → Ventana principal
    - `JButton` → Botón
    - `JTextField` → Campo de texto
    - `JLabel` → Etiqueta
    - `JPanel` → Contenedor
    - `JTable` → Tabla
2. **Java Color**: Es una clase que representa colores usando valores RGB, y Swing/AWT la usa para pintar:

   - `Fondos` (setBackground)
   - `Textos` (setForeground)
   - `Bordes`
   - `Figuras dibujadas`

### **Lógica del juego**: 
Clases para manejar el estado del tablero, comprobación de ganador y alternancia de turnos.

    - `Board` → Representa el tablero (3x3) y operaciones sobre él.
    - `Game` → Controla el flujo del juego (turnos, inicio, reinicio).
    - `Player` → Representa a los jugadores (X y O).

### **Interacción / Controladores**: 
Clases o listeners que conectan la UI con la lógica (p. ej. `ActionListener` para botones).

### Usaremos la documentacion JavaDoc:

`Esto significa que usaremos comentarios del tipo /** que java interpreta como comentarios especiales para crear documentacion`

Dentro de JavaDoc cada etiqueta tiene un significado

`@param` → describe un parámetro del método/constructor

`@return` → describe lo que devuelve un método

`@throws` → describe excepciones que puede lanzar
## Imports sugeridos (Java)
```java
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
