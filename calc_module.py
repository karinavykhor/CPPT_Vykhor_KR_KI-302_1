import math
import struct

def calculate_y(x):
    s = math.sin(x)
    if s == 0:
        raise ValueError("Помилка: sin(x) = 0 — ділення неможливе.")
    return 2 * x / s

def write_text(filename, x_values, y_values):
    with open(filename, "w", encoding="utf-8") as f:
        for x, y in zip(x_values, y_values):
            f.write(f"{x} {y}\n")

def write_binary(filename, x_values, y_values):
    with open(filename, "wb") as f:
        for x, y in zip(x_values, y_values):
            f.write(struct.pack("dd", x, y))
