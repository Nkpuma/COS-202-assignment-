public class StringPalindrome {

    static boolean isPalindrome(String text) {

        // Convert text to lowercase
        text = text.toLowerCase();

        // Remove spaces and punctuation
        text = text.replaceAll("[^a-z0-9]", "");

        int left = 0;
        int right = text.length() - 1;

        // Compare characters from both ends
        while (left < right) {

            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {

        String sentence = "A man, a plan, a canal: Panama";

        System.out.println("Sentence: " + sentence);

        if (isPalindrome(sentence)) {
            System.out.println("It is a palindrome.");
        } else {
            System.out.println("It is not a palindrome.");
        }
    }
}
