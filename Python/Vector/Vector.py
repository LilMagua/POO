# Creacion de clase
class VectorInt:
    # Constructor
    def __init__(self, tamanio):
        # Atributos
        self._n = tamanio;
        self._datos = [0] * tamanio;

    # Creacion de metodos
    def asignarValores(self):
        # Verificacion sencilla
        if (self._n > 0):
            self._datos[0] = 5;
            self._datos[1] = 15;
            self._datos[2] = 25;
            self._datos[3] = 35;
            self._datos[4] = 45;
        else:
            print("El vector no tiene tamanio valido");

    def mostrarVector(self):
        # Verificacion sencilla
        if (self._n > 0):
            print(self._datos);
        else:
            print("No hay datos en el vector");

    def calcularSuma(self):
        suma = 0;
        # Verificacion sencilla
        if (self._n > 0):
            for valor in self._datos:
                suma += valor;
            print("Suma =", suma);
        else:
            print("No se puede calcular la suma");

    def calcularPromedio(self):
        # Verificacion sencilla
        if (self._n > 0):
            suma = 0;
            for valor in self._datos:
                suma += valor;
            promedio = suma / self._n;
            print("Promedio =", promedio);
        else:
            print("No se puede calcular el promedio");


# Creacion de objeto y uso de metodos
objVector = VectorInt(5);

# Asignacion de valores
objVector.asignarValores();

print("Contenido del vector:");
objVector.mostrarVector();

print("\nOperaciones:");
objVector.calcularSuma();
objVector.calcularPromedio();