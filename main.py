from shaded_matrix import generate_shaded_matrix, print_matrix

def main():
    try:
        n = int(input("Введіть розмір квадратної матриці: "))
        fill = input("Введіть символ для заштрихованих областей: ")
        border = input("Введіть символ для першого і останнього рядка: ")

        if len(fill) != 1 or len(border) != 1:
            raise ValueError("Потрібно вводити рівно один символ")

        matrix, jagged = generate_shaded_matrix(n, fill, border)

        print("\nСформована матриця:")
        print_matrix(matrix)


    except Exception as e:
        print("Помилка:", e)

if __name__ == "__main__":
    main()
