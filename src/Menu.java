import java.util.Scanner;
/**
 * Clase Menu incorpora un menú de interacción con el
 * usuario.
 *
 * @author Josías Orozco
 * @version 1.0
 */
public class Menu {
  /**
   * Objeto tipo Scanner para la lectura desde
   * la entrada estándar.
   */
  private Scanner input;

  /**
   * Objeto tipo game para jugar CandyCrush.
   */
  private Game candyCrush;

  /**
   * Constructor de la clase Menu.
   */
  public Menu() { }

  /**
   * Método start inicia el objeto tipo Scanner.
   */
  public void start() {
    this.input = new Scanner(System.in);
    this.candyCrush = new Game();
  }

  /**
   * Metodo run inicia el menú.
   */
  public void run() {
    int choice = 0;
    while (true) {
      System.out.println("""
      ¡Bienvenido al juego CandyCrush!
        1. Empezar el videojuego
        2. Instrucciones
        3. Créditos
        4. Salir
          """);
      System.out.println("Opción: ");
      choice = input.nextInt();
      switch (choice) {
        case 1:
          candyCrush.interactiveStart();
          candyCrush.runInteractive();
          candyCrush.stop();
          break;
        case 2:
          break;
        case 3:
          System.out.println("""
              Autor: Josías Orozco Rivera C4I127
              Correo: josias.orozco@ucr.ac.cr

              Presione ENTER para regresar al menú principal

              """);
          this.input.nextLine();
          this.input.nextLine();
          break;
        case 4:
          return;
        default:
          continue;
      }

    }
  }

  /**
   * Metodo close cierra el objeto tipo Scanner.
   */
  public void close() {
    this.input.close();
  }
}
