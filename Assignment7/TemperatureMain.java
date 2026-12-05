import java.util.Scanner;

interface TemperatureConverter {
    double convertTemperature(double celsius);
}

class CelsiusToFahrenheit implements TemperatureConverter {
    public double convertTemperature(double celsius) {
        return (celsius * 9.0 / 5.0) + 32;
    }
}

class CelsiusToKelvin implements TemperatureConverter {
    public double convertTemperature(double celsius) {
        return celsius + 273.15;
    }
}

public class TemperatureMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double celsius = sc.nextDouble();

        CelsiusToFahrenheit f = new CelsiusToFahrenheit();
        CelsiusToKelvin k = new CelsiusToKelvin();

        double fahrenheit = f.convertTemperature(celsius);
        double kelvin = k.convertTemperature(celsius);

        System.out.println("Temperature in Celsius: " + celsius);
        System.out.println("Temperature in Fahrenheit: " + fahrenheit);
        System.out.println("Temperature in Kelvin: " + kelvin);

        sc.close();
    }
}