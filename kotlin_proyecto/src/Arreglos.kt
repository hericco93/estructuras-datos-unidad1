import kotlin.random.Random

fun main() {
    // 1. Declaración y creación de un arreglo de 10 enteros aleatorios
    val arreglo = IntArray(10) { Random.nextInt(1, 51) }
    println("Arreglo inicial: ${arreglo.contentToString()}")

    // 2. Recorrido e impresión
    println("\n--- Recorrido con for clásico (por índice) ---")
    for (i in arreglo.indices) {
        println("Índice $i: ${arreglo[i]}")
    }

    println("\n--- Recorrido con for-each ---")
    for (elemento in arreglo) {
        print("$elemento ")
    }
    println()

    // 3. Modificación
    // 3a. Cambiar todos los valores impares por cero
    for (i in arreglo.indices) {
        if (arreglo[i] % 2 != 0) {
            arreglo[i] = 0
        }
    }
    println("\nDespués de cambiar impares por 0: ${arreglo.contentToString()}")

    // 3b. Multiplicar todos los valores por su índice
    for (i in arreglo.indices) {
        arreglo[i] = arreglo[i] * i
    }
    println("Después de multiplicar cada valor por su índice: ${arreglo.contentToString()}")

    // 4. Búsqueda lineal
    print("\nIngrese un número entero para buscar en el arreglo: ")
    val objetivo = readln().toIntOrNull()

    if (objetivo != null) {
        val posicion = busquedaLineal(arreglo, objetivo)
        if (posicion != -1) {
            println("El valor $objetivo fue encontrado en el índice $posicion.")
        } else {
            println("El valor $objetivo no se encuentra en el arreglo.")
        }
    } else {
        println("Entrada inválida.")
    }
}

fun busquedaLineal(arr: IntArray, objetivo: Int): Int {
    for (i in arr.indices) {
        if (arr[i] == objetivo) {
            return i
        }
    }
    return -1
}
