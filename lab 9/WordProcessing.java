import java.util.Scanner;

public class WordProcessing {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = input.nextLine().trim();

        if (sentence.isEmpty()) {
            System.out.println("Number of words: 0");
            System.out.println("No longest word.");
            input.close();
            return;
        }

        // Split sentence into words
        String[] words = sentence.split("\\s+");

        String longest = words[0];

        // Find longest word
        for (int i = 0; i < words.length; i++) {

            if (words[i].length() > longest.length()) {
                longest = words[i];
            }
        }

        System.out.println("Number of words: " + words.length);

        System.out.println("Longest word: " + longest);

        System.out.println("\nEach word:");

        for (int i = 0; i < words.length; i++) {
            System.out.println(words[i]);
        }

        input.close();
    }
}