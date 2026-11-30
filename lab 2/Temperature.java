public class Temperature {
    public static void main(String[] args) {
        double celsius = 36.6;

        double fahrenheit = celsius * 9.0 / 5 + 32;

        System.out.println("Temperature in Celsius: " + celsius);
        System.out.println("Temperature in Fahrenheit: " + fahrenheit);

        // Using integer division
        double wrongFahrenheit = celsius * (9 / 5) + 32;

        System.out.println("Using 9/5: " + wrongFahrenheit);
    }
}