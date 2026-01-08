package Lab5VykhorKI302;

import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ExpressionCalculator calculator = new ExpressionCalculator();
        ResultIO io = new ResultIO();

        System.out.print("Введіть значення x: ");

        try {
            double x = scanner.nextDouble();
            double y = calculator.calculate(x);

            io.writeText("result.txt", x, y);
            io.writeBinary("result.bin", x, y);

            io.readText("result.txt");
            io.readBinary("result.bin");

        } catch (ArithmeticException e) {
            System.out.println("Помилка обчислення: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Помилка роботи з файлом: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
