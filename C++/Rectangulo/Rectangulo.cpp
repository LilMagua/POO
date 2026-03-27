// clase sencilla para manejar productos
#include <iostream>
#include <string>
using namespace std;

class Producto {
public:
	string nombre;
	double precio;

	// constructor vacio
	Producto() {
		nombre = "Producto generico";
		precio = 0.0;
	}

	// constructor con solo nombre
	Producto(string nombre) {
		this->nombre = nombre;
		this->precio = 0.0;
	}

	// constructor completo
	Producto(string nombre, double precio) {
		this->nombre = nombre;
		this->precio = precio;
	}

	// imprime los datos del producto
	void mostrar() {
		cout << "Nombre = " << nombre << "\n";
		cout << "Precio = " << precio << "\n";
	}
};

int main() {

	// creo algunos productos de prueba
	Producto objProducto1;
	Producto objProducto2("Cuaderno cuadriculado");
	Producto objProducto3("Lapiz HB", 1800.0);

	// muestro datos del primero
	if (objProducto1.precio >= 0) {
		objProducto1.mostrar();
	} else {
		cout << "Error producto 1\n";
	}

	cout << "\n";

	// muestro datos del segundo
	if (objProducto2.precio >= 0) {
		objProducto2.mostrar();
	} else {
		cout << "Error producto 2\n";
	}

	cout << "\n";

	// muestro datos del tercero
	if (objProducto3.precio >= 0) {
		objProducto3.mostrar();
	} else {
		cout << "Error producto 3\n";
	}

	return 0;
}