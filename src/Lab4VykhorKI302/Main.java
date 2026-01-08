package Lab4VykhorKI302;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ExpressionCalculator calculator = new ExpressionCalculator();

        System.out.print("Введіть значення x: ");

        try {
            double x = scanner.nextDouble();

            try (FileWriter writer = new FileWriter("result_lab4.txt", true)) {

                try {
                    double y = calculator.calculate(x);
                    writer.write("x = " + x + ", y = " + y + "\n");
                    System.out.println("Результат: y = " + y);
                } catch (ArithmeticException e) {
                    writer.write("x = " + x + " — помилка: " + e.getMessage() + "\n");
                    System.out.println("Помилка обчислення: " + e.getMessage());
                }

            } catch (IOException e) {
                System.out.println("Помилка запису у файл: " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Некоректне введення даних");
        } finally {
            scanner.close();
        }
    }
}
