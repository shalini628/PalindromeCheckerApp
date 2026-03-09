import java.util.Stack;
import java.util.Scanner;

public class PalindromeCheckerApp1 {

    // Encapsulated data
    private String text;

    // Constructor
    public PalindromeCheckerApp1(String text) {
        this.text = text;
    }

    // Method to check palindrome
    public boolean checkPalindrome() {

        Stack<Character> stack = new Stack<>();

        // Push characters into stack
        for (int i = 0; i < text.length(); i++) {
            stack.push(text.charAt(i));
        }

        // Create reversed string using stack
        String reversed = "";

        while (!stack.isEmpty()) {
            reversed = reversed + stack.pop();
        }

        // Compare original and reversed
        return text.equalsIgnoreCase(reversed);
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a word: ");
        String input = sc.nextLine();

        // Create object of the class
        PalindromeCheckerApp1 obj = new PalindromeCheckerApp1(input);

        // Call the palindrome method
        if (obj.checkPalindrome()) {
            System.out.println("It is a Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }

        sc.close();
    }
}