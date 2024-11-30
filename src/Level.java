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
  private int rows;
  private int columns;
  private String[] candy = { "R1", "R2", "R3", "R4", "R5", "R6"};
  private String[][] levelMap;
  private Random random;
  private MatchFinder finder;
  private Scanner input = new Scanner(System.in);
  /**
   * Constructor de la clase Level.
   * @param rows Recibe la cantidad de filas de la matriz.
   * @param colums Recibe la cantidad de columnas de la matriz.
   */
  public Level(int rows, int colums) {
    this.rows = rows;
    this.columns = colums;
    this.levelMap = new String[rows][colums];
    this.finder = new MatchFinder(rows, colums);
    random = new Random();
    fillCanvas();
    //fillCandy();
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
   * @return
   */
  public int getColumns() {
    return this.columns;
  }

  /**
   * Método generateLevel se encarga de llenar la matriz inicial
   * con caramelos.
   */
  private void  fillCandy() {
    while (true) {
      // Sube todas las posiciones que tengan un espacio abajo.
      for (int i = 0; i < getRows(); i++) {
        for (int j = getRows() - 2; j >= 0; j--) {
          for (int k = 0; k < getColumns(); k++) {
            if(levelMap[j + 1][k].equals("--")) {
              String aux = levelMap[j][k];
              levelMap[j][k] = levelMap[j + 1][k];
              levelMap[j + 1][k] = aux;

            }
          }
        }
        // Llena los espacios vacíos de la primera hilera.
        boolean hasTopMatches = true;
        while(hasTopMatches) {
          hasTopMatches = false;
          for (int l = 0; l < getColumns(); l++) {
            if (levelMap[0][l].equals("--")) {
              levelMap[0][l] = this.candy[random.nextInt(5)];
              
            }
          }
          // Verifica que la hilera generada no tenga matches.
          /*for (int m = 0; m < getColumns() - 2; m++) {
            if(levelMap[0][m].equals(levelMap[0][m + 1]) && levelMap[0][m].equals(levelMap[0][m + 2])) {
              hasTopMatches = true;
              levelMap[0][m] = "⚫";
              levelMap[0][m + 1] = "⚫";
              levelMap[0][m + 2] = "⚫";
            }
          } */
        }
        cleanConsole();
        printMatrix();
        try {
          Thread.sleep(1000);
        } catch (InterruptedException e) { }
      }
      input.nextLine();
      if(finder.flagMatrix(levelMap)) {
        finder.removeFlags(levelMap);
        cleanConsole();
        printMatrix();
        try {
          Thread.sleep(1000);
        } catch (InterruptedException e) { }
        continue;
      } else {
        return;
      }
    }
  }

  private void fillCanvas() {
    for (int i = 0; i < getRows(); i++) {
      for (int j = 0; j < getColumns(); j++) {
        levelMap[i][j] = "--";
      }
    }
  }  

  public void printMatrix() {
    for (int i = 0; i < getRows(); i++) {
      for (int j = 0; j < getColumns(); j++) {
        System.out.print(levelMap[i][j] + " ");
      }
      System.out.println();
      System.out.println();
    }
  }
  /**
   * Método getLevel devuelve la matriz del nivel.
   * @return Matriz del nivel.
   */
  public String[][] getLevel() {
    return this.levelMap;
  }

  /**
   * Método setLevel permite definir el nivel de la clase Level.
   * @param level Recibe una matriz.
   */
  public void setLevel(String[][] level) {
    this.levelMap = level;
  }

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
