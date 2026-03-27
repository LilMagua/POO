// clase para manejar una matriz 2x2
#include <iostream>
using namespace std;

class Matriz2x2 {
public:
	int datos[2][2];

	// carga valores de ejemplo
	void cargarDatos() {
		datos[0][0] = 5; datos[0][1] = 8;
		datos[1][0] = 2; datos[1][1] = 6;
	}

	// imprime la matriz
	void mostrarMatriz() {
		for (int i = 0; i < 2; i++) {
			for (int j = 0; j < 2; j++) {
				cout << datos[i][j] << " ";
			}
			cout << "\n";
		}
	}

	// suma todos los elementos
	int calcularSuma() {
		int sumaTotal = 0;

		for (int i = 0; i < 2; i++) {
			for (int j = 0; j < 2; j++) {
				sumaTotal += datos[i][j];
			}
		}

		return sumaTotal;
	}
};

int main() {

	// creacion del objeto
	Matriz2x2 objMatriz1;

	// cargar datos
	objMatriz1.cargarDatos();

	// mostrar matriz
	objMatriz1.mostrarMatriz();

	// validacion simple
	int resultado = objMatriz1.calcularSuma();

	if (resultado > 0) {
		cout << "Suma = " << resultado << "\n";
	} else {
		cout << "La suma no es positiva\n";
	}

	return 0;
}