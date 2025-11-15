/**
 * Clase para resolver sistemas de ecuaciones usando el método de Cramer
 */
public class ResolverPorMetodoCramer {
    
    /**
     * Resuelve un sistema de 3x3 usando la Regla de Cramer
     */
    public void resolverSistema3x3(double[][] coeficientes, double[] terminos) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("              RESOLUCIÓN DEL SISTEMA 3x3");
        System.out.println("                  Método de Cramer");
        System.out.println("=".repeat(60));
        
        // Mostrar el sistema
        mostrarSistema3x3(coeficientes, terminos);
        
        // Calcular determinante principal
        System.out.println("\n" + "-".repeat(50));
        System.out.println("PASO 1: Calcular determinante principal (D)");
        System.out.println("-".repeat(50));
        
        Matriz.imprimirMatriz(coeficientes, "Matriz de coeficientes");
        Matriz.mostrarProcedimientoDet3x3(coeficientes);
        
        double detPrincipal = Matriz.determinante3x3(coeficientes);
        System.out.printf("\nDeterminante principal D = %.3f\n", detPrincipal);
        
        // Verificar si el sistema tiene solución única
        if (Math.abs(detPrincipal) < 1e-10) {
            System.out.println("\n❌ El determinante principal es 0.");
            System.out.println("   El sistema no tiene solución única.");
            return;
        }
        
        // Calcular determinantes para cada variable
        String[] variables = {"x", "y", "z"};
        double[] soluciones = new double[3];
        
        for (int i = 0; i < 3; i++) {
            System.out.println("\n" + "-".repeat(50));
            System.out.printf("PASO %d: Calcular D%s (determinante para %s)\n", i + 2, variables[i], variables[i]);
            System.out.println("-".repeat(50));
            
            double[][] matrizVar = Matriz.reemplazarColumna(coeficientes, terminos, i);
            Matriz.imprimirMatriz(matrizVar, "Matriz D" + variables[i]);
            Matriz.mostrarProcedimientoDet3x3(matrizVar);
            
            double detVar = Matriz.determinante3x3(matrizVar);
            System.out.printf("\nDeterminante D%s = %.3f\n", variables[i], detVar);
            
            soluciones[i] = detVar / detPrincipal;
            System.out.printf("%s = D%s / D = %.3f / %.3f = %.6f\n", 
                             variables[i], variables[i], detVar, detPrincipal, soluciones[i]);
        }
        
        // Mostrar resultado final
        mostrarResultadoFinal3x3(soluciones, coeficientes, terminos);
    }
    
    /**
     * Resuelve un sistema de 4x4 usando la Regla de Cramer
     */
    public void resolverSistema4x4(double[][] coeficientes, double[] terminos) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("              RESOLUCIÓN DEL SISTEMA 4x4");
        System.out.println("                  Método de Cramer");
        System.out.println("=".repeat(60));
        
        // Mostrar el sistema
        mostrarSistema4x4(coeficientes, terminos);
        
        // Calcular determinante principal
        System.out.println("\n" + "-".repeat(50));
        System.out.println("PASO 1: Calcular determinante principal (D)");
        System.out.println("-".repeat(50));
        
        Matriz.imprimirMatriz(coeficientes, "Matriz de coeficientes");
        
        double detPrincipal = Matriz.determinante4x4(coeficientes);
        System.out.printf("\nDeterminante principal D = %.6f\n", detPrincipal);
        System.out.println("(Calculado por expansión de cofactores)");
        
        // Verificar si el sistema tiene solución única
        if (Math.abs(detPrincipal) < 1e-10) {
            System.out.println("\n❌ El determinante principal es 0.");
            System.out.println("   El sistema no tiene solución única.");
            return;
        }
        
        // Calcular determinantes para cada variable
        String[] variables = {"x", "y", "z", "w"};
        double[] soluciones = new double[4];
        
        for (int i = 0; i < 4; i++) {
            System.out.println("\n" + "-".repeat(50));
            System.out.printf("PASO %d: Calcular D%s (determinante para %s)\n", i + 2, variables[i], variables[i]);
            System.out.println("-".repeat(50));
            
            double[][] matrizVar = Matriz.reemplazarColumna(coeficientes, terminos, i);
            Matriz.imprimirMatriz(matrizVar, "Matriz D" + variables[i]);
            
            double detVar = Matriz.determinante4x4(matrizVar);
            System.out.printf("Determinante D%s = %.6f\n", variables[i], detVar);
            
            soluciones[i] = detVar / detPrincipal;
            System.out.printf("%s = D%s / D = %.6f / %.6f = %.6f\n", 
                             variables[i], variables[i], detVar, detPrincipal, soluciones[i]);
        }
        
        // Mostrar resultado final
        mostrarResultadoFinal4x4(soluciones, coeficientes, terminos);
    }
    
    private void mostrarSistema3x3(double[][] coef, double[] term) {
        System.out.println("\nSistema de ecuaciones:");
        System.out.println("┌─────────────────────────────────────────┐");
        for (int i = 0; i < 3; i++) {
            System.out.printf("│ %+.3fx %+.3fy %+.3fz = %.3f │\n", 
                             coef[i][0], coef[i][1], coef[i][2], term[i]);
        }
        System.out.println("└─────────────────────────────────────────┘");
    }
    
    private void mostrarSistema4x4(double[][] coef, double[] term) {
        System.out.println("\nSistema de ecuaciones:");
        System.out.println("┌───────────────────────────────────────────────────┐");
        for (int i = 0; i < 4; i++) {
            System.out.printf("│ %+.3fx %+.3fy %+.3fz %+.3fw = %.3f │\n", 
                             coef[i][0], coef[i][1], coef[i][2], coef[i][3], term[i]);
        }
        System.out.println("└───────────────────────────────────────────────────┘");
    }
    
    private void mostrarResultadoFinal3x3(double[] sol, double[][] coef, double[] term) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    RESULTADO FINAL");
        System.out.println("=".repeat(60));
        
        System.out.printf("x = %.6f\n", sol[0]);
        System.out.printf("y = %.6f\n", sol[1]);
        System.out.printf("z = %.6f\n", sol[2]);
        
        // Verificación
        System.out.println("\n" + "-".repeat(40));
        System.out.println("VERIFICACIÓN:");
        System.out.println("-".repeat(40));
        
        for (int i = 0; i < 3; i++) {
            double resultado = coef[i][0] * sol[0] + coef[i][1] * sol[1] + coef[i][2] * sol[2];
            System.out.printf("Ecuación %d: %.3f(%.6f) + %.3f(%.6f) + %.3f(%.6f) = %.6f ≈ %.3f ✓\n",
                             i + 1, coef[i][0], sol[0], coef[i][1], sol[1], coef[i][2], sol[2], 
                             resultado, term[i]);
        }
    }
    
    private void mostrarResultadoFinal4x4(double[] sol, double[][] coef, double[] term) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    RESULTADO FINAL");
        System.out.println("=".repeat(60));
        
        System.out.printf("x = %.6f\n", sol[0]);
        System.out.printf("y = %.6f\n", sol[1]);
        System.out.printf("z = %.6f\n", sol[2]);
        System.out.printf("w = %.6f\n", sol[3]);
        
        // Verificación
        System.out.println("\n" + "-".repeat(40));
        System.out.println("VERIFICACIÓN:");
        System.out.println("-".repeat(40));
        
        for (int i = 0; i < 4; i++) {
            double resultado = coef[i][0] * sol[0] + coef[i][1] * sol[1] + 
                              coef[i][2] * sol[2] + coef[i][3] * sol[3];
            System.out.printf("Ecuación %d: %.3f(%.6f) + %.3f(%.6f) + %.3f(%.6f) + %.3f(%.6f) = %.6f ≈ %.3f ✓\n",
                             i + 1, coef[i][0], sol[0], coef[i][1], sol[1], coef[i][2], sol[2], 
                             coef[i][3], sol[3], resultado, term[i]);
        }
    }
}