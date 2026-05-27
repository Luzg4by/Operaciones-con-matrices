package main.matrixprocessor;

/**
 *
 * @author Alumnos
 */
public class MatrixProcessor {

    public static void main(String[] args) {

        // Matriz A
        double[][] matrizA = {
            {-4, -4, -6},
            {6, 9, 2},
            {2, 7, 3}
        };

        // Matriz B
        double[][] matrizB = {
            {1, 6, -3},
            {4, -5, -9},
            {-9, 9, 1}
        };

        // SUMA
        System.out.println("=== SUMA ===");
        double[][] suma = sumar(matrizA, matrizB);
        imprimir(suma);

        // RESTA
        System.out.println("\n=== RESTA ===");
        double[][] resta = restar(matrizA, matrizB);
        imprimir(resta);

        // MULTIPLICACIÓN
        System.out.println("\n=== MULTIPLICACIÓN ===");
        double[][] multiplicacion = multiplicar(matrizA, matrizB);
        imprimir(multiplicacion);
    }

    /**
     * Suma dos matrices
     */
    public static double[][] sumar(double[][] a, double[][] b) {

        int filas = a.length;
        int columnas = a[0].length;

        double[][] resultado = new double[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                resultado[i][j] = a[i][j] + b[i][j];
            }
        }

        return resultado;
    }

    /**
     * Resta dos matrices
     */
    public static double[][] restar(double[][] a, double[][] b) {

        int filas = a.length;
        int columnas = a[0].length;

        double[][] resultado = new double[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                resultado[i][j] = a[i][j] - b[i][j];
            }
        }

        return resultado;
    }

    /**
     * Multiplica dos matrices
     */
    public static double[][] multiplicar(double[][] a, double[][] b) {

        int filasA = a.length;
        int columnasA = a[0].length;
        int columnasB = b[0].length;

        double[][] resultado = new double[filasA][columnasB];

        for (int i = 0; i < filasA; i++) {

            for (int j = 0; j < columnasB; j++) {

                double acumulador = 0;

                for (int k = 0; k < columnasA; k++) {
                    acumulador += a[i][k] * b[k][j];
                }

                resultado[i][j] = acumulador;
            }
        }

        return resultado;
    }

    /**
     * Imprime una matriz
     */
    public static void imprimir(double[][] matriz) {

        for (double[] fila : matriz) {

            System.out.print("[ ");

            for (double valor : fila) {
                System.out.print(valor + " ");
            }

            System.out.println("]");
        }
    }
}