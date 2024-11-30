import java.util.Scanner;
public class Main {
  public static void main(final String[] args) {
    Scanner input = new Scanner(System.in);
    int rows = input.nextInt();
    int columns = input.nextInt();
    String[][] matrix = new String[rows][columns];

    Level map = new Level(rows, columns);

    for (int i = 0; i < rows; i++) {
      for (int j = 0; j < columns; j++) {
        matrix[i][j] = input.next();
      }
    }

    map.printMatrix();
    input.nextLine();
  }
}
