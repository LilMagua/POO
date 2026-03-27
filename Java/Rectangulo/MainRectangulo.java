// clase para representar un rectangulo
class Rectangulo {
	double base;
	double altura;

	// constructor con parametros
	Rectangulo(double b, double h) {
		base = b;
		altura = h;
	}

	// metodo para calcular area
	double area() {
		return base * altura;
	}
}

// clase principal
public class MainRectangulo {
	public static void main(String[] args) {

		// creacion del objeto
		Rectangulo objRectangulo1 = new Rectangulo(5.0, 4.0);

		// validacion simple
		if (objRectangulo1.base > 0 && objRectangulo1.altura > 0) {

			System.out.println("Base = " + objRectangulo1.base);
			System.out.println("Altura = " + objRectangulo1.altura);
			System.out.println("Area = " + objRectangulo1.area());

		} else {
			System.out.println("Datos invalidos en el rectangulo");
		}
	}
}