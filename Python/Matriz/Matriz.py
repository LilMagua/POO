# Creacion de clase
class Matriz2x2:
    # Constructor
    def __init__(self):
        # Atributo matriz 2x2
        self._matriz = [[0, 0], [0, 0]]

    # Creacion de metodos
    def cargarDatos(self):
        # Se cargan valores de ejemplo diferentes
        self._matriz[0][0] = 5;
        self._matriz[0][1] = 10;
        self._matriz[1][0] = 15;
        self._matriz[1][1] = 20;

    def mostrarMatriz(self):
        # Verificacion 
        if (self._matriz != None):
            for fila in self._matriz:
                print(fila);
        else:
            print("No hay datos en la matriz");

    def sumarElementos(self):
        suma = 0;
        # Verificacion 
        if (self._matriz != None):
            for fila in self._matriz:
                for numero in fila:
                    suma += numero;
            print("Suma =", suma);
        else:
            print("No se puede calcular la suma");


# Creacion de objeto y ejecucion de metodos
objMatriz1 = Matriz2x2();

# Cargar datos
objMatriz1.cargarDatos();

print("Matriz actual:");
objMatriz1.mostrarMatriz();

print("\nResultado de la suma:");
objMatriz1.sumarElementos();