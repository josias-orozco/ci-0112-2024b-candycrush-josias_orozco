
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
   * Matriz de objetos tipo Candy.
   */
  private Candy[][] levelMap;

  /**
   * Constructor de la clase Level.
   * @param rows Recibe la cantidad de filas de la matriz.
   * @param colums Recibe la cantidad de columnas de la matriz.
   */
  public Level(final int rows, final int colums) {
    setRows(rows);
    setColumns(colums);
    this.levelMap = new Candy[rows][colums];
    loadLevel();
  }

    /**
   * Método setLevel permite definir el nivel de la clase Level.
   * @param level Recibe una matriz.
   */
  public void setLevel(final Candy[][] level) {
    this.levelMap = level;
  }

  /**
   * Método setRows define la cantidad de filas del nivel.
   * @param rows Recibe la cantidad de filas.
   */
  public void setRows(final int rows) {
    this.rows = rows;
  }

  /**
   * Método setColumns define la cantidad de columnas del nivel.
   * @param columns Recibe la cantidad de columnas.
   */
  public void setColumns(final int columns) {
    this.columns = columns;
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

  /**
   * Método getLevel devuelve la matriz del nivel.
   * @return Matriz del nivel.
   */
  public Candy[][] getLevel() {
    return this.levelMap;
  }

  /**
   * Método printMatrix permite imprimir el nivel en la
   * salida estándar.
   */
  public void printMatrix() {
    System.out.print("  ");
    for (int c = 0; c < getColumns(); c++) {
      System.out.printf("%2d", c + 1);
      System.out.print(" ");
    }
    System.out.println();
    for (int i = 0; i < getRows(); i++) {
      System.out.print(i + 1 + " ");
      for (int j = 0; j < getColumns(); j++) {
        System.out.print(levelMap[i][j] + " ");
      }
      System.out.println();
    }
    System.out.println();
  }

  // Llena la matriz de espacios vacíos.
  private void loadLevel() {
    for (int i = 0; i < this.rows; i++) {
      for (int j = 0; j < this.columns; j++) {
        Candy candyAux = new Candy(0, '-');
        candyAux.deleteCandy();
        this.levelMap[i][j] = candyAux;
      }
    }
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
