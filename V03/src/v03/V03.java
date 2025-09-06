/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package v03;

import java.io.File;
import java.util.List;
import java.util.Scanner;

/**
 * V03 - File program handling
 *
 * @author QUYENTTTCE200993
 */
public class V03 {

    /**
     * Entry point of the application. Displays a menu and handles user input.
     *
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FileHandler handler = new FileHandler();

        while (true) {
            printMenu();
            System.out.print("Choose an option (1-6): ");
            String choice = scanner.nextLine();
            String path;

            try {
                switch (choice) {
                    case "1":
                        System.out.println("--- Validate Path ---");
                        path = getValidatedPath(scanner, handler);
                        String type = handler.getPathType(path);
                        System.out.println("The path is a " + type + ".");
                        break;

                    case "2":
                        System.out.println("--- List Java Files ---");
                        path = getValidatedPath(scanner, handler);
                        handler.listJavaFiles(path);  // Method prints file names internally
                        break;

                    case "3":
                        System.out.println("--- Find Large Files ---");
                        int sizeKB = getPositiveInteger(scanner, "Enter size in KB: ");
                        path = getValidatedPath(scanner, handler);

                        handler.findFilesLargerThan(path, sizeKB);
                        List<File> largeFiles = handler.getLargeFiles();

                        if (largeFiles.isEmpty()) {
                            System.out.println("No files larger than " + sizeKB + " KB.");
                        } else {
                            for (File f : largeFiles) {
                                System.out.printf("%-10d KB\t%s%n", f.length() / 1024, f.getName());
                            }
                        }
                        break;

                    case "4":
                        System.out.println("--- Append Text to File ---");
                        path = getValidatedPath(scanner, handler);
                        System.out.print("Enter text to append: ");
                        String content = scanner.nextLine();
                        handler.appendTextToFile(path, content);
                        System.out.println("Text appended successfully.");
                        break;

                    case "5":
                        System.out.println("--- Count Words in File ---");
                        path = getValidatedPath(scanner, handler);
                        int count = handler.countWordsInFile(path);
                        System.out.println("Total words: " + count);
                        break;

                    case "6":
                        System.out.println("Exiting program...");
                        return;

                    default:
                        System.out.println("Invalid choice. Please choose between 1 and 6.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println(); // Print blank line between operations
        }
    }

    /**
     * Displays the main menu with available file operation options.
     */
    private static void printMenu() {
        System.out.println("\n=========== File Processing Menu ===========");
        System.out.println("1. Validate Path");
        System.out.println("2. List Java Files");
        System.out.println("3. Find Large Files");
        System.out.println("4. Append Text to File");
        System.out.println("5. Count Words in File");
        System.out.println("6. Exit");
    }

    /**
     * Prompts the user for a valid file or directory path.
     *
     * @param scanner Scanner for user input.
     * @param handler FileHandler to validate the path.
     * @return A validated path string.
     */
    private static String getValidatedPath(Scanner scanner, FileHandler handler) {
        while (true) {
            System.out.print("Enter path: ");
            String path = scanner.nextLine();
            try {
                handler.validatePath(path);
                return path;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    /**
     * Prompts the user until a valid positive integer is entered.
     *
     * @param scanner Scanner for user input.
     * @param prompt Prompt message to display.
     * @return A validated positive integer.
     */
    private static int getPositiveInteger(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            if (input.matches("\\d+")) {
                return Integer.parseInt(input);
            }
            System.out.println("Invalid input. Please enter a positive number.");
        }
    }
}
