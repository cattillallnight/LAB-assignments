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
public class ArrayHandling {

    // Scanner object for user input
    Scanner sc = new Scanner(System.in);

    // Current size of the array (number of elements added)
    private int size = 0;

    // Predefined array with a maximum capacity of 100 elements
    private final int[] arrays = new int[100];

    /**
     * Adds an integer to the array if there is available space. Prompts the
     * user to enter a value and stores it at the current position.
     */
    public void addInteger() {
        if (size >= arrays.length) {
            System.out.println("Array is full!");
            return;
        }

        int n = inputInteger("Enter an integer to add: ");
        arrays[size++] = n; // Insert the value and increment the size
        System.out.println("Value added successfully!");
    }

    /**
     * Searches for a specific integer value in the array. Displays the
     * index/indices where the value occurs.
     */
    public void searchValue() {
        if (size == 0) {
            System.out.println("Please input value in first!");
            return;
        }

        int n = inputInteger("Enter an integer to search: ");
        boolean found = false;

        // Traverse the array to find all occurrences
        for (int i = 0; i < size; i++) {
            if (arrays[i] == n) {
                System.out.println("Value found at index [" + i + "]");
                found = true;
            }
        }

        if (!found) {
            System.out.println("Value not found in the array!");
        }
    }

    /**
     * Prints all current elements of the array. Displays a message if the array
     * is empty.
     */
    public void printArray() {
        if (size == 0) {
            System.out.println("Please input value in first!");
            return;
        }

        System.out.println("--- Array elements ---");
        for (int i = 0; i < size; i++) {
            System.out.print("[" + arrays[i] + "] ");
        }
        System.out.println(); // Move to the next line after printing
    }

    /**
     * Prints all elements within a specified inclusive range [min, max].
     * Prompts the user to input a valid range (max >= min).
     */
    public void printRange() {
        if (size == 0) {
            System.out.println("Please input values first!");
            return;
        }

        int min = inputInteger("Enter min value: ");
        int max;

        // Only re-enter max until it's >= min
        while (true) {
            max = inputInteger("Enter max value: ");
            if (max >= min) {
                break;
            }
            System.out.println("Max must be greater than or equal to Min. Please enter max again.\n");
        }

        boolean found = false;

        for (int i = 0; i < size; i++) {
            if (arrays[i] >= min && arrays[i] <= max) {
                if (!found) {
                    System.out.println("Values in the range [" + min + ", " + max + "]:");
                    found = true;
                }
                System.out.print("[" + arrays[i] + "] ");
            }
        }

        if (found) {
            System.out.println();
        } else {
            System.out.println("There aren't any values in the given range!");
        }
    }

    /**
     * Sorts the array using the Bubble Sort algorithm. Optimized to stop early
     * if the array becomes sorted before all passes complete.
     */
    public void bubblesort() {
        if (size == 0) {
            System.out.println("Please input value in first!");
            return;
        }

        boolean swapped;
        // Outer loop for passes
        for (int i = 0; i < size - 1; i++) {
            swapped = false;

            // Inner loop for pairwise comparisons
            for (int j = 0; j < size - 1 - i; j++) {
                if (arrays[j] > arrays[j + 1]) {
                    // Swap adjacent elements
                    int temp = arrays[j];
                    arrays[j] = arrays[j + 1];
                    arrays[j + 1] = temp;
                    swapped = true;
                }
            }

            // If no swaps occurred in a pass, array is already sorted
            if (!swapped) {
                break;
            }
        }

        System.out.println("Array sorted successfully.");
    }

    /**
     * Prompts the user with a custom message and returns a valid integer input.
     *
     * @param msg The message displayed to the user.
     * @return A valid integer entered by the user.
     */
    public int inputInteger(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter an integer number.");
            }
        }
    }
}
