public class TemperatureMethods {

    // Convert Celsius to Fahrenheit
    static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    // Convert Fahrenheit to Celsius
    static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    public static void main(String[] args) {

        System.out.println("Celsius\tFahrenheit");
        System.out.println("-------------------");

        for (int celsius = 0; celsius <= 100; celsius += 10) {

            double fahrenheit = celsiusToFahrenheit(celsius);

            System.out.println(celsius + "\t" + fahrenheit);
        }

        System.out.println();

        double result = fahrenheitToCelsius(98.6);

        System.out.println("98.6 Fahrenheit in Celsius = " + result);
    }
}