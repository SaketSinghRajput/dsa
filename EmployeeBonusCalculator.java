package DSA_Java;

import java.util.Scanner;

public class EmployeeBonusCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Employee Bonus Calculator ===");

        double salary = getValidDoubleInput(scanner, "Enter base salary: ", 0.0);
        int yearsOfService = getValidIntInput(scanner, "Enter years of service: ", 0);
        
        String rating = "";
        boolean validRating = false;
        while (!validRating) {
            System.out.print("Enter performance rating (Excellent, Good, Average, Poor): ");
            rating = scanner.nextLine().trim();
            if (rating.equalsIgnoreCase("Excellent") || 
                rating.equalsIgnoreCase("Good") || 
                rating.equalsIgnoreCase("Average") || 
                rating.equalsIgnoreCase("Poor")) {
                validRating = true;
            } else {
                System.out.println("Invalid rating. Please enter one of: Excellent, Good, Average, Poor.");
            }
        }

        double bonusPercentage = 0.0;
        switch (rating.toLowerCase()) {
            case "excellent":
                bonusPercentage = 0.20; // 20%
                break;
            case "good":
                bonusPercentage = 0.15; // 15%
                break;
            case "average":
                bonusPercentage = 0.10; // 10%
                break;
            case "poor":
                bonusPercentage = 0.00; // 0%
                break;
        }

        // Additional loyalty bonus for years of service
        double loyaltyBonus = 0.0;
        if (yearsOfService >= 10) {
            loyaltyBonus = 0.05 * salary; // Additional 5% for 10+ years
        } else if (yearsOfService >= 5) {
            loyaltyBonus = 0.02 * salary; // Additional 2% for 5-9 years
        }

        double performanceBonus = salary * bonusPercentage;
        double totalBonus = performanceBonus + loyaltyBonus;

        System.out.println("\n--- Bonus Details ---");
        System.out.printf("Base Salary:         $%,.2f\n", salary);
        System.out.printf("Years of Service:    %d year(s)\n", yearsOfService);
        System.out.printf("Performance Rating:  %s\n", rating);
        System.out.printf("Performance Bonus:   $%,.2f (%.0f%%)\n", performanceBonus, bonusPercentage * 100);
        System.out.printf("Loyalty Bonus:       $%,.2f\n", loyaltyBonus);
        System.out.printf("Total Bonus:         $%,.2f\n", totalBonus);
        System.out.printf("Total Compensation:  $%,.2f\n", salary + totalBonus);

        scanner.close();
    }

    private static double getValidDoubleInput(Scanner scanner, String prompt, double minValue) {
        double value = -1;
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                value = Double.parseDouble(input);
                if (value >= minValue) {
                    break;
                } else {
                    System.out.printf("Value must be at least %.2f. Try again.\n", minValue);
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid numeric format. Please enter a valid decimal number.");
            }
        }
        return value;
    }

    private static int getValidIntInput(Scanner scanner, String prompt, int minValue) {
        int value = -1;
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                value = Integer.parseInt(input);
                if (value >= minValue) {
                    break;
                } else {
                    System.out.printf("Value must be at least %d. Try again.\n", minValue);
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer format. Please enter a valid whole number.");
            }
        }
        return value;
    }
}
