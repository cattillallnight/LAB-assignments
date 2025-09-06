/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package v02;

import java.io.IOException;
import java.util.Scanner;

/**
 * V02 - Subsystem for listing and searching files by content.
 *
 * @author QUYENTTTCE200993
 */
public class V02 {

    /**
     * The main method.
     *
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Create a Scanner object to get input from the user
        Scanner scanner = new Scanner(System.in);

        // Create an instance of the Format class to handle CSV operations
        Format processor = new Format();

        // Start an infinite loop to repeatedly display the menu
        while (true) {
            // Display the main menu options
            System.out.println("\n=== FORMAT CSV PROGRAM ===");
            System.out.println("1. Import CSV");
            System.out.println("2. Format Address");
            System.out.println("3. Format Name");
            System.out.println("4. Export CSV");
            System.out.println("5. Exit");

            // Prompt the user for their choice
            System.out.print("Please choose an option (1-5): ");
            String choice = scanner.nextLine();

            // Handle the user's choice using a switch statement
            switch (choice) {
                case "1":
                    // Option 1: Import CSV file
                    System.out.print("Enter the path of the CSV file to import: ");
                    String inputPath = scanner.nextLine();
                    processor.importFile(inputPath);
                    break;

                case "2":
                    // Option 2: Format all address fields in the loaded data
                    processor.formatAddress();
                    break;

                case "3":
                    // Option 3: Format all name fields in the loaded data
                    processor.formatName();
                    break;

                case "4":
                    // Option 4: Export the formatted data to a CSV file
                    System.out.print("Enter the path to save the CSV file: ");
                    String outputPath = scanner.nextLine();
                    processor.exportFile(outputPath);
                    break;

                case "5":
                    // Option 5: Exit the program
                    System.out.println("Exiting the program. Goodbye!");
                    return;

                default:
                    // If the user enters an invalid option
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
            }
        }
    }
}
