def generate_shaded_matrix(n: int, fill: str, border: str):
    matrix = []
    jagged = []

    for i in range(n):
        row = []
        shaded_row = []

        for j in range(n):
            if i == 0 or i == n - 1:
                row.append(border)
                shaded_row.append(border)
            elif (i <= j and i + j < n) or (i >= j and i + j >= n - 1):
                row.append(fill)
                shaded_row.append(fill)
            else:
                row.append(" ")

        if shaded_row:
            jagged.append(shaded_row)

        matrix.append(row)

    return matrix, jagged


def print_matrix(matrix):
    for row in matrix:
        print(" ".join(row))
