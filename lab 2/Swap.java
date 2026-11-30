public class Swap {
    public static void main(String[] args) {
        int first = 10;
        int second = 20;

        System.out.println("Before Swapping:");
        System.out.println("First: " + first);
        System.out.println("Second: " + second);

        int temp = first;
        first = second;
        second = temp;

        System.out.println("After Swapping:");
        System.out.println("First: " + first);
        System.out.println("Second: " + second);
    }
}