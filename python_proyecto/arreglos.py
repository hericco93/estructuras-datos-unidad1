import random

# 1. Declaración y creación de un arreglo (lista) de 10 enteros aleatorios
arreglo = [random.randint(1, 50) for _ in range(10)]
print("Arreglo inicial:", arreglo)

# 2. Recorrido e impresión
print("\n--- Recorrido con for clásico (por índice) ---")
for i in range(len(arreglo)):
    print(f"Índice {i}: {arreglo[i]}")

print("\n--- Recorrido con for-each (por elemento) ---")
for elemento in arreglo:
    print(elemento, end=" ")
print()

# 3. Modificación
# 3a. Cambiar todos los valores impares por cero
for i in range(len(arreglo)):
    if arreglo[i] % 2 != 0:
        arreglo[i] = 0
print("\nDespués de cambiar impares por 0:", arreglo)

# 3b. Multiplicar todos los valores por su índice
for i in range(len(arreglo)):
    arreglo[i] = arreglo[i] * i
print("Después de multiplicar cada valor por su índice:", arreglo)

# 4. Búsqueda lineal
def busqueda_lineal(lista, objetivo):
    for i in range(len(lista)):
        if lista[i] == objetivo:
            return i
    return -1

valor_a_buscar = int(input("\nIngrese un número entero para buscar en el arreglo: "))
posicion = busqueda_lineal(arreglo, valor_a_buscar)

if posicion != -1:
    print(f"El valor {valor_a_buscar} fue encontrado en el índice {posicion}.")
else:
    print(f"El valor {valor_a_buscar} no se encuentra en el arreglo.")