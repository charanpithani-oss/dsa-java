class Solution {
    // Function to convert a string to a integer
    public int myAtoi(String input) {
        int i = 0;
        int n = input.length();

        // long has room for one more digit before the limit check.
        long result = 0;

        // Skip only leading spaces.
        // Checking i < n also handles empty strings and strings of spaces.
        while (i < n && input.charAt(i) == ' ') {
            i++;
        }

        // Read at most one sign. Without a sign, keep the number positive.
        int sign = 1;
        if (i < n && (input.charAt(i) == '+' || input.charAt(i) == '-')) {
            if (input.charAt(i) == '-') {
                sign = -1;
            }
            i++;
        }

        // Stop at the end or the first character outside '0' to '9'.
        while (i < n && input.charAt(i) >= '0'
                     && input.charAt(i) <= '9') {
            // Subtracting '0' turns a digit character into its number.
            int digit = input.charAt(i) - '0';

            // Move the existing digits one place left, then add this digit.
            result = result * 10 + digit;
            i++;

            // Check after every digit and return a limit immediately.
            // This prevents a long input from building a huge number.
            long signedValue = sign * result;
            if (signedValue >= Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            if (signedValue <= Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
        }

        // The checks above ensure the answer fits in int.
        // If no digits were read, result is still zero.
        return (int) (sign * result);
    }
}

// Driver code
public class Main {
    public static void main(String[] args) {
        String input = " -12345";
        Solution solution = new Solution();

        System.out.println(solution.myAtoi(input));
    }
}