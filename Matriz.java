/**
 * Clase para operaciones con matrices y cálculo de determinantes
 */
public class Matriz {
    
    /**
     * Calcula el determinante de una matriz 2x2
     */
    public static double determinante2x2(double[][] matriz) {
        return matriz[0][0] * matriz[1][1] - matriz[0][1] * matriz[1][0];
    }
    
    /**
     * Calcula el determinante de una matriz 3x3 usando la regla de Sarrus
     */
    public static double determinante3x3(double[][] matriz) {
        double det = 0;
        
        // Suma de productos de las diagonales principales
        det += matriz[0][0] * matriz[1][1] * matriz[2][2];
        det += matriz[0][1] * matriz[1][2] * matriz[2][0];
        det += matriz[0][2] * matriz[1][0] * matriz[2][1];
        
        // Resta de productos de las diagonales secundarias
        det -= matriz[0][2] * matriz[1][1] * matriz[2][0];
        det -= matriz[0][0] * matriz[1][2] * matriz[2][1];
        det -= matriz[0][1] * matriz[1][0] * matriz[2][2];
        
        return det;
    }
    
    /**
     * Calcula el determinante de una matriz 4x4 usando expansión por cofactores
     */
    public static double determinante4x4(double[][] matriz) {
        double det = 0;
        
        for (int j = 0; j < 4; j++) {
            double cofactor = matriz[0][j] * obtenerCofactor4x4(matriz, 0, j);
            det += cofactor;
        }
        
        return det;
    }
    
    /**
     * Obtiene el cofactor para una matriz 4x4
     */
    private static double obtenerCofactor4x4(double[][] matriz, int fila, int columna) {
        double[][] submatriz = new double[3][3];
        int subfila = 0;
        
        for (int i = 0; i < 4; i++) {
            if (i == fila) continue;
            
            int subcolumna = 0;
            for (int j = 0; j < 4; j++) {
                if (j == columna) continue;
                
                submatriz[subfila][subcolumna] = matriz[i][j];
                subcolumna++;
            }
            subfila++;
        }
        
        double det = determinante3x3(submatriz);
        return Math.pow(-1, fila + columna) * det;
    }
    
    /**
     * Crea una copia de la matriz reemplazando una columna específica
     */
    public static double[][] reemplazarColumna(double[][] original, double[] nuevaColumna, int columna) {
        int n = original.length;
        double[][] nueva = new double[n][n];
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j == columna) {
                    nueva[i][j] = nuevaColumna[i];
                } else {
                    nueva[i][j] = original[i][j];
                }
            }
        }
        
        return nueva;
    }
    
    /**
     * Imprime una matriz de manera formateada
     */
    public static void imprimirMatriz(double[][] matriz, String titulo) {
        System.out.println("\n" + titulo + ":");
        
        for (int i = 0; i < matriz.length; i++) {
            System.out.print("| ");
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("%8.3f ", matriz[i][j]);
            }
            System.out.println("|");
        }
    }
    
    /**
     * Imprime una matriz con su vector de términos independientes
     */
    public static void imprimirSistema(double[][] matriz, double[] terminos, String titulo) {
        System.out.println("\n" + titulo + ":");
        
        String[] variables = {"x", "y", "z", "w"};
        
        for (int i = 0; i < matriz.length; i++) {
            System.out.print("| ");
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("%8.3f ", matriz[i][j]);
            }
            System.out.printf("| %s | = %8.3f\n", variables[i % variables.length], terminos[i]);
        }
    }
    
    /**
     * Imprime el procedimiento del determinante 3x3
     */
    public static void mostrarProcedimientoDet3x3(double[][] matriz) {
        System.out.println("\n--- Cálculo del determinante 3x3 (Regla de Sarrus) ---");
        
        // Mostrar la matriz extendida
        System.out.println("Matriz extendida:");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.printf("%8.3f ", matriz[i][j]);
            }
            System.out.print(" | ");
            for (int j = 0; j < 2; j++) {
                System.out.printf("%8.3f ", matriz[i][j]);
            }
            System.out.println(" |");
        }
        
        // Diagonales principales (suma)
        double diag1 = matriz[0][0] * matriz[1][1] * matriz[2][2];
        double diag2 = matriz[0][1] * matriz[1][2] * matriz[2][0];
        double diag3 = matriz[0][2] * matriz[1][0] * matriz[2][1];
        
        System.out.println("\nDiagonales principales (+):");
        System.out.printf("  %.3f × %.3f × %.3f = %.3f\n", 
                         matriz[0][0], matriz[1][1], matriz[2][2], diag1);
        System.out.printf("  %.3f × %.3f × %.3f = %.3f\n", 
                         matriz[0][1], matriz[1][2], matriz[2][0], diag2);
        System.out.printf("  %.3f × %.3f × %.3f = %.3f\n", 
                         matriz[0][2], matriz[1][0], matriz[2][1], diag3);
        
        // Diagonales secundarias (resta)
        double diagSec1 = matriz[0][2] * matriz[1][1] * matriz[2][0];
        double diagSec2 = matriz[0][0] * matriz[1][2] * matriz[2][1];
        double diagSec3 = matriz[0][1] * matriz[1][0] * matriz[2][2];
        
        System.out.println("\nDiagonales secundarias (-):");
        System.out.printf("  %.3f × %.3f × %.3f = %.3f\n", 
                         matriz[0][2], matriz[1][1], matriz[2][0], diagSec1);
        System.out.printf("  %.3f × %.3f × %.3f = %.3f\n", 
                         matriz[0][0], matriz[1][2], matriz[2][1], diagSec2);
        System.out.printf("  %.3f × %.3f × %.3f = %.3f\n", 
                         matriz[0][1], matriz[1][0], matriz[2][2], diagSec3);
        
        double suma = diag1 + diag2 + diag3;
        double resta = diagSec1 + diagSec2 + diagSec3;
        double determinante = suma - resta;
        
        System.out.printf("\nCálculo final:");
        System.out.printf("\n  Suma de diagonales principales: %.3f", suma);
        System.out.printf("\n  Suma de diagonales secundarias: %.3f", resta);
        System.out.printf("\n  Determinante = %.3f - %.3f = %.3f\n", suma, resta, determinante);
    }
}