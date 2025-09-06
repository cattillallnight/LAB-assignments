/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s11;

import java.util.Scanner;

/**
 * S11- Reverse a string. This class provides functionality to reverse a string
 * Main class – Entry point of the Reverse String Program.
 *
 * @author QUYENTTTCE200993
 */
public class S11 {

    /**
     * Main method – Entry point of the program. This program: - Prompts the
     * user to input a string. - Validates the input to ensure it only contains
     * letters, underscores, and spaces. - Reverses the input according to
     * custom logic (reversing word order and underscore-separated segments). -
     * Repeats until the user types "esc" to exit.
     *
     * @param args Command-line arguments (not used in this program).
     */
    public static void main(String[] args) {
        // Create a Scanner object to read user input from the console
        Scanner sc = new Scanner(System.in);

        // Instantiate the Reverse class which contains the reversal logic
        Reverse reverser = new Reverse();

        // Display welcome message
        System.out.println("=== Welcome to the Reverse String Program ===");

        // Loop indefinitely until the user decides to exit
        while (true) {
            System.out.print("\nEnter a string to reverse: ");

            // Check if input exists (e.g., EOF handling)
            if (!sc.hasNextLine()) {
                System.out.println("No input detected. Exiting.");
                break;
            }

            // Read the user's input line
            String input = sc.nextLine();

            // Validate input before processing
            if (!isValid(input)) {
                System.out.println("Invalid input. Only letters, underscores, or spaces are allowed.");
                continue;
            }

            // Perform the reversal using the defined logic
            String output = reverser.reversePreserveUnderscores(input);

            // Display original and reversed strings
            System.out.println("Original : " + input);
            System.out.println("Reversed : " + output);

            // Ask if the user wants to continue or exit
            System.out.print("Press Enter to continue or type 'esc' to exit: ");
            String command = sc.nextLine().trim();

            if (command.equalsIgnoreCase("esc")) {
                System.out.println("Exiting program. Goodbye!");
                break;
            }
        }

        // Clean up scanner resource
        sc.close();
        System.out.println("Program exited.");
    }

    /**
     * Validates the user input to ensure it meets the program's constraints: -
     * Only letters (a–z, A–Z), underscores (_), or spaces are allowed. - The
     * string must contain at least one letter (cannot be only
     * underscores/spaces).
     *
     * @param str The input string from the user.
     * @return true if valid; false otherwise.
     */
    private static boolean isValid(String str) {
        // Null or blank check
        if (str == null || str.trim().isEmpty()) {
            return false;
        }

        // Check for allowed characters using regex
        if (!str.matches("[a-zA-Z_\\s]+")) {
            return false;
        }

        // Ensure the string contains at least one letter
        String stripped = str.replaceAll("[_\\s]", ""); // Remove underscores and spaces
        return !stripped.isEmpty(); // Must contain at least one letter
    }
}
