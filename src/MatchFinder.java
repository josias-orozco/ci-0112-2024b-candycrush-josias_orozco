
public class MatchFinder {
  private int[][] matchMatrix;
  private int rowsAux;
  private int columnsAux;


  public MatchFinder(int rows, int columns) {
    this.rowsAux = rows;
    this.columnsAux = columns;
    this.matchMatrix = new int[rows][columns];
  }

  public void flagMatches(int originRow, int originColumn, String[][] level) {
    flagLeft(originRow, originColumn, level);
    flagRight(originRow, originColumn, level);
    flagUp(originRow, originColumn, level);
    flagDown(originRow, originColumn, level);
  }
  
  private void flagLeft(int originRow, int originColumn, String[][] level) {
    if(originColumn >= 2) {
      if (level[originRow][originColumn].equals(level[originRow][originColumn - 1]) 
      && level[originRow][originColumn].equals(level[originRow][originColumn - 2])) {
        // Marca las posiciones en el matchmatrix.
        matchMatrix[originRow][originColumn] = 1;
        matchMatrix[originRow][originColumn - 1] = 1;
        matchMatrix[originRow][originColumn - 2] = 1;
        
        //Se mueve a la izquierda.
        flagMatches(originRow, originColumn - 1, level);
      } 
      // Si no encuentra un match de tres, pero la siguiente posicion es match
      // entonces solo se verfican las verticales de la siguiente.
      else if (level[originRow][originColumn].equals(level[originRow][originColumn - 1])) {
        flagUp(originRow, originColumn - 1, level);
        flagDown(originRow, originColumn - 1, level);
      }
    }
  }

  private void flagRight(int originRow, int originColumn, String[][] level) {
    if(originColumn <= this.columnsAux - 3) {
      if (level[originRow][originColumn].equals(level[originRow][originColumn + 1]) 
      && level[originRow][originColumn].equals(level[originRow][originColumn + 2])) {
        // Marca las posiciones en el matchmatrix.
        matchMatrix[originRow][originColumn] = 1;
        matchMatrix[originRow][originColumn + 1] = 1;
        matchMatrix[originRow][originColumn + 2] = 1;
        
        //Se mueve a la derecha.
        flagMatches(originRow, originColumn + 1, level);
      } 
      // Si no encuentra un match de tres, pero la siguiente posicion es match
      // entonces solo se verfican las verticales de la siguiente.
      else if (level[originRow][originColumn].equals(level[originRow][originColumn + 1])) {
        flagUp(originRow, originColumn + 1, level);
        flagDown(originRow, originColumn + 1, level);
      }
    }
  }
  
  private void flagUp(int originRow, int originColumn, String[][] level) {
    if (originRow >= 2) {
      if (level[originRow][originColumn].equals(level[originRow - 1][originColumn]) 
      && level[originRow][originColumn].equals(level[originRow - 2][originColumn])) {
        // Marca las posiciones en el matchmatrix.
        matchMatrix[originRow][originColumn] = 1;
        matchMatrix[originRow - 1][originColumn] = 1;
        matchMatrix[originRow - 2][originColumn] = 1;

        // Se mueve hacia arriba.
        flagMatches(originRow - 1, originColumn, level);
      }
      // Si no encuentra un match de tres, pero la siguiente posicion es match
      // entonces solo se verfican las horizontales de la siguiente.
      else if (level[originRow][originColumn].equals(level[originRow - 1][originColumn])) {
        flagLeft(originRow - 1, originColumn, level);
        flagRight(originRow - 1, originColumn, level);
      }
    }
  }

  private void flagDown(int originRow, int originColumn, String[][] level) {
    if (originRow <= this.rowsAux - 3) {
      if (level[originRow][originColumn].equals(level[originRow + 1][originColumn]) 
      && level[originRow][originColumn].equals(level[originRow + 2][originColumn])) {
        // Marca las posiciones en el matchmatrix.
        matchMatrix[originRow][originColumn] = 1;
        matchMatrix[originRow + 1][originColumn] = 1;
        matchMatrix[originRow + 2][originColumn] = 1;

        // Se mueve hacia abajo.
        flagMatches(originRow + 1, originColumn, level);
      }
      // Si no encuentra un match de tres, pero la siguiente posicion es match
      // entonces solo se verfican las horizontales de la siguiente.
      else if (level[originRow][originColumn].equals(level[originRow + 1][originColumn])) {
        flagLeft(originRow + 1, originColumn, level);
        flagRight(originRow + 1, originColumn, level);
      }
    }
  }

  public void flagMatrix(String[][] level) {
    for (int i = 0; i < this.rowsAux; i++) {
      for (int j = 0; j < this.columnsAux; j++) {
        flagMatches(i, j, level);
      }
    }
  }

  public void removeFlags(String[][] level) {
    for (int i = 0; i < this.rowsAux; i++) {
      for (int j = 0; j < this.columnsAux; j++) {
        if (matchMatrix[i][j] == 1) {
          level[i][j] = "0";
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

