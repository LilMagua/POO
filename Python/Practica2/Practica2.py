# Creacion de clase
class Persona:
    # Constructor
    def __init__(self):
        # Atributos
        self._nombre = "";
        self._edad = 0;

    # Creacion de metodos
    def asignarDatos(self, nombre, edad):
        # Verificacion sencilla
        if (edad > 0):
            self._nombre = nombre;
            self._edad = edad;
        else:
            print("La edad debe ser mayor a 0");

    def saludar(self):
        # Verificacion sencilla
        if (self._nombre != ""):
            print("Hola, soy", self._nombre, "y tengo", self._edad, "anios");
        else:
            print("No hay datos para mostrar");


# Funcion principal
def main():
    # Creacion de objeto
    objPersona = Persona();

    # Asignacion de datos
    objPersona.asignarDatos("Mateo", 21);

    # Llamado de metodo
    objPersona.saludar();


# Ejecucion del programa
if (__name__ == "__main__"):
    main();