public class Salary {
    public static void main(String[] args) {
        double grossSalary = 250000;
        final double TAX_RATE = 0.10;
        double deduction = 15000;

        double tax = grossSalary * TAX_RATE;
        double netSalary = grossSalary - tax - deduction;

        System.out.println("Gross Salary: " + grossSalary);
        System.out.println("Tax: " + tax);
        System.out.println("Deduction: " + deduction);
        System.out.println("Net Salary: " + String.format("%.2f", netSalary));
    }
}