/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s08;

import java.util.Scanner;

/**
 * S08 - Array Manipulations.
 *
 * @author QUYENTTTCE200993
 */
public class S08 {

    /**
     * Main method to handle the user menu for array operations. - Continuously
     * displays a menu until the user chooses to exit. - Allows the user to: 1.
     * Add a value to the array 2. Search for a value 3. Print the array 4.
     * Print values within a specified range 5. Sort the array in ascending
     * order - Any other input exits the program.
     *
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayHandling ah = new ArrayHandling();
        do {
            System.out.println("\n========= Array Handling ===========");
            System.out.print("1. Add a value\n"
                    + "2. Search a value\n"
                    + "3. Print out the array\n"
                    + "4. Print out values in a range of inputted min and max values, inclusively.\n"
                    + "5. Sort the array in ascending order\n"
                    + "Others - Quit\n"
                    + "Please choose a number: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.println("--- Add Integer ---");
                    ah.addInteger();
                    break;
                case "2":
                    System.out.println("--- Search ---");
                    ah.searchValue();
                    break;
                case "3":
                    System.out.println("--- Print Array ---");
                    ah.printArray();
                    break;
                case "4":
                    System.out.println("--- Print(min-max) ---");
                    ah.printRange();
                    break;
                case "5":
                    System.out.println("--- Sort Array ---");
                    ah.bubblesort();
                    break;
                default:
                    System.out.println("--- Exiting ---");
                    return;
            }
        } while (true);
    }
}
