package DSA_Java;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class CharacterFrequencyCounter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Character Frequency Counter ===");

        System.out.print("Enter the string to analyze: ");
        String input = scanner.nextLine();

        boolean caseSensitive = getYesOrNoInput(scanner, "Enable case sensitivity? (yes/no): ");

        Map<Character, Integer> frequencies = countCharacterFrequency(input, caseSensitive);

        System.out.println("\n--- Character Frequencies ---");
        if (frequencies.isEmpty()) {
            System.out.println("(Empty string entered)");
        } else {
            System.out.printf("%-15s | %s\n", "Character", "Frequency");
            System.out.println("----------------------------");
            for (Map.Entry<Character, Integer> entry : frequencies.entrySet()) {
                char ch = entry.getKey();
                String displayChar;
                if (ch == ' ') {
                    displayChar = "[Space]";
                } else if (ch == '\t') {
                    displayChar = "[Tab]";
                } else {
                    displayChar = "'" + ch + "'";
                }
                System.out.printf("%-15s | %d\n", displayChar, entry.getValue());
            }
        }

        scanner.close();
    }

    /**
     * Counts character frequencies in a given string.
     * Uses a LinkedHashMap to preserve the first-occurrence order of characters.
     */
    public static Map<Character, Integer> countCharacterFrequency(String input, boolean caseSensitive) {
        Map<Character, Integer> freqMap = new LinkedHashMap<>();
        if (input == null || input.isEmpty()) {
            return freqMap;
        }

        if (!caseSensitive) {
            input = input.toLowerCase();
        }

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            freqMap.put(ch, freqMap.getOrDefault(ch, 0) + 1);
        }

        return freqMap;
    }

    private static boolean getYesOrNoInput(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("yes") || input.equals("y")) {
                return true;
            } else if (input.equals("no") || input.equals("n")) {
                return false;
            } else {
                System.out.println("Invalid input. Please enter 'yes' or 'no'.");
            }
        }
    }
}
