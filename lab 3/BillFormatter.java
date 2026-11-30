import java.util.Scanner;

public class BillFormatter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] items = new String[3];
        double[] prices = new double[3];

        double total = 0;

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter item " + (i + 1) + ": ");
            items[i] = input.nextLine();

            System.out.print("Enter price: ");
            prices[i] = input.nextDouble();

            input.nextLine();

            total += prices[i];
        }

        System.out.println("\n========== BILL ==========");
        System.out.printf("%-20s %10s%n", "ITEM", "PRICE");
        System.out.println("------------------------------");

        for (int i = 0; i < 3; i++) {
            System.out.printf("%-20s %10.2f%n", items[i], prices[i]);
        }

        System.out.println("------------------------------");
        System.out.printf("%-20s %10.2f%n", "TOTAL", total);

        input.close();
    }
}