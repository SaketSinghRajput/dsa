package DSA_Java;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrimeNumbersInRange {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Prime Numbers in a Range ===");

        int start = getValidIntInput(scanner, "Enter lower bound of range: ");
        int end = getValidIntInput(scanner, "Enter upper bound of range: ");

        // Normalize range if user inputs them backwards
        if (start > end) {
            System.out.printf("Lower bound is greater than upper bound. Swapping bounds: [%d, %d] -> [%d, %d]\n", start, end, end, start);
            int temp = start;
            start = end;
            end = temp;
        }

        System.out.printf("\nFinding prime numbers between %d and %d...\n", start, end);
        List<Integer> primes = findPrimesInRange(start, end);

        System.out.println("\n--- Results ---");
        System.out.printf("Total prime numbers found: %d\n", primes.size());
        
        if (!primes.isEmpty()) {
            System.out.print("Primes: ");
            if (primes.size() <= 100) {
                System.out.println(primes);
            } else {
                // To avoid flooding the console for very large ranges, show first 100
                System.out.println(primes.subList(0, 100) + " ... (showing first 100 primes)");
            }
        } else {
            System.out.println("No prime numbers found in the given range.");
        }

        scanner.close();
    }

    /**
     * Checks if a given integer is a prime number.
     */
    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        if (num == 2 || num == 3) {
            return true;
        }
        if (num % 2 == 0 || num % 3 == 0) {
            return false;
        }
        
        // Optimize prime check using 6k +/- 1 rule
        for (int i = 5; i * i <= num; i += 6) {
            if (num % i == 0 || num % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Collects all prime numbers in the range [start, end] inclusive.
     */
    public static List<Integer> findPrimesInRange(int start, int end) {
        List<Integer> primes = new ArrayList<>();
        // Primes are always positive integers > 1
        int actualStart = Math.max(2, start);
        for (int i = actualStart; i <= end; i++) {
            if (isPrime(i)) {
                primes.add(i);
            }
        }
        return primes;
    }

    private static int getValidIntInput(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }
}
