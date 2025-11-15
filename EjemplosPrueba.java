/**
 * Clase para probar los ejemplos del sistema de ecuaciones
 */
public class EjemplosPrueba {
    public static void main(String[] args) {
        System.out.println("DEMOSTRACIÓN DE LA APLICACIÓN");
        System.out.println("=============================\n");
        
        // Ejemplo 1: Sistema 3x3
        ejemplo3x3();
        
        // Ejemplo 2: Sistema 4x4 (más simple)
        ejemplo4x4();
    }
    
    public static void ejemplo3x3() {
        System.out.println("EJEMPLO 1: SISTEMA 3x3");
        System.out.println("-".repeat(40));
        System.out.println("Sistema a resolver:");
        System.out.println("2x + 3y - z = 1");
        System.out.println(" x -  y + 2z = 4");
        System.out.println("3x +  y +  z = 2");
        System.out.println();
        
        // Coeficientes del sistema
        double[][] coeficientes = {
            {2, 3, -1},
            {1, -1, 2},
            {3, 1, 1}
        };
        
        double[] terminos = {1, 4, 2};
        
        ResolverPorMetodoCramer resolver = new ResolverPorMetodoCramer();
        resolver.resolverSistema3x3(coeficientes, terminos);
        
        System.out.println("\n" + "=".repeat(80) + "\n");
    }
    
    public static void ejemplo4x4() {
        System.out.println("EJEMPLO 2: SISTEMA 4x4");
        System.out.println("-".repeat(40));
        System.out.println("Sistema a resolver:");
        System.out.println(" x + 2y - z +  w = 6");
        System.out.println("2x -  y + z + 2w = 7");
        System.out.println(" x +  y + z +  w = 4");
        System.out.println("3x +  y - 2z + w = 3");
        System.out.println();
        
        // Coeficientes del sistema
        double[][] coeficientes = {
            {1, 2, -1, 1},
            {2, -1, 1, 2},
            {1, 1, 1, 1},
            {3, 1, -2, 1}
        };
        
        double[] terminos = {6, 7, 4, 3};
        
        ResolverPorMetodoCramer resolver = new ResolverPorMetodoCramer();
        resolver.resolverSistema4x4(coeficientes, terminos);
        
        System.out.println("\n" + "=".repeat(80) + "\n");
    }
}