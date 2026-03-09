public class PalindromeCheckerApp1 {
    public static boolean isPalindrome(String input) {

        // Normalize string: remove spaces and convert to lowercase
        String normalized = input.replaceAll("\\s+", "").toLowerCase();

        int left = 0;
        int right = normalized.length() - 1;

        // Apply palindrome logic
        while (left < right) {
            if (normalized.charAt(left) != normalized.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {

        String str = "Madam Im Adam";

        if (isPalindrome(str)) {
            System.out.println("Palindrome (ignoring spaces and case)");
        } else {
            System.out.println("Not a palindrome");
        }
    }
}