package DSA_Java;

import java.util.Scanner;

public class NumberAnalysisTool {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Number Analysis Tool ===");

        long number = getValidLong(scanner, "Enter an integer: ");

        boolean even = isEven(number);
        int digitSum = calculateDigitSum(number);
        
        System.out.println("\n--- Analysis Results ---");
        System.out.printf("Number:     %d\n", number);
        System.out.printf("Parity:     %s\n", even ? "Even" : "Odd");
        System.out.printf("Digit Sum:  %d\n", digitSum);
        
        try {
            long reversed = reverseNumber(number);
            System.out.printf("Reversed:   %d\n", reversed);
        } catch (ArithmeticException e) {
            System.out.println("Reversed:   Overflow (The reversed number exceeds long limits)");
        }

        scanner.close();
    }

    /**
     * Checks if the number is even.
     */
    public static boolean isEven(long number) {
        return number % 2 == 0;
    }

    /**
     * Calculates the sum of the digits of the number, ignoring its sign.
     */
    public static int calculateDigitSum(long number) {
        long temp = Math.abs(number);
        
        // Handle Long.MIN_VALUE specifically because Math.abs(Long.MIN_VALUE) overflows
        if (number == Long.MIN_VALUE) {
            // Long.MIN_VALUE is -9223372036854775808
            return 9 + 2 + 2 + 3 + 3 + 7 + 2 + 0 + 3 + 6 + 8 + 5 + 4 + 7 + 7 + 5 + 8 + 0 + 8;
        }

        int sum = 0;
        while (temp > 0) {
            sum += (int) (temp % 10);
            temp /= 10;
        }
        return sum;
    }

    /**
     * Reverses the digits of the number while keeping the sign.
     * Throws ArithmeticException if the reversed number overflows a 64-bit signed long.
     */
    public static long reverseNumber(long number) {
        if (number == Long.MIN_VALUE) {
            throw new ArithmeticException("Reversed value overflows long");
        }

        boolean negative = number < 0;
        long temp = Math.abs(number);
        long reversed = 0;

        while (temp > 0) {
            long digit = temp % 10;
            
            // Check for overflow before multiplying by 10 and adding digit
            if (reversed > (Long.MAX_VALUE - digit) / 10) {
                throw new ArithmeticException("Reversed value overflows long");
            }
            
            reversed = reversed * 10 + digit;
            temp /= 10;
        }

        return negative ? -reversed : reversed;
    }

    private static long getValidLong(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid 64-bit integer.");
            }
        }
    }
}
