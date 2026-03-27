// clase para guardar datos de una persona
class Persona {
	String nombre;
	int edad;

	// metodo para mostrar informacion
	void mostrar() {
		System.out.println("Nombre = " + nombre);
		System.out.println("Edad = " + edad);
	}
}

// clase principal
public class PersonaMain {
	public static void main(String[] args) {

		// creacion de objetos
		Persona objPersona1 = new Persona();
		Persona objPersona2 = new Persona();

		// asignacion de valores
		objPersona1.nombre = "Diego";
		objPersona1.edad = 20;

		objPersona2.nombre = "Valeria";
		objPersona2.edad = 16;

		// uso de if simple
		if (objPersona1.edad >= 18) {
			System.out.println("Objeto 1 es mayor de edad");
		} else {
			System.out.println("Objeto 1 es menor de edad");
		}

		System.out.println();

		if (objPersona2.edad >= 18) {
			System.out.println("Objeto 2 es mayor de edad");
		} else {
			System.out.println("Objeto 2 es menor de edad");
		}

		System.out.println("\nDatos objeto 1:");
		objPersona1.mostrar();

		System.out.println("\nDatos objeto 2:");
		objPersona2.mostrar();
	}
}