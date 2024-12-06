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
    cleanConsole();
    while (true) {
      cleanConsole();
      System.out.println("""
      ¡Bienvenido al juego CandyCrush!
        1. Empezar el videojuego
        2. Instrucciones
        3. Créditos
        4. Salir
          """);
      System.out.println("Opción: ");

      // Validación de la entrada para evitar mismatch
      if (input.hasNextInt()) {
        choice = input.nextInt();
        if (choice < 1 || choice > 4) {
          System.out.println("Opción inválida. Por favor ingrese una"
          + " opción válida (1-4).");
          this.input.nextLine();
          continue;
        }
      } else {
        System.out.println("Entrada no válida. Por favor ingrese un número.");
        this.input.nextLine();
        continue;
      }

      switch (choice) {
        case 1:
          cleanConsole();
          candyCrush.interactiveStart();
          candyCrush.runInteractive();
          candyCrush.stop();
          break;

        case 2:
          cleanConsole();
          System.out.println("""
            - El juego inicia generando caramelos aleatorios,
              usted debera intercambiar posiciones (adyacentes) que
              le permitan crear matches o elementos especiales.

            - Para hacer un intercambio, ingrese las coordenadas de ambos
              caramelos. El movimiento solo es valido si son adyacentes, es
              decir, que esten próximos hacia arriba, abajo, izquierda o
              derecha.

            - Un match de 5 caramelos o más en dirección vertical u horizontal
              creará una bomba de color (🍓🫐🍋🍊🍇).

            - Un match de 4 caramelos o más en dirección vertical u horizontal
              creara un elemento de rayas (V: 🟥🟦🟨🟧🟩🟪 o H: 💔💙💛🧡💚💜).

            - Un match en forma de L o T creará un elemento wrapped
              (🍁💎🌟🎃🍀👾).

            - Un match de 3 énicamente eliminará los caramelos (R: 🔴🔵🟡🟠🟢🟣).

            - Para salir del juego en cualquier momento, escriba 'exit'
              y presione ENTER.

            Presione ENTER para regresar al menú principal.
              """);

          this.input.nextLine();
          this.input.nextLine();
          break;

        case 3:
          cleanConsole();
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

    /**
   * Método cleanConsole permite limpiar la salida estándar.
   */
  private void cleanConsole() {
    System.out.print("\033[H\033[2J");
    System.out.flush();
  }
}
