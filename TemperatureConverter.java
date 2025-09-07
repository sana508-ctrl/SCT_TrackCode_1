package task_1;

import java.util.Scanner;

public class TemperatureConverter {

    // Conversion methods
    public static double celsiusToFahrenheit(double c) {
        return (9.0 / 5.0) * c + 32;
    }

    public static double fahrenheitToCelsius(double f) {
        return (5.0 / 9.0) * (f - 32);
    }

    public static double celsiusToKelvin(double c) {
        return c + 273.15;
    }

    public static double kelvinToCelsius(double k) {
        return k - 273.15;
    }

    public static double fahrenheitToKelvin(double f) {
        return (5.0 / 9.0) * (f - 32) + 273.15;
    }

    public static double kelvinToFahrenheit(double k) {
        return (9.0 / 5.0) * (k - 273.15) + 32;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the temperature: ");
        double temp = scanner.nextDouble();

        System.out.print("Enter the current scale (C, F, K): ");
        char scale = scanner.next().toUpperCase().charAt(0);

        System.out.print("Enter the scale to convert to (C, F, K): ");
        char targetScale = scanner.next().toUpperCase().charAt(0);

        double result = 0.0;
        boolean validConversion = true;

        if (scale == targetScale) {
            System.out.println("Temperature is already in " + targetScale + ": " + temp);
            scanner.close();
            return;
        }

        switch (scale) {
            case 'C':
                if (targetScale == 'F') {
                    result = celsiusToFahrenheit(temp);
                } else if (targetScale == 'K') {
                    result = celsiusToKelvin(temp);
                } else {
                    validConversion = false;
                }
                break;

            case 'F':
                if (targetScale == 'C') {
                    result = fahrenheitToCelsius(temp);
                } else if (targetScale == 'K') {
                    result = fahrenheitToKelvin(temp);
                } else {
                    validConversion = false;
                }
                break;

            case 'K':
                if (targetScale == 'C') {
                    result = kelvinToCelsius(temp);
                } else if (targetScale == 'F') {
                    result = kelvinToFahrenheit(temp);
                } else {
                    validConversion = false;
                }
                break;

            default:
                validConversion = false;
        }

        if (validConversion) {
            System.out.printf("%.2f %c is %.2f %c\n", temp, scale, result, targetScale);
        } else {
            System.out.println("Invalid scale entered.");
        }

        scanner.close();
    }
}
