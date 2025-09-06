/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s03;

import java.util.Scanner;

/**
 * S03 - English – English dictionary
 *
 * @author QUYENTTTCE200993
 */
public class S03 {

    /**
     * The main method
     *
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        DictionaryManager manager = new DictionaryManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            // Display menu options
            System.out.println("========== English Dictionary ==========");
            System.out.println("1. Create a new word");
            System.out.println("2. Edit a word");
            System.out.println("3. Look up meaning");
            System.out.println("4. Exit");
            System.out.print("Please choose number (1 – 4): ");

            String choice = sc.nextLine(); // Get user choice
            switch (choice) {
                case "1":
                    manager.addNewWord(); // Add word
                    break;
                case "2":
                    manager.updateWord(); // Edit word
                    break;
                case "3":
                    manager.searchWord(); // Look up meaning
                    break;
                case "4":
                    System.out.println("Exiting program. Thank you for using the dictionary. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid input. Please enter a number between 1 and 4.");
            }
        }
    }
}
