package DSA_Java;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class ATMDenominationCalculator {

    // Standard ATM denominations (sorted from highest to lowest)
    private static final int[] DENOMINATIONS = {2000, 500, 200, 100, 50, 20, 10};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== ATM Cash Withdrawal Denomination Calculator ===");
        System.out.println("Available Denominations: 2000, 500, 200, 100, 50, 20, 10");

        int amount = getValidWithdrawalAmount(scanner);

        Map<Integer, Integer> dispensedNotes = calculateDenominations(amount);

        System.out.println("\n--- Dispensed Cash Details ---");
        System.out.printf("Total Amount Withdrawn: %d\n", amount);
        System.out.println("------------------------------");
        System.out.printf("%-15s | %s\n", "Denomination", "Count");
        System.out.println("------------------------------");
        
        int totalNotes = 0;
        for (Map.Entry<Integer, Integer> entry : dispensedNotes.entrySet()) {
            if (entry.getValue() > 0) {
                System.out.printf("%-15s | %d\n", "Rs. " + entry.getKey(), entry.getValue());
                totalNotes += entry.getValue();
            }
        }
        System.out.println("------------------------------");
        System.out.printf("Total Notes Dispensed: %d\n", totalNotes);

        scanner.close();
    }

    /**
     * Calculates the breakdown of denominations using the greedy approach.
     */
    public static Map<Integer, Integer> calculateDenominations(int amount) {
        Map<Integer, Integer> result = new LinkedHashMap<>();
        
        int tempAmount = amount;
        for (int note : DENOMINATIONS) {
            if (tempAmount >= note) {
                int count = tempAmount / note;
                result.put(note, count);
                tempAmount %= note;
            } else {
                result.put(note, 0);
            }
        }
        
        return result;
    }

    private static int getValidWithdrawalAmount(Scanner scanner) {
        int amount = 0;
        int minNote = DENOMINATIONS[DENOMINATIONS.length - 1]; // smallest note: 10
        
        while (true) {
            System.out.printf("Enter withdrawal amount (must be a multiple of %d): ", minNote);
            String input = scanner.nextLine().trim();
            try {
                amount = Integer.parseInt(input);
                if (amount <= 0) {
                    System.out.println("Withdrawal amount must be greater than zero.");
                } else if (amount % minNote != 0) {
                    System.out.printf("Amount cannot be dispensed. It must be a multiple of %d.\n", minNote);
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Please enter a valid positive integer.");
            }
        }
        return amount;
    }
}
