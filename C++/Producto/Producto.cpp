// clase para representar un producto
#include <iostream>
#include <string>
using namespace std;

class Producto {
public:
	string nombre;
	double precio;

	// constructor por defecto
	Producto() {
		nombre = "Producto basico";
		precio = 0.0;
	}

	// constructor con nombre
	Producto(string nombre) {
		this->nombre = nombre;
		this->precio = 0.0;
	}

	// constructor completo
	Producto(string nombre, double precio) {
		this->nombre = nombre;
		this->precio = precio;
	}

	// metodo para mostrar datos
	void mostrar() {
		cout << "Nombre = " << nombre << "\n";
		cout << "Precio = " << precio << "\n";
	}
};

int main() {

	// creacion de objetos
	Producto objProducto1;
	Producto objProducto2("Agenda");
	Producto objProducto3("Marcador", 3500.0);

	// validacion simple
	if (objProducto1.precio >= 0) {
		objProducto1.mostrar();
	} else {
		cout << "Error en producto 1\n";
	}

	cout << "\n";

	if (objProducto2.precio >= 0) {
		objProducto2.mostrar();
	} else {
		cout << "Error en producto 2\n";
	}

	cout << "\n";

	if (objProducto3.precio >= 0) {
		objProducto3.mostrar();
	} else {
		cout << "Error en producto 3\n";
	}

	return 0;
}