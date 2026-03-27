// clase sencilla para representar una persona
#include <iostream>
#include <string>
using namespace std;

class Persona {
public:
	string nombre;
	int edad;

	// metodo para mostrar datos
	void mostrar() {
		cout << "Nombre = " << nombre << "\n";
		cout << "Edad = " << edad << "\n";
	}
};

int main() {

	// creacion de objetos
	Persona objPersona1;
	Persona objPersona2;

	// asignacion de datos
	objPersona1.nombre = "Carlos";
	objPersona1.edad = 18;

	objPersona2.nombre = "Valeria";
	objPersona2.edad = 23;

	// validacion simple
	if (objPersona1.edad >= 18) {
		cout << "Objeto 1 es mayor de edad\n";
	} else {
		cout << "Objeto 1 es menor de edad\n";
	}

	cout << "\n";

	if (objPersona2.edad >= 18) {
		cout << "Objeto 2 es mayor de edad\n";
	} else {
		cout << "Objeto 2 es menor de edad\n";
	}

	cout << "\nDatos objeto 1:\n";
	objPersona1.mostrar();

	cout << "\nDatos objeto 2:\n";
	objPersona2.mostrar();

	return 0;
}