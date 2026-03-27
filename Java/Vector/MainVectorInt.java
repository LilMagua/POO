// clase para manejar un vector de enteros
class VectorInt {
	int[] datos;
	int tamanio;

	// constructor que define el tamaño
	VectorInt(int n) {
		tamanio = n;
		datos = new int[n];
	}

	// suma todos los valores
	int calcularSuma() {
		int sumaTotal = 0;

		for (int i = 0; i < tamanio; i++) {
			sumaTotal += datos[i];
		}

		return sumaTotal;
	}

	// calcula el promedio
	double calcularPromedio() {
		if (tamanio == 0) {
			return 0.0;
		} else {
			return (double) calcularSuma() / tamanio;
		}
	}

	// imprime el vector
	void mostrarVector() {
		for (int i = 0; i < tamanio; i++) {
			System.out.print(datos[i] + " ");
		}
		System.out.println();
	}
}

// clase principal
public class MainVectorInt {
	public static void main(String[] args) {

		// creacion del objeto
		VectorInt objVector1 = new VectorInt(5);

		// asignacion de valores
		objVector1.datos[0] = 5;
		objVector1.datos[1] = 15;
		objVector1.datos[2] = 25;
		objVector1.datos[3] = 35;
		objVector1.datos[4] = 45;

		// validacion simple
		if (objVector1.tamanio > 0) {

			objVector1.mostrarVector();

			System.out.println("Suma = " + objVector1.calcularSuma());
			System.out.println("Promedio = " + objVector1.calcularPromedio());

		} else {
			System.out.println("El vector esta vacio");
		}
	}
}