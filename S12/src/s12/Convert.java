/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s12;

import java.util.Scanner;

/**
 * S12 - Convert binary, octal and hexadecimal to decimal.
 *
 * @author QUYENTTTCE200993
 */
public class Convert {

    private final Scanner sc = new Scanner(System.in);  // Scanner for user input

    /**
     * Prompts the user to enter a valid menu choice between 1 and 4. Ensures
     * input is a number and falls within the required range.
     *
     * @return the validated menu choice as an integer (1–4)
     */
    public int readMenuChoice() {
        while (true) {
            try {
                System.out.print("Enter your choice (1–4): ");
                int choice = Integer.parseInt(sc.nextLine().trim());
                if (choice >= 1 && choice <= 4) {
                    return choice;
                }
                System.out.println("Please enter a number between 1 and 4.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number (1–4).");
            }
        }
    }

    /**
     * Converts a binary (base-2) string to its corresponding decimal value.
     * Prompts the user for valid binary input using regex validation.
     *
     * @return the converted decimal value as an integer
     */
    public int binaryToDecimal() {
        String input = readValidInput("Enter binary number: ", "[01]+", "Only enter digits 0 or 1");
        int decimal = 0, base = 1;

        // Convert binary string to decimal by processing from right to left
        for (int i = input.length() - 1; i >= 0; i--) {
            int bit = input.charAt(i) - '0';  // Convert character to integer
            decimal += bit * base;            // Add value * base to result
            base *= 2;                        // Update base (power of 2)
        }
        return decimal;
    }

    /**
     * Converts an octal (base-8) string to its corresponding decimal value.
     * Prompts the user for valid octal input using regex validation.
     *
     * @return the converted decimal value as an integer
     */
    public int octalToDecimal() {
        String input = readValidInput("Enter octal number (0–7): ", "[0-7]+", "Only enter digits 0–7");
        int decimal = 0, base = 1;

        // Convert octal string to decimal by processing from right to left
        for (int i = input.length() - 1; i >= 0; i--) {
            int digit = input.charAt(i) - '0';  // Convert character to integer
            decimal += digit * base;            // Add value * base to result
            base *= 8;                          // Update base (power of 8)
        }
        return decimal;
    }

    /**
     * Converts a hexadecimal (base-16) string to its corresponding decimal
     * value. Prompts the user for valid hexadecimal input using regex
     * validation.
     *
     * Accepts both lowercase and uppercase letters A–F.
     *
     * @return the converted decimal value as an integer
     */
    public int hexadecimalToDecimal() {
        String input = readValidInput("Enter hexadecimal number (0–9, A–F): ", "[0-9A-Fa-f]+", "Only enter digits 0–9 or letters A–F").toUpperCase();
        int decimal = 0, base = 1;

        // Convert hexadecimal string to decimal by processing from right to left
        for (int i = input.length() - 1; i >= 0; i--) {
            char ch = input.charAt(i);           // Get character from input
            int value = (ch >= '0' && ch <= '9')
                    ? (ch - '0') // Convert digit character
                    : (ch - 'A' + 10);        // Convert A–F to 10–15
            decimal += value * base;             // Add value * base to result
            base *= 16;                          // Update base (power of 16)
        }
        return decimal;
    }

    /**
     * Prompts the user for input until it matches the provided regex pattern.
     * Displays a guide message if the input is invalid.
     *
     * @param prompt the message to show the user
     * @param pattern the regex pattern to validate input against
     * @param guideMessage the message shown on invalid input
     * @return the valid input string entered by the user
     */
    private String readValidInput(String prompt, String pattern, String guideMessage) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (input.matches(pattern)) {
                return input;
            }
            System.out.println("Invalid format. " + guideMessage);
        }
    }
}
