package org.shapes;

public class Triangle {
    double a, b, c;

    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double area() {
        double s = (a + b + c) / 2;
        double value = s * (s - a) * (s - b) * (s - c);

        if (a <= 0 || b <= 0 || c <= 0 ||
            a + b <= c || a + c <= b || b + c <= a) {
            return Double.NaN;
        }

        return Math.sqrt(value);
    }

    public double perimeter() {
        return a + b + c;
    }
}