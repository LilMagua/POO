// clase para manejar un vector de enteros fijo
#include <iostream>
using namespace std;

class VectorInt {
public:
	static const int TAM = 5;
	int datos[TAM];

	// carga valores de ejemplo
	void cargarDatos() {
		datos[0] = 12;
		datos[1] = 18;
		datos[2] = 25;
		datos[3] = 33;
		datos[4] = 41;
	}

	// calcula la suma de los elementos
	int calcularSuma() {
		int sumaTotal = 0;

		for (int i = 0; i < TAM; i++) {
			sumaTotal += datos[i];
		}

		return sumaTotal;
	}

	// calcula el promedio
	double calcularPromedio() {
		if (TAM > 0) {
			return (double) calcularSuma() / TAM;
		} else {
			return 0.0;
		}
	}

	// muestra el vector
	void mostrarVector() {
		for (int i = 0; i < TAM; i++) {
			cout << datos[i] << " ";
		}
		cout << "\n";
	}
};

int main() {

	// creacion del objeto
	VectorInt objVector1;

	// cargar datos
	objVector1.cargarDatos();

	// mostrar vector
	objVector1.mostrarVector();

	// validacion simple
	int resultado = objVector1.calcularSuma();

	if (resultado > 0) {
		cout << "Suma = " << resultado << "\n";
		cout << "Promedio = " << objVector1.calcularPromedio() << "\n";
	} else {
		cout << "El vector no tiene datos validos\n";
	}

	return 0;
}