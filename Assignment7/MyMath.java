package btech.arithmetic;

public class MyMath {

    public int add(int a, int b) {
        return a + b;
    }

    public int sub(int a, int b) {
        return a - b;
    }

    public int mul(int a, int b) {
        return a * b;
    }

    public double div(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException(
                "Division by zero is not possible."
            );
        }
        return (double) a / b;
    }

    public int mod(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException(
                "Modulus by zero is not possible."
            );
        }
        return a % b;
    }
}