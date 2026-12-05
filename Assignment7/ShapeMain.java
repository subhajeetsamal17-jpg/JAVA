import java.util.Scanner;
import org.shapes.Square;
import org.shapes.Triangle;
import org.shapes.Circle;

public class ShapeMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Square");
        System.out.println("2. Triangle");
        System.out.println("3. Circle");
        System.out.print("Choose a shape: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter side: ");
                double side = sc.nextDouble();

                if (side <= 0) {
                    System.out.println("Side must be positive.");
                    break;
                }

                Square s = new Square(side);
                System.out.println("Area = " + s.area());
                System.out.println("Perimeter = " + s.perimeter());
                break;

            case 2:
                System.out.print("Enter three sides: ");
                double a = sc.nextDouble();
                double b = sc.nextDouble();
                double c = sc.nextDouble();

                Triangle t = new Triangle(a, b, c);

                if (Double.isNaN(t.area())) {
                    System.out.println("Invalid triangle sides.");
                } else {
                    System.out.println("Area = " + t.area());
                    System.out.println("Perimeter = " + t.perimeter());
                }
                break;

            case 3:
                System.out.print("Enter radius: ");
                double r = sc.nextDouble();

                if (r <= 0) {
                    System.out.println("Radius must be positive.");
                    break;
                }

                Circle circle = new Circle(r);
                System.out.printf("Area = %.2f%n", circle.area());
                System.out.printf("Perimeter = %.2f%n",
                                  circle.perimeter());
                break;

            default:
                System.out.println("Invalid choice.");
        }

        sc.close();
    }
}b    c        