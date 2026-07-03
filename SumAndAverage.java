package DSA_Java;

import java.util.Scanner;

public class SumAndAverage {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Sum & Average of First N Natural Numbers ===");

        int n = getValidPositiveInt(scanner, "Enter a positive integer N: ");

        long sum = calculateSum(n);
        double average = calculateAverage(n);

        System.out.println("\n--- Results ---");
        System.out.printf("For the first %d natural numbers:\n", n);
        System.out.printf("Sum:     %d\n", sum);
        System.out.printf("Average: %.2f\n", average);

        scanner.close();
    }

    /**
     * Calculates the sum of first N natural numbers.
     * Uses formula: N * (N + 1) / 2 using long to prevent integer overflow.
     */
    public static long calculateSum(int n) {
        if (n <= 0) {
            return 0;
        }
        return (long) n * (n + 1) / 2;
    }

    /**
     * Calculates the average of first N natural numbers.
     * Uses formula: (N + 1) / 2.0.
     */
    public static double calculateAverage(int n) {
        if (n <= 0) {
            return 0.0;
        }
        return (n + 1) / 2.0;
    }

    private static int getValidPositiveInt(Scanner scanner, String prompt) {
        int value = -1;
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                value = Integer.parseInt(input);
                if (value > 0) {
                    break;
                } else {
                    System.out.println("Value must be a positive integer (greater than 0). Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid positive integer.");
            }
        }
        return value;
    }
}
