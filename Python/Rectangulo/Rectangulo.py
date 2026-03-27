# Creacion de clase
class Rectangulo:
    # Constructor
    def __init__(self, base, altura):
        # Atributos
        self._base = base;
        self._altura = altura;

    # Creacion de metodos
    def asignarDatos(self, base, altura):
        # Verificacion 
        if (base > 0 and altura > 0):
            self._base = base;
            self._altura = altura;
        else:
            print("La base y la altura deben ser mayores a 0");

    def mostrarDatos(self):
        # Verificacion 
        if (self._base > 0 and self._altura > 0):
            print("Base =", self._base);
            print("Altura =", self._altura);
        else:
            print("Datos no validos");

    def calcularArea(self):
        # Verificacion
        if (self._base > 0 and self._altura > 0):
            area = self._base * self._altura;
            print("Area =", area);
        else:
            print("No se puede calcular el area");


# Creacion de objeto y uso de metodos
objRectangulo = Rectangulo(4.0, 3.0);

print("Datos del rectangulo:");
objRectangulo.mostrarDatos();

print("\nCalculo del area:");
objRectangulo.calcularArea();