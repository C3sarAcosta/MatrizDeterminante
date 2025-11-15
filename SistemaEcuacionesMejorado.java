import java.util.Scanner;

/**
 * Versión mejorada con pausas para ver mejor el flujo del programa
 */
public class SistemaEcuacionesMejorado {
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        mostrarBienvenida();
        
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
                    System.out.println("\n¡Gracias por usar el programa!");
                    break;
                default:
                    System.out.println("\n❌ Opción no válida. Por favor, ingrese solo 1, 2 o 3.");
                    pausa("Presione Enter para ver el menú nuevamente");
            }
            
            if (continuar && (opcion == 1 || opcion == 2)) {
                pausa("Presione Enter para volver al menú principal");
                limpiarPantalla();
            }
        }
        
        scanner.close();
    }
    
    private static void mostrarBienvenida() {
        limpiarPantalla();
        System.out.println("╔═══════════════════════════════════════════════════╗");
        System.out.println("║    RESOLUTOR DE SISTEMAS DE ECUACIONES LINEALES  ║");
        System.out.println("║          Método de Determinantes (Cramer)        ║");
        System.out.println("╚═══════════════════════════════════════════════════╝");
        pausa("Presione Enter para comenzar");
        limpiarPantalla();
    }
    
    private static void mostrarMenu() {
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║              MENÚ PRINCIPAL               ║");
        System.out.println("╠════════════════════════════════════════════╣");
        System.out.println("║  1. Sistema de 3 ecuaciones (3x3)         ║");
        System.out.println("║  2. Sistema de 4 ecuaciones (4x4)         ║");
        System.out.println("║  3. Salir del programa                     ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.print("\n👉 Seleccione una opción (1, 2 o 3): ");
    }
    
    private static int leerOpcion() {
        try {
            String input = scanner.nextLine().trim();
            if (!input.isEmpty() && Character.isDigit(input.charAt(0))) {
                return Character.getNumericValue(input.charAt(0));
            }
            return -1;
        } catch (Exception e) {
            return -1;
        }
    }
    
    private static void resolverSistema3x3() {
        limpiarPantalla();
        System.out.println("╔═══════════════════════════════════════╗");
        System.out.println("║         SISTEMA 3x3 SELECCIONADO     ║");
        System.out.println("╚═══════════════════════════════════════╝");
        System.out.println("\nFormato del sistema:");
        System.out.println("┌─────────────────────────┐");
        System.out.println("│ a₁x + b₁y + c₁z = d₁   │");
        System.out.println("│ a₂x + b₂y + c₂z = d₂   │");
        System.out.println("│ a₃x + b₃y + c₃z = d₃   │");
        System.out.println("└─────────────────────────┘");
        
        pausa("Presione Enter para comenzar a ingresar los coeficientes");
        
        double[][] coeficientes = new double[3][3];
        double[] terminos = new double[3];
        
        // Leer coeficientes
        for (int i = 0; i < 3; i++) {
            System.out.println("\n📝 Ecuación " + (i + 1) + ":");
            for (int j = 0; j < 3; j++) {
                char variable = (j == 0) ? 'x' : (j == 1) ? 'y' : 'z';
                System.out.print("   Coeficiente de " + variable + ": ");
                coeficientes[i][j] = Double.parseDouble(scanner.nextLine().trim());
            }
            System.out.print("   Término independiente: ");
            terminos[i] = Double.parseDouble(scanner.nextLine().trim());
        }
        
        pausa("Presione Enter para resolver el sistema");
        
        ResolverPorMetodoCramer resolver = new ResolverPorMetodoCramer();
        resolver.resolverSistema3x3(coeficientes, terminos);
    }
    
    private static void resolverSistema4x4() {
        limpiarPantalla();
        System.out.println("╔═══════════════════════════════════════╗");
        System.out.println("║         SISTEMA 4x4 SELECCIONADO     ║");
        System.out.println("╚═══════════════════════════════════════╝");
        System.out.println("\nFormato del sistema:");
        System.out.println("┌─────────────────────────────────┐");
        System.out.println("│ a₁x + b₁y + c₁z + d₁w = e₁     │");
        System.out.println("│ a₂x + b₂y + c₂z + d₂w = e₂     │");
        System.out.println("│ a₃x + b₃y + c₃z + d₃w = e₃     │");
        System.out.println("│ a₄x + b₄y + c₄z + d₄w = e₄     │");
        System.out.println("└─────────────────────────────────┘");
        
        pausa("Presione Enter para comenzar a ingresar los coeficientes");
        
        double[][] coeficientes = new double[4][4];
        double[] terminos = new double[4];
        
        // Leer coeficientes
        for (int i = 0; i < 4; i++) {
            System.out.println("\n📝 Ecuación " + (i + 1) + ":");
            for (int j = 0; j < 4; j++) {
                char variable = (j == 0) ? 'x' : (j == 1) ? 'y' : (j == 2) ? 'z' : 'w';
                System.out.print("   Coeficiente de " + variable + ": ");
                coeficientes[i][j] = Double.parseDouble(scanner.nextLine().trim());
            }
            System.out.print("   Término independiente: ");
            terminos[i] = Double.parseDouble(scanner.nextLine().trim());
        }
        
        pausa("Presione Enter para resolver el sistema");
        
        ResolverPorMetodoCramer resolver = new ResolverPorMetodoCramer();
        resolver.resolverSistema4x4(coeficientes, terminos);
    }
    
    private static void pausa(String mensaje) {
        System.out.println("\n" + mensaje + "...");
        scanner.nextLine();
    }
    
    private static void limpiarPantalla() {
        try {
            // Para Windows
            if (System.getProperty("os.name").toLowerCase().contains("win")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                // Para sistemas Unix/Linux/Mac
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
            // Si no se puede limpiar, imprime líneas vacías
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }
}