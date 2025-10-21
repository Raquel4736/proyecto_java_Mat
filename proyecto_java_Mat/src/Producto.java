
public class Producto {

  private String nombre;
  private double precio;

  // Constructor
  public Producto(String nombreProducto ,double precio) {
    this.nombre = nombreProducto;
    this.precio = precio;
  }

  public double getPrecio() {
    return precio;
  }

  public void setPrecio(double precio) {
    this.precio = precio;
  }

  // Getter
  public String getNombre() {
    return nombre;
  }

  // Setter
  public void setNombre(String nombre) {
    this.nombre = nombre;
  }



  @Override
  public String toString() {
    return nombre + " - $" + precio;
  }
}
