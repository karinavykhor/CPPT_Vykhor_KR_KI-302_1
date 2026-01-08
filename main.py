from calc_module import calculate_y, write_text, write_binary

def main():
    x_values = [0.5, 1.0, 1.5, 2.0]
    y_values = []

    for x in x_values:
        try:
            y = calculate_y(x)
            y_values.append(y)
        except ValueError as e:
            print(e)
            y_values.append(None)

    write_text("result.txt", x_values, y_values)
    write_binary("result.bin", x_values, y_values)

    print("Програма завершила роботу.")

if __name__ == "__main__":
    main()
