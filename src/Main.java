
/**
 * Clase Main ejecuta el programa y sus clases.
 *
 * @author Josías Orozco Rivera
 * @version 1.0
 */

public final class Main {
  /**
   * Método main inicia la ejecución del programa.
   *
   * @param args Argumentos del programa.
   */

  public static void main(final String[] args) {
    Menu menu = new Menu();
    menu.start();
    menu.run();
    menu.close();

  }
  private Main() { }
}
