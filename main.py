# Точка входу в програму

from vehicles.car import Car

def main():
    car = Car("Toyota", 180, "Бензин")
    print(car.info())

if __name__ == "__main__":
    main()
