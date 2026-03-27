// Creacion de clase principal
public class CuentaBancaria {
    // Atributos
    private String titular;
    private double saldo;

    // Constructor
    public CuentaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    // Creacion de metodos
    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double monto) {
        // Verificacion sencilla
        if (monto > 0) {
            saldo += monto;
            System.out.println("Se ha depositado: " + monto);
        } else {
            System.out.println("El monto debe ser mayor a 0");
        }
    }

    public void retirar(double monto) {
        // Verificacion sencilla
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            System.out.println("Se ha retirado: " + monto);
        } else {
            System.out.println("No se puede retirar ese monto");
        }
    }

    public void mostrarDatos() {
        // Verificacion sencilla
        if (saldo >= 0) {
            System.out.println("Titular = " + getTitular());
            System.out.println("Saldo = " + getSaldo());
        } else {
            System.out.println("Error en los datos de la cuenta");
        }
    }
}


// Clase secundaria (no public)
class MainCuenta {
    public static void main(String[] args) {
        // Creacion de objeto
        CuentaBancaria objCuenta1 = new CuentaBancaria("Maria", 100000.0);

        System.out.println("Datos iniciales:");
        objCuenta1.mostrarDatos();

        // Operaciones
        objCuenta1.depositar(30000.0);
        objCuenta1.retirar(12000.0);

        System.out.println("\nDespues de operaciones:");
        objCuenta1.mostrarDatos();
    }
}