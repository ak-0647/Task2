# Task2
  import java.util.Scanner;

public class PalindromeChecker {

    // Step 1: Method to reverse the string
    public static String reverseString(String str) {
        String reversed = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }
        return reversed;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string to check: ");
        String original = scanner.nextLine();

        // String ko reverse kar rahe hain
        String reversed = reverseString(original);

        System.out.println("Original String: " + original);
        System.out.println("Reversed String: " + reversed);

        // Step 2 & 3: Compare and Print if it's a palindrome
        // equalsIgnoreCase se 'Madam' aur 'madam' dono sahi check honge
        if (original.equalsIgnoreCase(reversed)) {
            System.out.println("Result: The string is a PALINDROME!");
        } else {
            System.out.println("Result: The string is NOT a palindrome.");
        }

        scanner.close();
    }
}
