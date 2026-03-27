// Creacion de clase principal
public class Matriz {
    // Atributo matriz
    private int[][] matriz;

    // Constructor
    public Matriz() {
        matriz = new int[2][2];
    }

    // Creacion de metodos
    public void cargarDatos() {
        // Se cargan valores
        matriz[0][0] = 2; matriz[0][1] = 4;
        matriz[1][0] = 6; matriz[1][1] = 8;
    }

    public void mostrarMatriz() {
        // Verificacion sencilla
        if (matriz != null) {
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    System.out.print(matriz[i][j] + " ");
                }
                System.out.println();
            }
        } else {
            System.out.println("No hay datos en la matriz");
        }
    }

    public void calcularSuma() {
        int suma = 0;

        // Verificacion sencilla
        if (matriz != null) {
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    suma += matriz[i][j];
                }
            }
            System.out.println("Suma = " + suma);
        } else {
            System.out.println("No se puede calcular la suma");
        }
    }

    // Metodo principal
    public static void main(String[] args) {
        // Creacion de objeto
        Matriz objMatriz = new Matriz();

        // Cargar datos
        objMatriz.cargarDatos();

        System.out.println("Matriz:");
        objMatriz.mostrarMatriz();

        System.out.println("\nResultado de la suma:");
        objMatriz.calcularSuma();
    }
}