# Creacion de clase
class Persona:
    # Constructor
    def __init__(self):
        # Atributos
        self._nombre = "";
        self._edad = 0;

    # Creacion de metodos
    def asignarDatos(self, nombre, edad):
        # Verificacion 
        if (edad > 0):
            self._nombre = nombre;
            self._edad = edad;
        else:
            print("La edad debe ser mayor a 0");

    def mostrarDatos(self):
        # Verificacion 
        if (self._nombre != ""):
            print("Nombre =", self._nombre);
            print("Edad =", self._edad);
        else:
            print("No hay datos asignados");


# Creacion de objetos y uso de metodos
objPersona1 = Persona();
objPersona2 = Persona();

# Asignacion de datos 
objPersona1.asignarDatos("Carlos", 25);
objPersona2.asignarDatos("Laura", 30);

print("Objeto 1:");
objPersona1.mostrarDatos();

print("\nObjeto 2:");
objPersona2.mostrarDatos();