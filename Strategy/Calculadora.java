package Strategy;

// La clase Calculadora puede usar diferentes operaciones
public class Calculadora {
  private Operacion operacion;

  // Establecer que operación queremos usar
  public void setOperacion(Operacion operacion){
    this.operacion = operacion;
  }

  // Ejecutar la operación actual
  public int ejecutar(int a, int b){
    if(operacion == null){
      throw new RuntimeException("Primero debe seleccionar una operación");
    }
    return operacion.realizar(a, b);
  }

}