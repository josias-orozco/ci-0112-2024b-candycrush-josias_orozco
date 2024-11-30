
public class MatchFinder {
  private int[][] matchMatrix;
  private int rowsAux;
  private int columnsAux;


  public MatchFinder(int rows, int columns) {
    this.rowsAux = rows;
    this.columnsAux = columns;
    this.matchMatrix = new int[rows][columns];
  }
  
  private boolean flagMatches(int originRow, int originColumn, String[][] level) {
    boolean foundMatch = false;

    if(flagLeft(originRow, originColumn, level)) {
      foundMatch = true;
    }
    if(flagRight(originRow, originColumn, level)) {
      foundMatch = true;
    }
    if(flagUp(originRow, originColumn, level)) {
      foundMatch = true;
    }
    if(flagDown(originRow, originColumn, level)) {
      foundMatch = true;
    }
    if(flagCenter(originRow, originColumn, level)) {
      foundMatch = true;
    }
    return foundMatch;
  }
  
  private boolean flagLeft(int originRow, int originColumn, String[][] level) {
    boolean foundMatch = false;

    if(originColumn < 1) {
      return foundMatch;
    }

    if(originColumn >= 2) {
      if (level[originRow][originColumn].equals(level[originRow][originColumn - 1]) 
      && level[originRow][originColumn].equals(level[originRow][originColumn - 2])) {
        foundMatch = true;
        // Marca las posiciones en el matchmatrix.
        matchMatrix[originRow][originColumn] = 1;
        matchMatrix[originRow][originColumn - 1] = 1;
        matchMatrix[originRow][originColumn - 2] = 1;
        
        //Se mueve a la izquierda.
        flagLeft(originRow, originColumn - 1, level);
      } 
    }
    return foundMatch;
  }

  private boolean flagRight(int originRow, int originColumn, String[][] level) {
    boolean foundMatch = false;

    if(originColumn > this.columnsAux - 2) {
      return foundMatch;
    }

    if(originColumn <= this.columnsAux - 3) {
      if (level[originRow][originColumn].equals(level[originRow][originColumn + 1]) 
      && level[originRow][originColumn].equals(level[originRow][originColumn + 2])) {
        foundMatch = true;
        // Marca las posiciones en el matchmatrix.
        matchMatrix[originRow][originColumn] = 1;
        matchMatrix[originRow][originColumn + 1] = 1;
        matchMatrix[originRow][originColumn + 2] = 1;
        
        //Se mueve a la derecha.
        flagRight(originRow, originColumn + 1, level);
      } 
    }
    return foundMatch;
  }
  
  private boolean flagUp(int originRow, int originColumn, String[][] level) {
    boolean foundMatch = false;

    if(originRow < 1) {
      return foundMatch;
    }

    if (originRow >= 2) {
      if (level[originRow][originColumn].equals(level[originRow - 1][originColumn]) 
      && level[originRow][originColumn].equals(level[originRow - 2][originColumn])) {
        foundMatch = true;
        // Marca las posiciones en el matchmatrix.
        matchMatrix[originRow][originColumn] = 1;
        matchMatrix[originRow - 1][originColumn] = 1;
        matchMatrix[originRow - 2][originColumn] = 1;

        // Se mueve hacia arriba.
        flagUp(originRow - 1, originColumn, level);
      }
    }
    return foundMatch;
  }

  private boolean flagDown(int originRow, int originColumn, String[][] level) {
    boolean foundMatch = false;

    if (originRow > rowsAux - 2) {
      return foundMatch;
    }

    if (originRow <= this.rowsAux - 3) {
      if (level[originRow][originColumn].equals(level[originRow + 1][originColumn]) 
      && level[originRow][originColumn].equals(level[originRow + 2][originColumn])) {
        foundMatch = true;
        // Marca las posiciones en el matchmatrix.
        matchMatrix[originRow][originColumn] = 1;
        matchMatrix[originRow + 1][originColumn] = 1;
        matchMatrix[originRow + 2][originColumn] = 1;

        // Se mueve hacia abajo.
        flagDown(originRow + 1, originColumn, level);
      }
    }
    return foundMatch;
  }

  private boolean flagCenter(int originRow, int originColumn, String[][] level) {
    boolean foundMatch = false;

    if (originRow >= 1 && originRow <= rowsAux - 2
    && originColumn >= 1 && originColumn <= columnsAux - 2) {
      // Verificar el centro horizontalmente.
      if (level[originRow][originColumn].equals(level[originRow][originColumn - 1])
      && level[originRow][originColumn].equals(level[originRow][originColumn + 1])) {
        // Marca las opciones en el matchmatrix.
        matchMatrix[originRow][originColumn] = 1;
        matchMatrix[originRow][originColumn - 1] = 1;
        matchMatrix[originRow][originColumn + 1] = 1;
        foundMatch = true;
      }
      // Verifica el centro verticalmente. 
      else if (level[originRow][originColumn].equals(level[originRow - 1][originColumn])
      && level[originRow][originColumn].equals(level[originRow + 1][originColumn])) {
        // Marca las opciones en el matchmatrix.
        matchMatrix[originRow][originColumn] = 1;
        matchMatrix[originRow + 1][originColumn] = 1;
        matchMatrix[originRow - 1][originColumn] = 1;
        foundMatch = true;
      }
    }
    return foundMatch;
  }

  public boolean flagMatrix(String[][] level) {
    boolean foundMatch = false;

    for (int i = 0; i < this.rowsAux; i++) {
      for (int j = 0; j < this.columnsAux; j++) {
        if (!level[i][j].equals("⚫")){
          if(flagMatches(i, j, level)) {
              foundMatch = true;
          }
        }
      }
    }

    return foundMatch;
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

