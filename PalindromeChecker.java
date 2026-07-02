import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a word or phrase: ");
        String input = sc.nextLine();

        // Remove spaces and punctuation, convert to lowercase
        String cleaned = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        String reversed = "";

        // Reverse the string
        for (int i = cleaned.length() - 1; i >= 0; i--) {
            reversed += cleaned.charAt(i);
        }

        // Check if palindrome
        if (cleaned.equals(reversed)) {
            System.out.println("The given input is a Palindrome.");
        } else {
            System.out.println("The given input is NOT a Palindrome.");
        }

        sc.close();
    }
}