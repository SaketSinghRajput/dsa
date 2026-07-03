package DSA_Java;

import java.util.Scanner;

public class RightAngledStarTriangle {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Right-Angled Star Triangle Generator ===");

        int height = getValidHeight(scanner);

        System.out.println("\nGenerating Star Triangle:\n");
        printTriangle(height);

        scanner.close();
    }

    /**
     * Prints a right-angled star triangle of a given height.
     */
    public static void printTriangle(int height) {
        if (height <= 0) {
            System.out.println("Height must be positive.");
            return;
        }

        // Use StringBuilder for efficient string concatenation/building
        for (int i = 1; i <= height; i++) {
            StringBuilder row = new StringBuilder();
            for (int j = 1; j <= i; j++) {
                row.append("* ");
            }
            System.out.println(row.toString());
        }
    }

    private static int getValidHeight(Scanner scanner) {
        int height = 0;
        while (true) {
            System.out.print("Enter triangle height (positive integer, max 50 for formatting): ");
            String input = scanner.nextLine().trim();
            try {
                height = Integer.parseInt(input);
                if (height <= 0) {
                    System.out.println("Height must be greater than zero.");
                } else if (height > 50) {
                    // Capped to 50 to avoid cluttering standard terminal outputs too much
                    System.out.println("Height is too large for clear console printing. Please enter a height <= 50.");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid height. Please enter a valid positive integer.");
            }
        }
        return height;
    }
}
