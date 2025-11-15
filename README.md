# Sistema de Ecuaciones Lineales - Método de Cramer

Esta aplicación de consola en Java resuelve sistemas de ecuaciones lineales de 3x3 y 4x4 utilizando el **método de determinantes (Regla de Cramer)**.

## Características

- ✅ Menú interactivo para seleccionar el tipo de sistema
- ✅ Resolución de sistemas 3x3 y 4x4
- ✅ Muestra todo el procedimiento paso a paso
- ✅ Cálculo detallado de determinantes
- ✅ Verificación automática de resultados
- ✅ Interfaz amigable con formato visual

## Cómo usar

### 1. Compilar el programa
```bash
javac *.java
```

### 2. Ejecutar el programa
```bash
java SistemaEcuaciones
```

### 3. Seguir el menú interactivo

## Ejemplos de uso

### Ejemplo 1: Sistema 3x3
```
Sistema:
2x + 3y - z = 1
x - y + 2z = 4
3x + y + z = 2

Solución: x = 1, y = -1, z = 2
```

### Ejemplo 2: Sistema 4x4
```
Sistema:
x + 2y - z + w = 6
2x - y + z + 2w = 7
x + y + z + w = 4
3x + y - 2z + w = 3

Solución: x = 1, y = 2, z = -1, w = 2
```

## Estructura del proyecto

- `SistemaEcuaciones.java` - Clase principal con el menú
- `ResolverPorMetodoCramer.java` - Implementa la Regla de Cramer
- `Matriz.java` - Operaciones con matrices y determinantes

## Método utilizado

### Regla de Cramer
Para un sistema de ecuaciones lineales Ax = b, donde A es una matriz cuadrada:

- Si det(A) ≠ 0, el sistema tiene solución única
- La solución es: x_i = det(A_i) / det(A)
- A_i es la matriz A con la columna i reemplazada por el vector b

### Cálculo de determinantes
- **3x3**: Regla de Sarrus (diagonales)
- **4x4**: Expansión por cofactores

## Funcionalidades incluidas

1. **Entrada de datos**: Interfaz intuitiva para ingresar coeficientes
2. **Cálculo paso a paso**: Muestra todos los determinantes intermedios
3. **Visualización**: Formato matricial claro
4. **Verificación**: Comprueba que la solución es correcta
5. **Manejo de errores**: Detecta sistemas sin solución única

## Autor
Aplicación creada para resolver sistemas de ecuaciones lineales usando determinantes.