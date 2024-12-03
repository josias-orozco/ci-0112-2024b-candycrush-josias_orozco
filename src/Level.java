import java.util.Random;
import java.util.Scanner;
/**
 * Clase Level genera un objeto tipo Level que corresponde a
 * la matriz principal del juego CandyCrush.
 *
 * @author Josías Orozco
 * @version 1.0
 */
public class Level {
  /**
   * Cantidad de filas de la matriz.
   */
  private int rows;

  /**
   * Cantidad de columnas de la matriz.
   */
  private int columns;

  /**
   * Array de caramelos de distinto color.
   */
  private String[] candy = {"R1", "R2", "R3", "R4", "R5", "R6"};

  /**
   * Matriz de objetos tipo Candy.
   */
  private Candy[][] levelMap;

  /**
   * Objeto tipo random para obtener números aleatorios.
   */
  private Random random;

  /**
   * Objeto tipo Scanner para leer de la entrada estándar.
   */
  private Scanner input;

  /**
   * Constructor de la clase Level.
   * @param rows Recibe la cantidad de filas de la matriz.
   * @param colums Recibe la cantidad de columnas de la matriz.
   */
  public Level(final int rows, final int colums) {
    this.rows = rows;
    this.columns = colums;
    this.levelMap = new Candy[rows][colums];
    this.random = new Random();
    this.input = new Scanner(System.in);
    //fillCanvas();
  }

  /**
   * Método getRows devuelve la cantidad de filas.
   * @return Cantidad de filas.
   */
  public int getRows() {
    return this.rows;
  }

  /**
   * Método getColumns devuelve la cantidad de columnas.
   * @return Cantidad de columnas.
   */
  public int getColumns() {
    return this.columns;
  }

  /*
  private void fillCanvas() {
    for (int i = 0; i < getRows(); i++) {
      for (int j = 0; j < getColumns(); j++) {
        levelMap[i][j] = "--";
      }
    }
  }
  */

  /**
   * Método printMatrix permite imprimir el nivel en la
   * salida estándar.
   */
  public void printMatrix() {
    for (int i = 0; i < getRows(); i++) {
      for (int j = 0; j < getColumns(); j++) {
        System.out.print(levelMap[i][j] + " ");
      }
      System.out.println();
    }
    System.out.println();
  }

  /**
   * Método getLevel devuelve la matriz del nivel.
   * @return Matriz del nivel.
   */
  public Candy[][] getLevel() {
    return this.levelMap;
  }

  /**
   * Método setLevel permite definir el nivel de la clase Level.
   * @param level Recibe una matriz.
   */
  public void setLevel(final Candy[][] level) {
    this.levelMap = level;
  }

  /**
   * Método cleanConsole permite limpiar la salida estándar.
   */
  public void cleanConsole() {
    System.out.print("\033[H\033[2J");
    System.out.flush();
  }


  /**
   * Método toString de la clase Level.
   */
  @Override
  public String toString() {
    String txt = "";
    for (int i = 0; i < getRows(); i++) {
      for (int j = 0; j < getColumns(); j++) {
        txt = txt + "[" + levelMap[i][j] + "] ";
      }
      txt = txt + "\n";
    }
    return txt;
  }
}
