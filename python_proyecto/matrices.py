import random

# 1. Declaración e inicialización de una matriz 2x3 con valores del 1 al 9
filas = 2
columnas = 3
matriz = [[random.randint(1, 9) for _ in range(columnas)] for _ in range(filas)]

# 2. Recorrido
# 2a. Imprimir la matriz en forma de tabla
print("--- Matriz 2x3 en forma de tabla ---")
for fila in matriz:
    for elemento in fila:
        print(f"{elemento:3}", end=" ")
    print()

# 2b. Recorrerla por columnas
print("\n--- Recorrido por columnas ---")
for col in range(columnas):
    print(f"Columna {col}: ", end="")
    for fila in range(filas):
        print(matriz[fila][col], end=" ")
    print()

# 3. Operaciones
# 3a. Sumar todos los elementos
suma_total = 0
for fila in matriz:
    for elemento in fila:
        suma_total += elemento
print(f"\nSuma de todos los elementos: {suma_total}")

# 3b. Intercambiar la primera fila con la última
matriz[0], matriz[-1] = matriz[-1], matriz[0]

print("\n--- Matriz después de intercambiar primera y última fila ---")
for fila in matriz:
    for elemento in fila:
        print(f"{elemento:3}", end=" ")
    print()