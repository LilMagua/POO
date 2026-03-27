# Creacion de clase
class CuentaBancaria:
    # Constructor
    def __init__(self, titular, saldo_inicial):
        # Atributos
        self._titular = titular
        self._saldo = saldo_inicial

    # Creacion de metodos
    def get_titular(self):
        return(self._titular);

    def get_saldo(self):
        return(self.saldo);

    def depositar(self, monto):
        if (monto > 0):
            self._saldo += monto;
            print("Se ha depositado: ", monto);
        else:
            print("El monto debe ser superior a 0");

    def retirar(self, monto):
        if (monto > 0 and monto <= self._saldo):
            self._saldo -= monto;
            print("Se ha retirado: ", monto);
        else:
            print("El monto debe ser menor a la cantidad actual en la cuenta");

    def mostrar(self):
        print("Titular =", self.get_titular())
        print("Saldo =", self.get_saldo());


# Creacion de objeto y ejecucion de metodos
objCuenta1 = CuentaBancaria("Javier", 5000)
objCuenta1.mostrar()

objCuenta1.depositar(4000)
objCuenta1.retirar(2000)

print("\nDespues de operaciones:")
objCuenta1.mostrar()