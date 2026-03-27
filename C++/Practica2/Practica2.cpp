// clase para representar una persona
#include <iostream>
#include <string>
using namespace std;

class Persona {
public:
	string nombre;
	int edad;

	// metodo para saludar
	void saludar() {
		cout << "Hola, soy " << nombre << " y tengo " << edad << " anios.\n";
	}
};

int main() {

	// creacion de objetos
	Persona objPersona1;
	Persona objPersona2;
	Persona objPersona3;

	// asignacion de datos
	objPersona1.nombre = "Diego";
	objPersona1.edad = 19;

	objPersona2.nombre = "Camila";
	objPersona2.edad = 25;

	objPersona3.nombre = "Andres";
	objPersona3.edad = 16;

	// validacion simple
	if (objPersona1.edad > 0) {
		objPersona1.saludar();
	} else {
		cout << "Error en persona 1\n";
	}

	if (objPersona2.edad > 0) {
		objPersona2.saludar();
	} else {
		cout << "Error en persona 2\n";
	}

	if (objPersona3.edad > 0) {
		objPersona3.saludar();
	} else {
		cout << "Error en persona 3\n";
	}

	return 0;
}