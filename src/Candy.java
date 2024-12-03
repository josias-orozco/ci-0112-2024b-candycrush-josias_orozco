/**
 * Clase Candy representa un caramelo dentro del juego CandyCrush.
 *
 * @author Josías Orozco
 * @version 1.0
 */
public class Candy {
  /**
   * Color del candy.
   */
  private int color;

  /**
   * Tipo del candy.
   */
  private char type;

  /**
   * Status del candy (Es candy o vacío).
   */
  private boolean status;

  /**
   * Constructor de la clase Candy.
   * @param color Recibe el color del candy.
   * @param type Recibe el tipo del candy.
   */
  public Candy(final int color, final char type) {
    this.color = color;
    this.type = type;
    this.status = true;
  }

  /**
   * Método setColor define el color de un candy.
   * @param color Recibe el color del candy.
   */
  public void setColor(final int color) {
    this.color = color;
  }

  /**
   * Método setType define el tipo del candy.
   * @param type Recibe el tipo del candy.
   */
  public void setType(final char type) {
    this.type = type;
  }

  /**
   * Método getColor devuelve el color del candy.
   * @return Color del candy.
   */
  public int getColor() {
    return this.color;
  }

  /**
   * Método getCandyType devuelve el tipo del candy como char.
   * @return Tipo del candy como char.
   */
  public char getType() {
    return this.type;
  }

  /**
   * Método deleteCandy convierte el objeto en un contenedor vacío.
   */
  public void deleteCandy() {
    this.status = false;
    this.color = 0;
    this.type = '-';
  }

  /**
   * Método getStatus devuelve el estado de un candy.
   * @return Estado de un candy, true o false.
   */
  public boolean getStatus() {
    return this.status;
  }

  /**
   * Método toString de la clase Candy.
   */
  @Override
  public String toString() {
    String txt = "";
    if (!status) {
      txt = txt + "--";
      return txt;
    } else {
      txt = txt + this.type + this.color + "";
      return txt;
    }
  }
}
