package Lab5VykhorKI302;

public class ExpressionCalculator {

    public double calculate(double x) {
        double sinX = Math.sin(x);
        if (sinX == 0) {
            throw new ArithmeticException("sin(x) = 0, ділення неможливе");
        }
        return (2 * x) / sinX;
    }
}
