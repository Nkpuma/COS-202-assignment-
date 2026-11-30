import java.util.Scanner;

public class EmailValidation {

    static boolean isValidEmail(String email) {

        // Check for spaces
        if (email.contains(" ")) {
            return false;
        }

        // Find the position of @
        int atPosition = email.indexOf('@');

        // Check that there is exactly one @
        if (atPosition == -1 ||
            atPosition != email.lastIndexOf('@')) {

            return false;
        }

        // Check that @ is not the first or last character
        if (atPosition == 0 || atPosition == email.length() - 1) {
            return false;
        }

        // Check that there is a dot after @
        int dotPosition = email.indexOf('.', atPosition + 1);

        if (dotPosition == -1) {
            return false;
        }

        // Ensure dot is not the last character
        if (dotPosition == email.length() - 1) {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter email address: ");
        String email = input.nextLine();

        if (isValidEmail(email)) {
            System.out.println("Valid email address.");
        } else {
            System.out.println("Invalid email address.");
        }

        input.close();
    }
}