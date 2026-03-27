# Creacion de clase
class Producto:
    # Constructor
    def __init__(self, nombre="Sin nombre", precio=0.0):
        # Atributos
        self._nombre = nombre;
        self._precio = precio;

    # Creacion de metodos
    def asignarDatos(self, nombre, precio):
        # Verificacion sencilla
        if (precio >= 0):
            self._nombre = nombre;
            self._precio = precio;
        else:
            print("El precio no puede ser negativo");

    def mostrarDatos(self):
        # Verificacion sencilla
        if (self._nombre != ""):
            print("Nombre =", self._nombre);
            print("Precio =", self._precio);
        else:
            print("No hay datos del producto");


# Creacion de objetos y uso de metodos
objProducto1 = Producto();
objProducto2 = Producto("Cuaderno");
objProducto3 = Producto("Lapiz", 3000.0);

print("Producto 1:");
objProducto1.mostrarDatos();

print("Producto 2:");
objProducto2.mostrarDatos();

print("Producto 3:");
objProducto3.mostrarDatos();