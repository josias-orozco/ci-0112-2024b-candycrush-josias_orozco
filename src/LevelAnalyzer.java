/**
 * Clase LevelAnalyzer permite analizar una matriz en busca de matches.
 *
 * @author Josías Orozco
 * @version 1.0
 */
public class LevelAnalyzer {
  /**
   * Matriz auxiliar que permite almacenar matches.
   */
  private int[][] matchMatrix;

  /**
   * Atributo que almacena la cantidad de filas del nivel.
   */
  private int rowsAux;

  /**
   * Atributo que almacena la cantidad de columnas del nivel.
   */
  private int columnsAux;

  /**
   * Constructor de la clase LevelAnalyzer.
   * @param rows Recibe la cantidad de filas.
   * @param columns Recibe la cantidad de columnas.
   */
  public LevelAnalyzer(final int rows, final int columns) {
    this.rowsAux = rows;
    this.columnsAux = columns;
    this.matchMatrix = new int[rows][columns];
  }

  /**
   * Método analyzeLevel recibe un mapa y maneja las combinaciones y matches
   * del mismo.
   * @param rows Recibe la cantidad de filas.
   * @param columns Recibe la cantidad de columnas.
   * @param map Recibe el mapa a analizar.
   * @return Devuelve true o false, si el level contenía combinaciones
   * o matches.
   */
  public boolean analyzeLevel(final int rows, final int columns,
    final Level map) {

    // Imprime la matriz sin los cambios del analizador.
    map.cleanConsole();
    map.printMatrix();
    try {
      Thread.sleep(500);
    } catch (InterruptedException e) { }
    map.cleanConsole();

    boolean stateControlled = true;
    boolean hasFoundMatch = true;
    while (hasFoundMatch) {
      hasFoundMatch = false;
      // Analizar cada casilla de la matriz.
      for (int i = 0; i < rows; i++) {
        for (int j = 0; j < columns; j++) {

          int colorAux = map.getLevel()[i][j].getColor();
          char typeAux = map.getLevel()[i][j].getType();

          // Si encuentra una combinación, la manifiesta.
          if (analyzeAux(i, j, colorAux, typeAux, map.getLevel())) {
            hasFoundMatch = true;
            stateControlled = false;
            map.cleanConsole();
            map.printMatrix();
            try {
              Thread.sleep(500);
            } catch (InterruptedException e) { }

            for (int x = 0; x < rows; x++) {
              boolean hasMoved = false;
              for (int y = rows - 2; y >= 0; y--) {
                for (int z = 0; z < columns; z++) {
                  if (!map.getLevel()[y + 1][z].getStatus()
                    && map.getLevel()[y][z].getStatus()) {

                    Candy aux = map.getLevel()[y][z];
                    map.getLevel()[y][z] = map.getLevel()[y + 1][z];
                    map.getLevel()[y + 1][z] = aux;
                    hasMoved = true;
                  }
                }
              }

              map.cleanConsole();
              map.printMatrix();
              if (hasMoved) {
                try {
                  Thread.sleep(500);
                } catch (InterruptedException e) { }
              }
            }
          }
        }
      }
    }
    return stateControlled;
  }

  // Analiza una casilla en específico de la matriz del nivel.
  private boolean analyzeAux(final int oRow, final int oColumn,
   final int color, final char type, final Candy[][] level) {
    boolean foundMatch = false;

    if (!level[oRow][oColumn].getStatus()) {
      return false;
    }

    if (findBomb(oRow, oColumn, color, type, level)) {
      foundMatch = true;
      return foundMatch;
    }

    if (findLShape(oRow, oColumn, color, type, level)) {
      foundMatch = true;
      return foundMatch;
    }

    if (findTShape(oRow, oColumn, color, type, level)) {
      foundMatch = true;
      return foundMatch;
    }

    if (findStrip(oRow, oColumn, color, type, level)) {
      foundMatch = true;
      return foundMatch;
    }

    if (findRegular(oRow, oColumn, color, type, level)) {
      foundMatch = true;
      return foundMatch;
    }

    return foundMatch;

  }

  // Busca una bomba en la casilla brindada.
  private boolean findBomb(final int oRow, final int oColumn,
    final int color, final char type, final Candy[][] level) {
    boolean found = false;

    if (!found) {
      if (findVerticalBomb(oRow, oColumn, color, type, level)) {
        found = true;
      }
    }

    if (!found) {
      if (findHorizontalBomb(oRow, oColumn, color, type, level)) {
        found = true;
      }
    }
    return found;
  }

  // Busca una hilera de 5 o más, verticalmente.
  private boolean findVerticalBomb(final int oRow, final int oColumn,
    final int color, final char type, final Candy[][] level) {
    boolean found = false;
    int counter = 0;
    int bombX = 0;
    int bombY = 0;

    flagDown(oRow, oColumn, color, type, level);

    bombX = oRow;
    bombY = oColumn;

    // Cuenta la cantidad de caramelos del match.
    for (int j = oRow; j < this.rowsAux; j++) {
      if (level[j][oColumn].getColor() == color) {
        counter++;
      }
      if (j < this.rowsAux - 1) {
        if (level[j + 1][oColumn].getColor() != color) {
          break;
        }
      }
    }

    if (counter >= 5) {
      removeFlags(level);
      level[bombX][bombY] = new Candy(color, 'B');
      found = true;
    }
    resetMatchMatrix();
    return found;
  }

  // Busca una hilera de 5 o más, horizontalmente.
  private boolean findHorizontalBomb(final int oRow, final int oColumn,
    final int color, final char type, final Candy[][] level) {
    boolean found = false;
    int counter = 0;
    int bombX = 0;
    int bombY = 0;

    flagRight(oRow, oColumn, color, type, level);

    bombX = oRow;
    bombY = oColumn;

    // Cuenta la cantidad de caramelos del match.
    for (int j = oColumn; j < this.columnsAux; j++) {
      if (level[oRow][j].getColor() == color) {
        counter++;
      }

      if (j < this.columnsAux - 1) {
        if (level[oRow][j + 1].getColor() != color) {
          break;
        }
      }
    }

    if (counter >= 5) {
      removeFlags(level);
      level[bombX][bombY] = new Candy(color, 'B');
      found = true;
    }

    resetMatchMatrix();
    return found;
  }

  // Busca matches a la derecha.
  private boolean flagRight(final int oRow, final int oColumn,
    final int color, final char type, final Candy[][] level) {
    boolean foundMatch = false;

    if (oColumn >= this.columnsAux - 1) {
      return foundMatch;
    }

    if (oColumn <= this.columnsAux - 2) {
      if (level[oRow][oColumn].getColor()
        == level[oRow][oColumn + 1].getColor()) {
        foundMatch = true;

        int nextColor = level[oRow][oColumn + 1].getColor();
        char nextType = level[oRow][oColumn + 1].getType();
        // Marca las posiciones en el matchmatrix.
        flagMatches(oRow, oColumn, color, type, level);
        flagMatches(oRow, oColumn + 1, nextColor, nextType, level);

        //Se mueve a la derecha.
        flagRight(oRow, oColumn + 1, nextColor, nextType, level);
      }
    }
    return foundMatch;
  }

  // Busca matches hacia abajo.
  private boolean flagDown(final int oRow, final int oColumn,
    final int color, final char type, final Candy[][] level) {
    boolean foundMatch = false;

    if (oRow >= rowsAux - 1) {
      return foundMatch;
    }

    if (oRow <= this.rowsAux - 2) {
      if (level[oRow][oColumn].getColor()
        == level[oRow + 1][oColumn].getColor()) {
        foundMatch = true;

        int nextColor = level[oRow + 1][oColumn].getColor();
        char nextType = level[oRow + 1][oColumn].getType();

        // Marca las posiciones en el matchmatrix.
        flagMatches(oRow, oColumn, color, type, level);
        flagMatches(oRow + 1, oColumn, nextColor, nextType, level);

        // Se mueve hacia abajo.
        flagDown(oRow + 1, oColumn, nextColor, nextType, level);
      }
    }
    return foundMatch;
  }

  // Crea flags en la matriz auxiliar.
  private void flagMatches(final int oRow, final int oColumn,
    final int color, final char type, final Candy[][] level) {
    if (color == 0 || type == '-') {
      return;
    }

    switch (type) {
      // Caramelo regular.
      case 'R':
        this.matchMatrix[oRow][oColumn] = 1;
        break;

      // Rayas verticales.
      case 'V':
        this.matchMatrix[oRow][oColumn] = 1;
        for (int i = 0; i < this.rowsAux; i++) {
          if (i == oRow) {
            continue;
          }

          if (matchMatrix[i][oColumn] == 1) {
            continue;
          }

          int colorAux = level[i][oColumn].getColor();
          char typeAux = level[i][oColumn].getType();
          flagMatches(i, oColumn, colorAux, typeAux, level);
        }
        break;

      // Rayas horizontales.
      case 'H':
        this.matchMatrix[oRow][oColumn] = 1;
        for (int i = 0; i < this.columnsAux; i++) {
          if (i == oColumn) {
            continue;
          }

          if (matchMatrix[oRow][i] == 1) {
            continue;
          }

          int colorAux = level[oRow][i].getColor();
          char typeAux = level[oRow][i].getType();
          flagMatches(oRow, i, colorAux, typeAux, level);
        }
        break;

      // Elemento wrapped.
      case 'W':
        this.matchMatrix[oRow][oColumn] = 1;
        flagWrappedAux(oRow, oColumn, color, type, level);
        break;

      // Bomba de color.
      case 'B':
        this.matchMatrix[oRow][oColumn] = 1;
        for (int i = 0; i < this.rowsAux; i++) {
          for (int j = 0; j < this.columnsAux; j++) {
            if (i == oRow && j == oColumn) {
              continue;
            }

            if (matchMatrix[i][j] == 1) {
              continue;
            }

            if (level[i][j].getColor() == color) {
              int colorAux = level[i][j].getColor();
              char typeAux = level[i][j].getType();

              flagMatches(i, j, colorAux, typeAux, level);
            }
          }
        }
        break;

      default:
        break;
    }
  }

  // Auxiliar para el flag de elementos tipo wrapped.
  private void flagWrappedAux(final int oRow, final int oColumn,
    final int color, final char type, final Candy[][] level) {
      int[][] wrappedShape = {
        {-1, 0}, {-1, 1}, {0, 1}, {1, 1},
        {1, 0}, {1, -1}, {0, -1}, {-1, -1}
      };

      for (int[] pos : wrappedShape) {
        int x = pos[0];
        int y = pos[1];

        if (oRow + x >= 0 && oRow + x <= rowsAux - 1 && oColumn + y >= 0
          && oColumn + y <= columnsAux - 1) {

            if (matchMatrix[oRow + x][oColumn + y] == 1) {
              continue;
            }

            int colorAux = level[oRow + x][oColumn + y].getColor();
            char typeAux = level[oRow + x][oColumn + y].getType();
            flagMatches(oRow + x, oColumn + y, colorAux, typeAux, level);
        }
      }

  }

  // Encuentra Ts desde una posición.
  private boolean findTShape(final int oRow, final int oColumn,
    final int color, final char type, final Candy[][] level) {

    boolean found = false;
    int candyAux = level[oRow][oColumn].getColor();

    int[][][] shapesT = {
      {{0, 0}, {0, 1}, {0, 2}, {1, 1}, {2, 1}},  // T1
      {{0, 0}, {1, 0}, {2, -1}, {2, 0}, {2, 1}}, // T2
      {{0, 0}, {1, 0}, {1, 1}, {1, 2}, {2, 0}}, // T3
      {{0, 0}, {1, -2}, {1, -1}, {1, 0}, {2, 0}} // T4
    };

    for (int[][] shape : shapesT) {
      int elementX = oRow;
      int elementY = oColumn;

      for (int[] pos : shape) {
        int x = pos[0];
        int y = pos[1];
        if (oRow + x >= 0 && oRow + x <= rowsAux - 1 && oColumn + y >= 0
          && oColumn + y <= columnsAux - 1) {

          if (level[oRow + x][oColumn + y].getColor() == candyAux) {
            int colorAux = level[oRow + x][oColumn + y].getColor();
            char typeAux = level[oRow + x][oColumn + y].getType();

            flagMatches(oRow + x, oColumn + y, colorAux, typeAux, level);
            found = true;
          } else {
            found = false;
            resetMatchMatrix();
            break;
          }
        } else {
          found = false;
          resetMatchMatrix();
          break;
        }
      }

      if (found) {
        removeFlags(level);
        level[elementX][elementY] = new Candy(color, 'W');
        break;
      }
    }
    return found;
  }

  // Encuentra Ls desde una posición.
  private boolean findLShape(final int oRow, final int oColumn,
    final int color, final char type, final Candy[][] level) {
    boolean found = false;
    int candyAux = level[oRow][oColumn].getColor();

    int[][][] shapesL = {
      {{0, 0}, {1, 0}, {2, 0}, {2, 1}, {2, 2}},  // L1
      {{0, 0}, {1, 0}, {2, -2}, {2, -1}, {2, 0}}, // L2
      {{0, 0}, {0, 1}, {0, 2}, {1, 0}, {2, 0}}, // L3
      {{0, 0}, {0, 1}, {0, 2}, {1, 2}, {2, 2}} // L4
    };

    for (int[][] shape : shapesL) {
      int elementX = oRow;
      int elementY = oColumn;

      for (int[] pos : shape) {
        int x = pos[0];
        int y = pos[1];

        if (oRow + x >= 0 && oRow + x <= rowsAux - 1 && oColumn + y >= 0
          && oColumn + y <= columnsAux - 1) {

          if (level[oRow + x][oColumn + y].getColor() == candyAux) {
            int colorAux = level[oRow + x][oColumn + y].getColor();
            char typeAux = level[oRow + x][oColumn + y].getType();

            flagMatches(oRow + x, oColumn + y, colorAux, typeAux, level);
            found = true;
          } else {
            found = false;
            resetMatchMatrix();
            break;
          }
        } else {
          found = false;
          resetMatchMatrix();
          break;
        }
      }

      if (found) {
        removeFlags(level);
        level[elementX][elementY] = new Candy(color, 'W');
        break;
      }
    }
    return found;
  }

  // Encuentra un elemento de rayas en la casilla brindada.
  private boolean findStrip(final int oRow, final int oColumn,
    final int color, final char type, final Candy[][] level) {
    boolean found = false;
    if (!found) {
      if (findVerticalStrip(oRow, oColumn, color, type, level)) {
        found = true;
      }
    }

    if (!found) {
      if (findHorizontalStrip(oRow, oColumn, color, type, level)) {
        found = true;
      }
    }
    return found;
  }

  // Busca una hilera de 4 caramelos verticalmente.
  private boolean findVerticalStrip(final int oRow, final int oColumn,
    final int color, final char type, final Candy[][] level) {
    boolean found = false;
    int counter = 0;
    int bombX = 0;
    int bombY = 0;

    flagDown(oRow, oColumn, color, type, level);

    bombX = oRow;
    bombY = oColumn;

    // Cuenta la cantidad de caramelos del match.
    for (int j = oRow; j < this.rowsAux; j++) {
      if (level[j][oColumn].getColor() == color) {
        counter++;
      }

      if (j < rowsAux - 1) {
        if (level[j + 1][oColumn].getColor() != color) {
          break;
        }
      }
    }

    if (counter == 4) {
      removeFlags(level);
      level[bombX][bombY] = new Candy(color, 'V');
      found = true;
    }
    resetMatchMatrix();
    return found;
  }

  // Busca una hilera de 4 caramelos horizontalmente.
  private boolean findHorizontalStrip(final int oRow, final int oColumn,
    final int color, final char type, final Candy[][] level) {
    boolean found = false;
    int counter = 0;
    int bombX = 0;
    int bombY = 0;

    flagRight(oRow, oColumn, color, type, level);

    bombX = oRow;
    bombY = oColumn;

    // Cuenta la cantidad de caramelos del match.
    for (int j = oColumn; j < this.columnsAux; j++) {
      if (level[oRow][j].getColor() == color) {
        counter++;
      }

      if (j < this.columnsAux - 1) {
        if (level[oRow][j + 1].getColor() != color) {
          break;
        }
      }
    }

    if (counter == 4) {
      removeFlags(level);
      level[bombX][bombY] = new Candy(color, 'H');
      found = true;
    }

    resetMatchMatrix();
    return found;
  }

  // Encuentra hileras 3 de en la casilla brindada.
  private boolean findRegular(final int oRow, final int oColumn,
    final int color, final char type, final Candy[][] level) {

    boolean found = false;
    if (!found) {
      if (findVerticalRegular(oRow, oColumn, color, type, level)) {
        found = true;
      }
    }

    if (!found) {
      if (findHorizontalRegular(oRow, oColumn, color, type, level)) {
        found = true;
      }
    }
    return found;
  }

  // Encuentra una hilera de 3 verticalmente.
  private boolean findVerticalRegular(final int oRow, final int oColumn,
    final int color, final char type, final Candy[][] level) {
    boolean found = false;
    int counter = 0;
    flagDown(oRow, oColumn, color, type, level);

    // Cuenta la cantidad de caramelos del match.
    // Cuenta la cantidad de caramelos del match.
    for (int j = oRow; j < this.rowsAux; j++) {
      if (level[j][oColumn].getColor() == color) {
        counter++;
      }

      if (j < rowsAux - 1) {
        if (level[j + 1][oColumn].getColor() != color) {
          break;
        }
      }
    }

    if (counter == 3) {
      removeFlags(level);
      found = true;
    }
    resetMatchMatrix();
    return found;
  }

  // Encuentra una hilera de 3 horizontalmente.
  private boolean findHorizontalRegular(final int oRow, final int oColumn,
    final int color, final char type, final Candy[][] level) {
    boolean found = false;
    int counter = 0;

    flagRight(oRow, oColumn, color, type, level);

    // Cuenta la cantidad de caramelos del match.
    for (int j = oColumn; j < this.columnsAux; j++) {
      if (level[oRow][j].getColor() == color) {
        counter++;
      }

      if (j < this.columnsAux - 1) {
        if (level[oRow][j + 1].getColor() != color) {
          break;
        }
      }
    }

    if (counter == 3) {
      removeFlags(level);
      found = true;
    }

    resetMatchMatrix();
    return found;
  }

  /**
   * Método removeFlags elimina, de la matriz original, todas
   * los candy que esten representados con un 1 en la posición de
   * matchMatrix.
   * @param level Recibe la matriz del juego.
   */
  public void removeFlags(final Candy[][] level) {
    for (int i = 0; i < this.rowsAux; i++) {
      for (int j = 0; j < this.columnsAux; j++) {
        if (matchMatrix[i][j] == 1) {
          level[i][j].deleteCandy();
        }
      }
    }
    resetMatchMatrix();
  }

  /**
   * Método resetMatchMatrix reinicia la matriz auxiliar.
   */
  public void resetMatchMatrix() {
    for (int i = 0; i < this.rowsAux; i++) {
      for (int j = 0; j < this.columnsAux; j++) {
        matchMatrix[i][j] = 0;
      }
    }
  }

}
