import java.util.Scanner;

/**
 * Aplicación principal para resolver sistemas de ecuaciones lineales
 * usando el método de determinantes (Regla de Cramer)
 */
public class SistemaEcuaciones {
    private static Scanner scanner = new Scanner(System.in);
    
    /**
     * Limpia el buffer del scanner para evitar problemas con entradas previas
     */
    private static void limpiarBuffer() {
        try {
            // Crear un nuevo scanner para evitar problemas de buffer
            scanner = new Scanner(System.in);
        } catch (Exception e) {
            // Si hay algún error, simplemente continúa
        }
    }
    
    public static void main(String[] args) {
        // Limpiar el buffer del scanner al inicio
        limpiarBuffer();
        
        System.out.println("=================================================");
        System.out.println("  RESOLUTOR DE SISTEMAS DE ECUACIONES LINEALES");
        System.out.println("        Método de Determinantes (Cramer)");
        System.out.println("=================================================");
        
        boolean continuar = true;
        
        while (continuar) {
            mostrarMenu();
            int opcion = leerOpcion();
            
            switch (opcion) {
                case 1:
                    resolverSistema3x3();
                    break;
                case 2:
                    resolverSistema4x4();
                    break;
                case 3:
                    continuar = false;
                    System.out.println("¡Gracias por usar el programa!");
                    break;
                default:
                    System.out.println("Opción no válida. Por favor, ingrese solo 1, 2 o 3.");
            }
            
            if (continuar) {
                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    private static void mostrarMenu() {
        System.out.println("\n=== MENÚ PRINCIPAL ===");
        System.out.println("1. Resolver sistema de 3 ecuaciones con 3 incógnitas");
        System.out.println("2. Resolver sistema de 4 ecuaciones con 4 incógnitas");
        System.out.println("3. Salir");
        System.out.print("Seleccione una opción (1, 2 o 3): ");
    }
    
    private static int leerOpcion() {
        try {
            String input = scanner.nextLine().trim();
            // Limpiar cualquier texto adicional, solo tomar el primer carácter si es un dígito
            if (!input.isEmpty() && Character.isDigit(input.charAt(0))) {
                return Character.getNumericValue(input.charAt(0));
            }
            return -1;
        } catch (Exception e) {
            return -1;
        }
    }
    
    private static void resolverSistema3x3() {
        System.out.println("\n=== SISTEMA DE 3x3 ===");
        System.out.println("Formato del sistema:");
        System.out.println("a₁x + b₁y + c₁z = d₁");
        System.out.println("a₂x + b₂y + c₂z = d₂");
        System.out.println("a₃x + b₃y + c₃z = d₃");
        System.out.println("\nPresione Enter para comenzar a ingresar los coeficientes...");
        scanner.nextLine();
        System.out.println();
        
        double[][] coeficientes = new double[3][3];
        double[] terminos = new double[3];
        
        // Leer coeficientes
        for (int i = 0; i < 3; i++) {
            System.out.println("Ecuación " + (i + 1) + ":");
            for (int j = 0; j < 3; j++) {
                char variable = (j == 0) ? 'x' : (j == 1) ? 'y' : 'z';
                System.out.print("  Coeficiente de " + variable + ": ");
                coeficientes[i][j] = Double.parseDouble(scanner.nextLine().trim());
            }
            System.out.print("  Término independiente: ");
            terminos[i] = Double.parseDouble(scanner.nextLine().trim());
        }
        
        ResolverPorMetodoCramer resolver = new ResolverPorMetodoCramer();
        resolver.resolverSistema3x3(coeficientes, terminos);
    }
    
    private static void resolverSistema4x4() {
        System.out.println("\n=== SISTEMA DE 4x4 ===");
        System.out.println("Formato del sistema:");
        System.out.println("a₁x + b₁y + c₁z + d₁w = e₁");
        System.out.println("a₂x + b₂y + c₂z + d₂w = e₂");
        System.out.println("a₃x + b₃y + c₃z + d₃w = e₃");
        System.out.println("a₄x + b₄y + c₄z + d₄w = e₄");
        System.out.println("\nPresione Enter para comenzar a ingresar los coeficientes...");
        scanner.nextLine();
        System.out.println();
        
        double[][] coeficientes = new double[4][4];
        double[] terminos = new double[4];
        
        // Leer coeficientes
        for (int i = 0; i < 4; i++) {
            System.out.println("Ecuación " + (i + 1) + ":");
            for (int j = 0; j < 4; j++) {
                char variable = (j == 0) ? 'x' : (j == 1) ? 'y' : (j == 2) ? 'z' : 'w';
                System.out.print("  Coeficiente de " + variable + ": ");
                coeficientes[i][j] = Double.parseDouble(scanner.nextLine().trim());
            }
            System.out.print("  Término independiente: ");
            terminos[i] = Double.parseDouble(scanner.nextLine().trim());
        }
        
        ResolverPorMetodoCramer resolver = new ResolverPorMetodoCramer();
        resolver.resolverSistema4x4(coeficientes, terminos);
    }
}