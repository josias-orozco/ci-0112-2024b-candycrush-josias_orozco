public class LevelAnalyzer {
  private int[][] matchMatrix;
  private int rowsAux;
  private int columnsAux;

  public LevelAnalyzer(int rows, int columns) {
    this.rowsAux = rows;
    this.columnsAux = columns;
    this.matchMatrix = new int[rows][columns];
  }

  public void analyzeLevel(int oRow, int oColumn, String[][] level) {
    if(findBomb(oRow, oColumn, level) && !level[oRow][oColumn].equals("--")) {
      return;
    }
  }

  // Busca una bomba en la casilla brindada.
  public boolean findBomb(int oRow, int oColumn, String[][] level){
    boolean found = false;

    if(findVerticalBomb(oRow, oColumn, level) && found == false) {
      found = true;
    }
    if(findHorizontalBomb(oRow, oColumn, level) && found == false) {
      found = true;
    }
    return found;
  }

  // Busca una hilera de 5 o mas, verticalmente.
  private boolean findVerticalBomb(int oRow, int oColumn, String[][] level) {
    boolean found = false;
    int counter = 0;
    int bombX = 0;
    int bombY = 0;

    flagDown(oRow, oColumn, level);
    flagCenter(oRow, oColumn, level);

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
      level[bombX][bombY] = "B1";
      found = true;
    }
    resetMatchMatrix();
    return found;
  }

  private boolean findHorizontalBomb(int oRow, int oColumn, String[][] level) {
    boolean found = false;
    int counter = 0;
    int bombX = 0;
    int bombY = 0;

    flagRight(oRow, oColumn, level);
    flagCenter(oRow, oColumn, level);

    // Busca la primera posicion del match.
    for(int i = 0; i < this.columnsAux; i++) {
      if (matchMatrix[oRow][i] == 1) {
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
      level[bombX][bombY] = "B1";
      found = true;
      try {
        Thread.sleep(1000);
      } catch (InterruptedException e) { }
    }
    resetMatchMatrix();
    return found;
  }

  private boolean flagLeft(int oRow, int oColumn, String[][] level) {
    boolean foundMatch = false;

    if(oColumn < 1) {
      return foundMatch;
    }

    if(oColumn >= 2) {
      if (level[oRow][oColumn].equals(level[oRow][oColumn - 1]) 
      && level[oRow][oColumn].equals(level[oRow][oColumn - 2])) {
        foundMatch = true;
        // Marca las posiciones en el matchmatrix.
        matchMatrix[oRow][oColumn] = 1;
        matchMatrix[oRow][oColumn - 1] = 1;
        matchMatrix[oRow][oColumn - 2] = 1;
        
        //Se mueve a la izquierda.
        flagLeft(oRow, oColumn - 1, level);
      } 
    }
    return foundMatch;
  }

  private boolean flagRight(int oRow, int oColumn, String[][] level) {
    boolean foundMatch = false;

    if(oColumn > this.columnsAux - 2) {
      return foundMatch;
    }

    if(oColumn <= this.columnsAux - 3) {
      if (level[oRow][oColumn].equals(level[oRow][oColumn + 1]) 
      && level[oRow][oColumn].equals(level[oRow][oColumn + 2])) {
        foundMatch = true;
        // Marca las posiciones en el matchmatrix.
        matchMatrix[oRow][oColumn] = 1;
        matchMatrix[oRow][oColumn + 1] = 1;
        matchMatrix[oRow][oColumn + 2] = 1;
        
        //Se mueve a la derecha.
        flagRight(oRow, oColumn + 1, level);
      } 
    }
    return foundMatch;
  }
  
  private boolean flagUp(int oRow, int oColumn, String[][] level) {
    boolean foundMatch = false;

    if(oRow < 1) {
      return foundMatch;
    }

    if (oRow >= 2) {
      if (level[oRow][oColumn].equals(level[oRow - 1][oColumn]) 
      && level[oRow][oColumn].equals(level[oRow - 2][oColumn])) {
        foundMatch = true;
        // Marca las posiciones en el matchmatrix.
        matchMatrix[oRow][oColumn] = 1;
        matchMatrix[oRow - 1][oColumn] = 1;
        matchMatrix[oRow - 2][oColumn] = 1;

        // Se mueve hacia arriba.
        flagUp(oRow - 1, oColumn, level);
      }
    }
    return foundMatch;
  }

  private boolean flagDown(int oRow, int oColumn, String[][] level) {
    boolean foundMatch = false;

    if (oRow > rowsAux - 2) {
      return foundMatch;
    }

    if (oRow <= this.rowsAux - 3) {
      if (level[oRow][oColumn].equals(level[oRow + 1][oColumn]) 
      && level[oRow][oColumn].equals(level[oRow + 2][oColumn])) {
        foundMatch = true;
        // Marca las posiciones en el matchmatrix.
        matchMatrix[oRow][oColumn] = 1;
        matchMatrix[oRow + 1][oColumn] = 1;
        matchMatrix[oRow + 2][oColumn] = 1;

        // Se mueve hacia abajo.
        flagDown(oRow + 1, oColumn, level);
      }
    }
    return foundMatch;
  }

  private boolean flagCenter(int oRow, int oColumn, String[][] level) {
    boolean foundMatch = false;

    if (oRow >= 1 && oRow <= rowsAux - 2
    && oColumn >= 1 && oColumn <= columnsAux - 2) {
      // Verificar el centro horizontalmente.
      if (level[oRow][oColumn].equals(level[oRow][oColumn - 1])
      && level[oRow][oColumn].equals(level[oRow][oColumn + 1])) {
        // Marca las opciones en el matchmatrix.
        matchMatrix[oRow][oColumn] = 1;
        matchMatrix[oRow][oColumn - 1] = 1;
        matchMatrix[oRow][oColumn + 1] = 1;
        foundMatch = true;
      }
      // Verifica el centro verticalmente. 
      else if (level[oRow][oColumn].equals(level[oRow - 1][oColumn])
      && level[oRow][oColumn].equals(level[oRow + 1][oColumn])) {
        // Marca las opciones en el matchmatrix.
        matchMatrix[oRow][oColumn] = 1;
        matchMatrix[oRow + 1][oColumn] = 1;
        matchMatrix[oRow - 1][oColumn] = 1;
        foundMatch = true;
      }
    }
    return foundMatch;
  }

  private boolean flagMatchesL(int oRow, int oColumn, String[][] level) {
    boolean foundMatch = false;

    // L tipo 1
    if(oRow <= this.rowsAux - 3 && oColumn <= this.columnsAux - 3) {
      if(level[oRow][oColumn].equals(level[oRow + 1][]))
    }
  }


  public void removeFlags(String[][] level) {
    for (int i = 0; i < this.rowsAux; i++) {
      for (int j = 0; j < this.columnsAux; j++) {
        if (matchMatrix[i][j] == 1) {
          level[i][j] = "--";
        }
      }
    }
    resetMatchMatrix();
  }

  public void resetMatchMatrix() {
    for (int i = 0; i < this.rowsAux; i++) {
      for (int j = 0; j < this.columnsAux; j++) {
        matchMatrix[i][j] = 0;
      }
    }
  }
}
