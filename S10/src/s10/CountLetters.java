/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s10;

/**
 * S10 - Count the number of the appearance of letters in a string.
 *
 * @author QUYENTTTCE200993
 */
public class CountLetters {

    private final int[] letterCount = new int[26];
    private final String input;

    /**
     * Whether the input test method is valid or not.
     *
     * @param input Input input chain to check.
     * @throws Exception if input contains invalid characters or hollow string.
     */
    public CountLetters(String input) throws Exception {
        if (input == null || input.isEmpty()) {
            throw new Exception("Input is null or blank (even spaces).");
        }

        if (!isValidInput(input)) {
            throw new Exception("Error: Only letters, digits, spaces (between words), and underscores are allowed (no double spaces).");
        }

        this.input = input;
    }

    /**
     * Validates the string.
     *
     * @param s input string
     * @return true if valid; false otherwise
     */
    private boolean isValidInput(String s) {
        return s.matches("[a-zA-Z0-9]+( [a-zA-Z0-9]+)*");
    }

    /**
     * Check if the character is a letter (a-z or A-Z).
     *
     * @param c character to check
     * @return true if letter; false otherwise
     */
    public boolean isalpha(int c) {
        return (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z');
    }

    /**
     * Check if the character is an uppercase letter.
     *
     * @param c character to check
     * @return true if uppercase; false otherwise
     */
    public boolean isupper(int c) {
        return (c >= 'A' && c <= 'Z');
    }

    /**
     * Convert uppercase letter to lowercase.
     *
     * @param c character to convert
     * @return lowercase equivalent if uppercase; otherwise return the original
     */
    public char tolower(char c) {
        if (isupper(c)) {
            return (char) (c + 32);
        }
        return c;
    }

    /**
     * Count the number of appearance of each letter in the input chain,
     * regardless of uppercase/normal characters.
     *
     */
    public void countLetters() {
        for (char ch : input.toCharArray()) { // Loop through each character in the input string
            if (isalpha(ch)) {          // Check if the character is a letter (a-z or A-Z)
                if (isupper(ch)) {      // If the letter is uppercase
                    ch = tolower(ch);   // Convert it to lowercase
                }
                letterCount[ch - 'a']++;// Increment count at the index corresponding to the letter
            }
        }
    }

    /**
     * Display the number of appearance of each letter in the letterCount
     * array.Only print out the letters with the number of times greater than 0.
     */
    public void display() {
        boolean hasLetters = false; // Flag to check if any letters exist

        for (int count : letterCount) { // Loop through the letter count array
            if (count > 0) { // If any letter appears at least once
                hasLetters = true;
                break; // No need to check further
            }
        }

        if (!hasLetters) {
            System.out.println("----- Input does not contain any letters. -----"); // Inform no letters found
        } else {
            System.out.println("Letter appearances:"); // Heading for output
            for (int i = 0; i < 26; i++) { // Loop through all 26 letters
                if (letterCount[i] > 0) { // Print only letters that appear
                    System.out.printf("%c: %d%n", (char) ('a' + i), letterCount[i]); // Display letter and its count
                }
            }
        }
    }
}
