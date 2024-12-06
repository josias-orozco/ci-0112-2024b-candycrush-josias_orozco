# Proyecto programado #2: Juego CandyCrush en la terminal

## Introducción

**Candy Crush** es un videojuego de tipo *puzzle match-3* (emparejamiento de tres), desarrollado por King. El objetivo principal es intercambiar caramelos adyacentes para formar líneas horizontales o verticales de al menos tres caramelos del mismo color, lo que hace que estos desaparezcan y caigan nuevos caramelos desde la parte superior.

## Mecánicas principales

- **Emparejamiento:** Combina tres o más caramelos del mismo color para eliminarlos.
- **Creación de caramelos especiales:** Al crear *matches* con ciertos patrones específicos, se pueden formar caramelos especiales.

## Caramelos especiales

Al combinar más de tres caramelos, se generan caramelos especiales que tienen efectos únicos:

- **Caramelo de rayas:** Destruye una columna o una fila entera. Se genera al crear un match, horizontal o vertical, de 4 caramelos.
- **Caramelo empaquetado:** Provoca que los ocho elementos alrededor suyo sean destruidos.
- **Bomba de color:** Destruye todos los elementos de su mismo color que están en el tablero.

## Objetivo del proyecto

El programa debe leer y verificar que cada tablero provisto por los usuarios sea válido. Debe reportar el texto invalid input si detecta una entrada con valores faltantes, letras que no forman parte de los códigos de elementos, números fuera del rango esperado, o símbolos que no forman parte de las representaciones esperadas, con el fin de advertir a los usuarios para que puedan corregirlo. Una vez detectado un tablero no válido, el programa se detiene y no continúa procesando más tableros.

Además, se tendrá la opción de implementar una función interactiva al juego, permitiendo al jugador hacer movimientos dentro del tablero y hacer matches a su gusto.

## Reglas del analizador

### 1. **Buscar la Próxima Combinación con Mayor Prioridad**

- Se debe buscar la combinación de mayor prioridad disponible.
- Si existen dos combinaciones con igual prioridad:
  - Se procesará primero la combinación que se encuentra más arriba y a la izquierda (en orden natural de lectura: de izquierda a derecha y de arriba a abajo).
- **Combinaciones de 5 o más elementos** tienen la misma prioridad, independientemente de su tamaño.
- Si en una celda se forma tanto una combinación **horizontal** como **vertical** del mismo tamaño, **se escogerá la vertical** para generar un efecto más hilarante debido a la gravedad.

### 2. **Eliminar Elementos de la Combinación de Mayor Prioridad**

- Los elementos que conforman la combinación deben eliminarse.
- Si la combinación incluye un **elemento especial** (rayado, empaquetado o bomba de color):
  - Se deben eliminar también los elementos afectados por el efecto especial de dicho elemento.

### 3. **Generar un Elemento Especial**

- Si la combinación eliminada genera un elemento especial, se debe crear dicho elemento en el tablero según las reglas definidas.

### 4. **Desplazar los Elementos Hacia Abajo (Simular Gravedad)**

- Los elementos sobre las posiciones vacías deben desplazarse hacia abajo.
- No se deben generar nuevos elementos desde la parte superior para reemplazar los espacios vacíos (Esta regla no es válida si se decide hacer interactivo).

### 5. **Repetir el Proceso**

- Repetir desde el **paso 1** para buscar nuevas combinaciones.
- El proceso se detiene cuando **ya no se detectan combinaciones** disponibles, incluso si las combinaciones fueron provocadas por eliminaciones anteriores o por la gravedad (Ya que la versión interactiva posee generació aleatoria de caramelos, esta parte se excluye si se implementa).

## Instrucciones de compilado y ejecución

1. **Compilar el proyecto**
   - Navegue al directorio en donde se encuentran los archivos **.java**, por ejemplo:
     `cd src`
   - Compile los archivos **.java** presentes en el directiorio con el comando: `javac src/*.java -d build/`
   - Convierta todos los archivos **.class** presentes en build en un **.jar** con el comando: `jar cfe bin/CandyCrush.jar Main -C build .`

2. **Ejecutar el programa**
   - Una vez que la compilación sea exitosa, puede ejecutar el juego (**.jar**) con el siguiente comando: `java -jar bin/CandyCrush.jar`

### Dentro del juego

- Una vez inicido el programa, se le mostrará un menú como el siguiente:

  ``` Java
    ¡Bienvenido al juego CandyCrush!
      1. Empezar el videojuego   
      2. Instrucciones
      3. Créditos
      4. Salir
  ```

  Usted deberá elegir alguna de las opciones, ingresando el número respectivo en la consola.

- Si selecciona la opción **1** para empezar el videojuego, se le mostrará un tablero similar al siguiente:

  ``` Java
     
     🟠 🟢 🔴 🔴 🔵 🔴 🟢 🔵 🔵 
     🟡 🔵 🟡 🔵 🟠 🔴 🟠 🟢 🔴 
     🔴 🟢 🟢 🔴 🔵 🟡 🔴 🔵 🟢 
     🔴 🟠 🔵 🔴 🔵 🟠 🔵 🔵 🔴 
     🟠 🔴 🔴 🟢 🟡 🟢 🔴 🔴 🔵 
     🟡 🔴 🟨 🔵 🔴 🔵 🔵 🟠 🔴 
     🔵 🟡 🟢 🟢 🟠 🟢 🟡 🟢 🔵 
     🟡 🔴 🟡 🟢 🔵 🟡 🔴 🟡 🔵 
     🟡 🔵 🟡 🔴 🔵 🔴 🟠 🟢 🟡 

    Escriba las coordenadas que desea intercambiar: 
    Primer dulce (F, C):
  ```

    Las columnas y filas estarán numeradas y usted deberá elegir dos coordenadas (adyacentes) para intercambiar. El objetivo del juego es crear tantas matches y combinaciones como sea posible. A continuación se muestran las instrucciones dentro del juego:

    ``` Java
    - El juego inicia generando caramelos aleatorios,
      usted debera intercambiar posiciones (adyacentes) que
      le permitan crear matches o elementos especiales.

    - Para hacer un intercambio, ingrese las coordenadas de ambos
      caramelos. El movimiento solo es valido si son adyacentes, es
      decir, que esten próximos hacia arriba, abajo, izquierda o
      derecha.

    - Un match de 5 caramelos o más en dirección vertical u horizontal
      creará una bomba de color (🍓🫐🍋🍊🍇).

    - Un match de 4 caramelos o más en dirección vertical u horizontal
      creara un elemento de rayas (V: 🟥🟦🟨🟧🟩🟪 o H:💔💙💛🧡💚💜).

    - Un match en forma de L o T creará un elemento wrapped
      (🍁💎🌟🎃🍀👾).

    - Un match de 3 énicamente eliminará los caramelos (R:🔴🔵🟡🟠🟢🟣).
  ```

## Créditos

- **Nombre:** Josías Orozco Rivera
- **Carnet:** C4I127
- **Contacto:** [josias.orozco at ucr.ac.cr](josias.orozco@ucr.ac.cr)
- II-2024
