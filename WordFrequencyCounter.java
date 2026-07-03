package DSA_Java;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class WordFrequencyCounter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Word Frequency Counter ===");
        System.out.println("Enter a paragraph of text (press Enter to analyze):");

        String input = scanner.nextLine();

        Map<String, Integer> wordCounts = countWordFrequencies(input);

        System.out.println("\n--- Word Frequency Analysis ---");
        if (wordCounts.isEmpty()) {
            System.out.println("(No words found)");
        } else {
            System.out.printf("%-20s | %s\n", "Word", "Frequency");
            System.out.println("--------------------------------");
            for (Map.Entry<String, Integer> entry : wordCounts.entrySet()) {
                System.out.printf("%-20s | %d\n", entry.getKey(), entry.getValue());
            }
        }

        scanner.close();
    }

    /**
     * Cleans the input text, splits it into words, and counts their frequencies.
     * Returns a TreeMap to keep the output sorted alphabetically.
     */
    public static Map<String, Integer> countWordFrequencies(String text) {
        Map<String, Integer> wordCounts = new TreeMap<>();
        if (text == null || text.trim().isEmpty()) {
            return wordCounts;
        }

        // Split by whitespace
        String[] rawTokens = text.split("\\s+");

        for (String token : rawTokens) {
            // Remove punctuation but keep letters, numbers, and hyphens/apostrophes within words
            String cleaned = token.toLowerCase()
                                   .replaceAll("^[^a-zA-Z0-9]+|[^a-zA-Z0-9]+$", "") // strip leading/trailing punctuation
                                   .replaceAll("[^a-zA-Z0-9'-]", "");               // remove non-word chars except hyphen and apostrophe

            if (!cleaned.isEmpty()) {
                wordCounts.put(cleaned, wordCounts.getOrDefault(cleaned, 0) + 1);
            }
        }

        return wordCounts;
    }
}
