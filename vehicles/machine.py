# Базовий клас "Машина"

class Machine:
    def __init__(self, brand, max_speed):
        self.brand = brand
        self.max_speed = max_speed

    def info(self):
        return f"Марка: {self.brand}, Макс. швидкість: {self.max_speed} км/год"
