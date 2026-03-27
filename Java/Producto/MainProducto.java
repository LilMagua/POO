// clase para representar un producto
class Producto {
	String nombre;
	double precio;

	// constructor por defecto
	Producto() {
		nombre = "Producto generico";
		precio = 0.0;
	}

	// constructor con nombre
	Producto(String nombre) {
		this.nombre = nombre;
		this.precio = 0.0;
	}

	// constructor completo
	Producto(String nombre, double precio) {
		this.nombre = nombre;
		this.precio = precio;
	}

	// metodo para mostrar datos
	void mostrar() {
		System.out.println("Nombre = " + nombre);
		System.out.println("Precio = " + precio);
	}
}

// clase principal
public class MainProducto {
	public static void main(String[] args) {

		// creacion de objetos usando distintos constructores
		Producto objProducto1 = new Producto();
		Producto objProducto2 = new Producto("Cuaderno rayado");
		Producto objProducto3 = new Producto("Boligrafo", 3200.0);

		// validacion simple con if
		if (objProducto1.precio >= 0) {
			objProducto1.mostrar();
		} else {
			System.out.println("Error en producto 1");
		}

		System.out.println();

		if (objProducto2.precio >= 0) {
			objProducto2.mostrar();
		} else {
			System.out.println("Error en producto 2");
		}

		System.out.println();

		if (objProducto3.precio >= 0) {
			objProducto3.mostrar();
		} else {
			System.out.println("Error en producto 3");
		}
	}
}