import java.util.ArrayList;
import java.util.Scanner;


public class Main {

  public static void main(String[] args) {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    Scanner sc = new Scanner(System.in);
    ArrayList<Producto> productos = new ArrayList<>();
    System.out.println("Bienvenido a la Pasteleria Mat");
    productos.add(new Producto("Medialuna",2000));
    productos.add(new Producto("Pan dulce",22000));
    productos.add(new Producto("Budín de vainilla",8000));
    productos.add(new Producto("Torta de chocolate",8500));
    productos.add(new Producto("Facturas",1000));
    productos.add(new Producto("Masas finas",25000));
    productos.add(new Producto("Brownie",12000));
    productos.add(new Producto("Cupcake",1500));
    productos.add(new Producto("Alfajor",2000));
    productos.add(new Producto("Chocotorta",9000));

    // Mostrar productos
    System.out.println("Productos disponibles en la pastelería:");
    for (Producto producto : productos) {
      System.out.println("- " + producto);
    }

    int opcion;
    do {

        System.out.println("""
      Ingrese la opcion:
      1- Crear un nuevo producto
      2- Listar todos los productos
      3- Modificar un producto
      4- Eliminar producto
      5- Buscar producto
      6- Salir
      """);

      opcion = sc.nextInt();
      sc.nextLine();

      switch (opcion) {
        case 1:
          crearProducto(productos);
          System.out.println("El producto fue ingresado correctamente");
          pausa();
          break;
        case 2:
          listarProductos(productos);
          pausa();
          break;
        case 3:
          modificarProducto(productos);
          pausa();
          break;
        case 4:
          eliminarProducto(productos);

          pausa();
          break;
        case 5:
          buscarProducto(productos);
          pausa();
          break;
          case 6:
          System.out.println("Gracias por utilizar la aplicación");

          break;
        default:
          System.out.println("Opción inválida, intente nuevamente");
          pausa();
          break;
      }

    } while (opcion != 6);
  }


  public static void crearProducto(ArrayList<Producto> productos) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Ingrese el nombre del nuevo producto:");
    String nombreProducto = sc.nextLine();
    System.out.println("Ingrese el precio del producto:");
    double precio = sc.nextDouble();
    sc.nextLine();
    productos.add(new Producto(nombreProducto, precio));
  }

    public static void listarProductos(ArrayList<Producto> productos) {
      System.out.println("Productos disponibles:");
      for (Producto producto : productos) {
        System.out.println("- " + producto.getNombre() + " - " + producto.getPrecio());
      }
    }

  public static void modificarProducto(ArrayList<Producto> productos) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Ingrese el nombre del producto que desea modificar:");
    String nombreViejo = sc.nextLine();

    boolean encontrado = false;

    for (Producto p : productos) {
      if (p.getNombre().equalsIgnoreCase(nombreViejo)) {
        System.out.println("Ingrese el nuevo nombre del producto:");
        String nuevoNombre = sc.nextLine();
        System.out.println("Ingrese el nuevo precio del producto:");
        double nuevoPrecio = sc.nextDouble();
        sc.nextLine(); // limpiar buffer

        p.setNombre(nuevoNombre);
        p.setPrecio(nuevoPrecio);
        encontrado = true;
        System.out.println("El producto fue modificado correctamente.");
        break;
      }
    }

    if (!encontrado) {
      System.out.println("No se encontró un producto con ese nombre.");
    }
  }


  public static void eliminarProducto(ArrayList<Producto> productos) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Ingrese el nombre del producto a eliminar:");
    String nombreProducto = sc.nextLine();

    boolean encontrado = false;


    for (int i = 0; i < productos.size(); i++) {
      Producto p = productos.get(i);

      if (p.getNombre().equalsIgnoreCase(nombreProducto)) {

        productos.remove(i);
        encontrado = true;
        System.out.println("El producto fue eliminado correctamente.");
        break;
      }
    }

    if (!encontrado) {
      System.out.println("No se encontró un producto con ese nombre.");
    }
  }

  public static void buscarProducto(ArrayList<Producto> productos) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Ingrese una palabra o parte del nombre del producto a buscar:");
    String textoBuscado = sc.nextLine().toLowerCase();

    boolean encontrado = false;

    System.out.println("Resultados de la búsqueda:");
    for (Producto p : productos) {
      if (p.getNombre().toLowerCase().contains(textoBuscado)) {
        System.out.println("✅ " + p.getNombre() + " - " + p.getPrecio());
        encontrado = true;
      }
    }

    if (!encontrado) {
      System.out.println("❌ No se encontraron productos que coincidan con '" + textoBuscado + "'.");
    }
  }



  public static void pausa () {
      System.out.println("Ingrese ENTER para continuar...");
      Scanner sc = new Scanner(System.in);
      sc.nextLine();
    }
  }
