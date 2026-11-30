import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String username = "admin";
        String password = "12345";

        System.out.print("Enter username: ");
        String enteredUsername = input.nextLine();

        System.out.print("Enter password: ");
        String enteredPassword = input.nextLine();

        if (username.equals(enteredUsername) &&
            password.equals(enteredPassword)) {

            System.out.println("Access granted");

        } else {
            System.out.println("Access denied");
        }

        input.close();
    }
}