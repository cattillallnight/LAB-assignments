/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s11;

/**
 * S11- Reverse a string. This class provides functionality to reverse a string
 *
 * @author QUYENTTTCE200993
 */
public class Reverse {

    /**
     * Reverses a string according to custom rules: - Reverses the order of
     * words (words separated by whitespace). - Reverses underscore-separated
     * segments within each word.
     *
     * @param str The original input string.
     * @return A string with reversed word order and reversed segments per word.
     */
    public String reversePreserveUnderscores(String str) {
        if (str == null || str.trim().isEmpty()) {
            return "";
        }

        // Split the input string into words, ignoring extra spaces
        String[] words = str.trim().split("\\s+");
        StringBuilder result = new StringBuilder();

        // Traverse the words in reverse order to reverse word positions
        for (int i = words.length - 1; i >= 0; i--) {
            if (result.length() > 0) {
                result.append(" ");
            }
            // Reverse the segments within the word
            result.append(reverseWordByUnderscore(words[i]));
        }

        return result.toString();
    }

    /**
     * Reverses the segments of a word that are separated by underscores. -
     * Underscores act as delimiters and their relative positions are preserved.
     *
     * @param word The input word.
     * @return The word with underscore-separated segments reversed.
     */
    private String reverseWordByUnderscore(String word) {
        // Split by underscores, keeping all segments including empty ones
        String[] parts = word.split("_", -1); // -1 keeps empty strings between/after underscores

        // Reverse the parts array
        int left = 0, right = parts.length - 1;
        while (left < right) {
            String temp = parts[left];
            parts[left] = parts[right];
            parts[right] = temp;
            left++;
            right--;
        }

        // Join the reversed parts with underscores
        return String.join("_", parts);
    }
}
// a__b_
// __a_   _bcd____
