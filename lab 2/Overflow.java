public class Overflow {
    public static void main(String[] args) {
        int number = Integer.MAX_VALUE;

        System.out.println("Maximum Integer Value: " + number);
        System.out.println("Integer Overflow: " + (number + 1));

        long largeNumber = (long) Integer.MAX_VALUE + 1;

        System.out.println("Using Long: " + largeNumber);
    }
}
