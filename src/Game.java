import java.util.Scanner;
import java.util.Random;

/**
 * Clase Game maneja la funcionalidad del juego CandyCrush.
 *
 * @author Josías Orozco
 * @version 1.0
 */
public class Game {
  /**
   * Cantidad de filas de la matriz del juego.
   */
  private int rows;

  /**
   * Cantidad de columnas de la matriz del juego.
   */
  private int columns;

  /**
   * Variable matrix para modificar el nivel del juego.
   */
  private Candy[][] matrix;

  /**
   * Analizador de estados del juego.
   */
  private LevelAnalyzer analyzer;

  /**
   * Array de colores de caramelos.
   */
  private int[] candy = {1, 2, 3, 4, 5, 6};
  /**
   * Nivel del juego.
   */
  private Level map;

  /**
   * Objeto tipo Random para generar elementos aleatorios.
   */
  private Random random;
  /**
   * Objeto tipo Scanner para leer de la entrada estándar.
   */
  private Scanner input;

  /**
   * Constructor de la clase Game.
   */
  public Game() {
    this.input = new Scanner(System.in);
    this.random = new Random();
  }

  /**
   * Método interactiveStart inicia el juego con la función
   * interactiva.
   */
  public void interactiveStart() {
    this.rows = 9;
    this.columns = 9;
    this.matrix = new Candy[this.rows][this.columns];
    this.map = new Level(this.rows, this.columns);
    this.analyzer = new LevelAnalyzer(this.rows, this.columns);
  }

  /**
   * Método loadLevel se encarga de cargar el nivel del juego desde
   * la entrada estándar (versión no interactiva).
   */
  public void loadLevel() {
    // Método solo para la versión no interactiva.
    this.rows = input.nextInt();
    this.columns = input.nextInt();
    this.matrix = new Candy[rows][columns];
    this.map = new Level(rows, columns);
    this.analyzer = new LevelAnalyzer(rows, columns);

    for (int i = 0; i < rows; i++) {
      for (int j = 0; j < columns; j++) {
        String aux = input.next();
        if (aux.equals("--")) {
          Candy newCandy = new Candy(0, '-');
          newCandy.deleteCandy();
          matrix[i][j] = newCandy;
          continue;
        }

        char type = aux.charAt(0);
        int color = Character.getNumericValue(aux.charAt(1));

        Candy newCandy = new Candy(color, type);
        matrix[i][j] = newCandy;
      }
    }

    // Termina de cargar el nivel.
    this.map.setLevel(this.matrix);
  }

  /**
   * Método run se encarga de ejecutar el juego.
   */
  public void run() {

    while (true) {
      fillCandy();
      analyzer.analyzeLevel(this.rows, this.columns, this.map);
      map.cleanConsole();
      map.printMatrix();

      int firstCandyX = 0;
      int firstCandyY = 0;
      int secondCandyX = 0;
      int secondCandyY = 0;

      if (!fillCandyAux(map.getLevel())
        && analyzer.analyzeLevel(this.rows, this.columns, this.map)) {

        map.cleanConsole();
        map.printMatrix();

        System.out.println("Escriba las coordenadas que desea intercambiar: ");
        System.out.println("Primer dulce (F, C): ");

        String coordRead = input.nextLine();
        Scanner coordInput = new Scanner(coordRead);

        // Verifica la entrada.
        if (coordInput.hasNextInt()) {
          firstCandyX = coordInput.nextInt();

          if (coordInput.hasNextInt()) {
            firstCandyY = coordInput.nextInt();
            if (firstCandyY < map.getColumns() && firstCandyY >= 0
            && firstCandyX < map.getRows() && firstCandyX >= 0) {
              break;
            } else {
              System.out.println("Las coordenadas son inválidas.");
              input.nextLine();
            }
          } else {
            System.out.println("Entrada inválida. Debes ingresar"
            + " dos números.");
            input.nextLine();
          }
        } else {
          System.out.println("Entrada inválida. Debes ingresar"
          + " dos números.");
          input.nextLine();
        }
        coordInput.close();

        // Segundo par de números.
        System.out.println("Segundo dulce (F, C): ");
        coordRead = input.nextLine();
        coordInput = new Scanner(coordRead);

        // Verificar la segunda entrada.
        if (coordInput.hasNextInt()) {
          secondCandyX = coordInput.nextInt();

          if (coordInput.hasNextInt()) {
            secondCandyY = coordInput.nextInt();
            if (secondCandyY < map.getColumns() && secondCandyY >= 0
            && secondCandyX < map.getRows() && secondCandyX >= 0) {
              break;
            } else {
              System.out.println("Las coordenadas son inválidas.");
              input.nextLine();
            }
          } else {
            System.out.println("Entrada inválida. Debes ingresar"
            + " dos números.");
            input.nextLine();
          }
        } else {
          System.out.println("Entrada inválida. Debes ingresar"
          + " dos números.");
          input.nextLine();
        }
        coordInput.close();
      }

      // Se almacena el state del mapa antes del swap.
      Candy[][] stateSaver = map.getLevel();
      swapCandy(firstCandyX, firstCandyY, secondCandyX,
        secondCandyY, map.getLevel());

      if (analyzer.analyzeLevel(this.rows, this.columns, this.map)) {
        map.setLevel(stateSaver);
      } else {
        continue;
      }
    }
  }

  /**
   * Método fillCandy permite llenar la matriz de caramelos.
   */
  public void fillCandy() {
    while (true) {
      if (!fillCandyAux(map.getLevel())) {
        return;
      }

      // Llena los espacios vacíos de la primera hilera.
      for (int i = 0; i < this.columns; i++) {
        if (!map.getLevel()[0][i].getStatus()) {
          int colorAux = candy[random.nextInt(5)];
          map.getLevel()[0][i] = new Candy(colorAux, 'R');
        }
      }
      map.cleanConsole();
      map.printMatrix();
      try {
        Thread.sleep(500);
      } catch (InterruptedException e) { }

      for (int y = rows - 2; y >= 0; y--) {
        for (int z = 0; z < columns; z++) {
          if (!map.getLevel()[y + 1][z].getStatus()) {

            Candy aux = map.getLevel()[y][z];
            map.getLevel()[y][z] = map.getLevel()[y + 1][z];
            map.getLevel()[y + 1][z] = aux;

          }
        }
      }
    }
  }

  private void swapCandy(final int firstX, final int firstY, final int secondX,
    final int secondY, final Candy[][] level) {

      // Swap de candy.
      Candy aux = level[firstX][firstY];
      level[firstX][firstY] = level[secondX][secondY];
      level[secondX][secondY] = aux;
  }

  // Auxiliar que verifica si hay espacios vacíos.
  private boolean fillCandyAux(final Candy[][] matrix) {
    boolean hasEmptySpaces = false;

    for (int i = 0; i < this.rows; i++) {
      for (int j = 0; j < this.columns; j++) {
        if (!matrix[i][j].getStatus()) {
          hasEmptySpaces = true;
        }
      }
    }

    return hasEmptySpaces;
  }

  /**
   * Método stop se encarga de cerrar el objeto tipo Scanner.
   */
  public void stop() {
    this.input.close();
  }
}

