interface Calculator {
    double add(double a, double b);
    double sub(double a, double b);
    double mul(double a, double b);
    double div(double a, double b);
}
class DemoCalculator implements Calculator {

    public double add(double a, double b) {
        return a + b;
    }

    public double sub(double a, double b) {
        return a - b;
    }

    public double mul(double a, double b) {
        return a * b;
    }

    public double div(double a, double b) {
        if (b == 0) {
            System.out.println("Division by zero is not possible.");
            return 0;
        }
        return a / b;
    }
}
import java.util.Scanner;

public class CalculatorMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Calculator c = new DemoCalculator();

        System.out.print("Enter two numbers: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();

        System.out.println("Addition = " + c.add(a, b));
        System.out.println("Subtraction = " + c.sub(a, b));
        System.out.println("Multiplication = " + c.mul(a, b));
        System.out.println("Division = " + c.div(a, b));

        sc.close();
    }
}