public class LevelAnalyzer {
  private int[][] matchMatrix;
  private int rowsAux;
  private int columnsAux;

  public LevelAnalyzer(int rows, int columns) {
    this.rowsAux = rows;
    this.columnsAux = columns;
    this.matchMatrix = new int[rows][columns];
  }
  
  // Analiza una posición de una matriz por algún tipo de combinación.
  public void analyzeLevel(int oRow, int oColumn, int color, char type, Candy[][] level) {
    if(findBomb(oRow, oColumn, color, type, level)) {
      return;
    }
  }

  // Busca una bomba en la casilla brindada.
  public boolean findBomb(int oRow, int oColumn, int color, char type, Candy[][] level){
    boolean found = false;

    if(found == false) {
      if(findVerticalBomb(oRow, oColumn, color, type, level)) {
        found = true;
      
      }
    }

    if (found == false) {
      if(findHorizontalBomb(oRow, oColumn, color, type, level)) {
        found = true;
       
      }
    }
    return found;
  }

  // Busca una hilera de 5 o más, verticalmente.
  private boolean findVerticalBomb(int oRow, int oColumn, int color, char type, Candy[][] level) {
    boolean found = false;
    int counter = 0;
    int bombX = 0;
    int bombY = 0;

    flagDown(oRow, oColumn, color, type, level);

    // Busca la primera posicion del match.
    for(int i = 0; i < this.rowsAux; i++) {
      if (matchMatrix[i][oColumn] == 1) {
        bombX = i;
        bombY = oColumn;
        break;
      }
    }

    // Cuenta la cantidad de caramelos del match.
    for (int j = 0; j < this.rowsAux; j++) {
      if (matchMatrix[j][oColumn] == 1) {
        counter++;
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
  private boolean findHorizontalBomb(int oRow, int oColumn, int color, char type, Candy[][] level) {
    boolean found = false;
    int counter = 0;
    int bombX = 0;
    int bombY = 0;

    flagRight(oRow, oColumn, color, type, level);

    // Busca la primera posicion del match.
    for(int i = 0; i < this.columnsAux; i++) {
      if (this.matchMatrix[oRow][i] == 1) {
        bombX = oRow;
        bombY = i;
        break;
      }
    }

    // Cuenta la cantidad de caramelos del match.
    for (int j = 0; j < this.columnsAux; j++) {
      if (matchMatrix[oRow][j] == 1) {
        counter++;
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
  private boolean flagRight(int oRow, int oColumn, int color, char type, Candy[][] level) {
    boolean foundMatch = false;

    if(oColumn >= this.columnsAux - 1) {
      return foundMatch;
    }

    if(oColumn <= this.columnsAux - 2) {
      if (level[oRow][oColumn].getColor() == level[oRow][oColumn + 1].getColor()) {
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
  private boolean flagDown(int oRow, int oColumn, int color, char type, Candy[][] level) {
    boolean foundMatch = false;

    if (oRow >= rowsAux - 1) {
      return foundMatch;
    }

    if (oRow <= this.rowsAux - 2) {
      if (level[oRow][oColumn].getColor() == level[oRow + 1][oColumn].getColor()) {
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
  public void flagMatches(int oRow, int oColumn, int color, char type, Candy[][] level) {
    if (color == 0 || type == '-') {
      return;
    }

    switch(type) {
      case 'R':
        this.matchMatrix[oRow][oColumn] = 1;
        break;
      case 'V':
        this.matchMatrix[oRow][oColumn] = 1;
        for (int i = 0; i < this.rowsAux; i++) {
          if (i == oRow) {
            continue;
          }

          int colorAux = level[i][oColumn].getColor();
          char typeAux = level[i][oColumn].getType();
          flagMatches(oRow, oColumn, colorAux, typeAux, level);
        }
        break;
      case 'H':
        this.matchMatrix[oRow][oColumn] = 1;
        for (int i = 0; i < this.columnsAux; i++) {
          if (i == oColumn) {
            continue;
          }

          int colorAux = level[oRow][i].getColor();
          char typeAux = level[oRow][i].getType();
          flagMatches(oRow, oColumn, colorAux, typeAux, level);
        }
    }
  }

  // Encuentra Ts desde una posición.
  private boolean findTShape(int oRow, int oColumn, int color, char type, Candy[][] level) {
    int size = 1;
    boolean found = false;
    int candyAux = level[oRow][oColumn].getColor();

    int[][][] Tshapes = {
      {{0, 0}, {0,1}, {0, 2}, {1, 1}, {2, 1}},  // T1
      {{0, 0}, {1, 0}, {2, -1}, {2, 0}, {2, 1}}, // T2
      {{0, 0}, {1, 0}, {1, 1}, {1, 2}, {2, 0}}, // T3
      {{0, 0}, {1, -2}, {1, -1}, {1, 1}, {2, 1}} // T4
    };

    for (int[][] shape : Tshapes) {
      for (int[] pos : shape) {
        int x = pos[0];
        int y = pos[1];

        if(level[oRow + x][oColumn + y].getColor() == candyAux) {
          this.matchMatrix[oRow + x][oColumn + y] = size;
          found = true;
          size++;
        } else {
          found = false;
          size = 1;
          resetMatchMatrix();
          break;
        }
      }

      if (found) {
        break;
      }
    }
    return found;
  }

  // Encuentra Ls desde una posición.
  private boolean findLShape(int oRow, int oColumn, int color, char type, Candy[][] level) {
    int size = 1;
    boolean found = false;
    int candyAux = level[oRow][oColumn].getColor();

    int[][][] Lshapes = {
      {{0, 0}, {0, 1}, {2, 0}, {2, 1}, {2, 2}},  // L1
      {{0, 0}, {1, 0}, {2, -2}, {2, -1}, {2, 0}}, // L2
      {{0, 0}, {0, 1}, {0, 2}, {1, 0}, {2, 0}}, // L3
      {{0, 0}, {0, 1}, {0, 2}, {1, 2}, {2, 2}} // L4
    };

    for (int[][] shape : Lshapes) {
      for (int[] pos : shape) {
        int x = pos[0];
        int y = pos[1];

        if(level[oRow + x][oColumn + y].getColor() == candyAux) {
          this.matchMatrix[oRow + x][oColumn + y] = size;
          found = true;
          size++;
        } else {
          found = false;
          size = 1;
          resetMatchMatrix();
          break;
        }
      }

      if (found) {
        break;
      }
    }
    return found;
  }

  public void removeFlags(Candy[][] level) {
    for (int i = 0; i < this.rowsAux; i++) {
      for (int j = 0; j < this.columnsAux; j++) {
        if (matchMatrix[i][j] == 1) {
          level[i][j].deleteCandy();
        }
      }
    }
    resetMatchMatrix();
  }

  // Reinia la matriz auxiliar.
  public void resetMatchMatrix() {
    for (int i = 0; i < this.rowsAux; i++) {
      for (int j = 0; j < this.columnsAux; j++) {
        matchMatrix[i][j] = 0;
      }
    }
  }
  
  // Imprime la matriz auxiliar (Solo para testear).
  public void printMatchMatrix() {
    for (int i = 0; i < this.rowsAux; i++) {
      for (int j = 0; j < this.columnsAux; j++) {
        System.out.print(matchMatrix[i][j] + " ");
      }
      System.out.println();
    }
  }
}
