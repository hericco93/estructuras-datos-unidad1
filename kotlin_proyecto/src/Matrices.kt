import kotlin.random.Random

fun main() {
    val filas = 2
    val columnas = 3

    // 1. Declaración e inicialización de una matriz 2x3 con valores del 1 al 9
    val matriz = Array(filas) { IntArray(columnas) { Random.nextInt(1, 10) } }

    // 2. Recorrido
    // 2a. Imprimir la matriz en forma de tabla
    println("--- Matriz 2x3 en forma de tabla ---")
    imprimirMatriz(matriz)

    // 2b. Recorrerla por columnas
    println("\n--- Recorrido por columnas ---")
    for (col in 0 until columnas) {
        print("Columna $col: ")
        for (fila in 0 until filas) {
            print("${matriz[fila][col]} ")
        }
        println()
    }

    // 3. Operaciones
    // 3a. Sumar todos los elementos
    var sumaTotal = 0
    for (fila in matriz) {
        for (elemento in fila) {
            sumaTotal += elemento
        }
    }
    println("\nSuma de todos los elementos: $sumaTotal")

    // 3b. Intercambiar la primera fila con la última
    val temporal = matriz[0]
    matriz[0] = matriz[filas - 1]
    matriz[filas - 1] = temporal

    println("\n--- Matriz después de intercambiar primera y última fila ---")
    imprimirMatriz(matriz)
}

fun imprimirMatriz(matriz: Array<IntArray>) {
    for (fila in matriz) {
        for (elemento in fila) {
            print(String.format("%3d ", elemento))
        }
        println()
    }
}
