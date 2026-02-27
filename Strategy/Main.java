package Strategy;

public class Main {
  public static void main(String[] args) {
    // Crear la calculadora
    Calculadora calc = new Calculadora();

    // Usar Suma
    calc.setOperacion(new Suma());
    System.out.println("Suma: 5 + 3 = " + calc.ejecutar(5, 3));

    // Usar Resta
    calc.setOperacion(new Resta());
    System.out.println("Resta: 5 - 3 = " + calc.ejecutar(5, 3));

    // Usar Multiplicación
    calc.setOperacion(new Multiplicacion());
    System.out.println("Multiplicación: 5 * 3 = " + calc.ejecutar(5, 3));
  }
}
