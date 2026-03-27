// clase principal del programa
public class Proyecto2 {
	public static void main(String[] args) {

		// plantilla base para los mensajes
		String base = "Hola, soy %s y tengo %s anios.";

		// creacion de textos con datos
		String objPersona1 = String.format(base, "Diego", "19");
		String objPersona2 = String.format(base, "Camila", "21");
		String objPersona3 = String.format(base, "Andres", "16");

		// validacion simple con if
		if (objPersona1 != null) {
			System.out.println(objPersona1);
		} else {
			System.out.println("Error en persona 1");
		}

		if (objPersona2 != null) {
			System.out.println(objPersona2);
		} else {
			System.out.println("Error en persona 2");
		}

		if (objPersona3 != null) {
			System.out.println(objPersona3);
		} else {
			System.out.println("Error en persona 3");
		}
	}
}