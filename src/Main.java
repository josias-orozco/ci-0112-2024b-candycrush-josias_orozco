import java.util.Scanner;
public class Main {
  public static void main(final String[] args) {
    Scanner input = new Scanner(System.in);
    int rows = input.nextInt();
    int columns = input.nextInt();
    Candy[][] matrix = new Candy[rows][columns];

    Level map = new Level(rows, columns);
    LevelAnalyzer analyzer = new LevelAnalyzer(rows, columns);

    for (int i = 0; i < rows; i++) {
      for (int j = 0; j < columns; j++) {

        String aux = input.next();
        char type = aux.charAt(0);
        int color = Character.getNumericValue(aux.charAt(1));
        Candy newCandy = new Candy(color, type);
        matrix[i][j] = newCandy;
      }
    }

    map.setLevel(matrix);
    map.cleanConsole();
    map.printMatrix();
    try {
      Thread.sleep(1000);
    } catch (InterruptedException e) { }
    map.cleanConsole();

    for(int i = 0; i < rows; i ++) {
      for (int j = 0; j < columns; j++) {

        int colorAux = map.getLevel()[i][j].getColor();
        char typeAux = map.getLevel()[i][j].getType();

        if(analyzer.analyzeLevel(i, j, colorAux, typeAux, map.getLevel())){
          map.printMatrix();
          try {
            Thread.sleep(1000);
          } catch (InterruptedException e) { }

          for (int x = 0; x < rows; x++) {
            for (int y = rows - 2; y >= 0; y--) {
              for (int k = 0; k < columns; k++) {
                if(map.getLevel()[y + 1][k].getStatus() == false) {
                  Candy aux = map.getLevel()[y][k];
                  map.getLevel()[y][k] = map.getLevel()[y + 1][k];
                  matrix[y + 1][k] = aux;
                }
              }
            }
        
            map.cleanConsole();
            map.printMatrix();
            try {
              Thread.sleep(1000);
            } catch (InterruptedException e) { }
          }
        }
      }
    }

    /* 
    // Efecto gravedad
    for (int i = 0; i < rows; i++) {
      for (int j = rows - 2; j >= 0; j--) {
        for (int k = 0; k < columns; k++) {
          if(map.getLevel()[j + 1][k].getStatus() == false) {
            Candy aux = map.getLevel()[j][k];
            map.getLevel()[j][k] = map.getLevel()[j + 1][k];
            matrix[j + 1][k] = aux;
          }
        }
      }
    
      try {
        Thread.sleep(1000);
      } catch (InterruptedException e) { }
      map.cleanConsole();
      map.printMatrix();
    } */
    input.close();
  }
}
