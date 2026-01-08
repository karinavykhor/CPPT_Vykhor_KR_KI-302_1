# Похідний клас "Автомобіль"

from vehicles.machine import Machine

class Car(Machine):
    def __init__(self, brand, max_speed, fuel_type):
        super().__init__(brand, max_speed)
        self.fuel_type = fuel_type

    def info(self):
        return super().info() + f", Тип пального: {self.fuel_type}"
