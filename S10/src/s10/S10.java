/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s10;

import java.util.Scanner;

/**
 * S10 - Count the number of the appearance of letters in a string.
 *
 * @author QUYENTTTCE200993
 */
public class S10 {

    /**
     * The main method to start the program.
     *
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Create Scanner object for input
        boolean valid;

        do {
            valid = true; // Assume input is valid unless an exception occurs
            try {
                System.out.print("Enter a string: "); // Prompt user for input
                String input = sc.nextLine().trim(); // Read and trim the input string

                CountLetters cl = new CountLetters(input); // Create CountLetters object with input
                cl.countLetters(); // Count letter occurrences
                cl.display(); // Display the results

            } catch (Exception e) {
                System.out.println("Input error: " + e.getMessage()); // Display error message if exception occurs
                System.out.println("Please enter again.\n"); // Prompt for re-entry
                valid = false; // Set valid to false to repeat the loop
            }
        } while (!valid); // Repeat loop if input was invalid

        sc.close(); // Close Scanner object
    }
}
