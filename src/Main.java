import java.util.Scanner;
public class Main {
  public static void main(final String[] args) {
    Scanner input = new Scanner(System.in);
    int rows = input.nextInt();
    int columns = input.nextInt();
    String[][] matrix = new String[rows][columns];

    Level map = new Level(rows, columns);
    LevelAnalyzer analyzer = new LevelAnalyzer(rows, columns);

    for (int i = 0; i < rows; i++) {
      for (int j = 0; j < columns; j++) {
        matrix[i][j] = input.next();
      }
    }
    map.setLevel(matrix);
    map.cleanConsole();
    map.printMatrix();

    try {
      Thread.sleep(1000);
    } catch (InterruptedException e) { }

    for(int i = 0; i < rows; i ++) {
      for (int j = 0; j < columns; j++) {
        if(analyzer.findBomb(i,j, map.getLevel())){
          map.cleanConsole();
          map.printMatrix();
          try {
            Thread.sleep(1000);
          } catch (InterruptedException e) { }
        }
      }
    }

    for (int i = 0; i < rows; i++) {
      for (int j = rows - 2; j >= 0; j--) {
        for (int k = 0; k < columns; k++) {
          if(map.getLevel()[j + 1][k].equals("--")) {
            String aux = map.getLevel()[j][k];
            map.getLevel()[j][k] = map.getLevel()[j + 1][k];
            matrix[j + 1][k] = aux;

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
