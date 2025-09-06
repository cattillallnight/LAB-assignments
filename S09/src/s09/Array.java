/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s09;

import java.util.Scanner;

/**
 * S09 - Program to insert new element into an existing array.
 *
 * @author QUYENTTTCE200993
 */
public class Array {

    private int[] array; // Internal array, initialized with size + 1 to allow insertion without reallocation
    private int size;    // Actual number of meaningful elements in the array

    /**
     * Constructor - Initializes the internal array with (n + 1) capacity. The
     * extra space is to accommodate insertion without needing to resize.
     *
     * @param n Number of initial elements
     */
    public Array(int n) {
        array = new int[n + 1];
        size = n;
    }

    /**
     * Allows user to input 'size' number of integer elements. Input is
     * validated to ensure only integers are accepted.
     */
    public void input() {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < size; i++) {
            while (true) {
                try {
                    System.out.print("Enter element[" + i + "]: ");
                    array[i] = Integer.parseInt(sc.nextLine().trim());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter an integer.");
                }
            }
        }
    }

    /**
     * Sorts the array in ascending order using the Selection Sort algorithm.
     * This is an in-place sort; no additional memory is used.
     */
    public void sort() {
        for (int i = 0; i < size - 1; i++) {
            for (int j = i + 1; j < size; j++) {
                if (array[i] > array[j]) {
                    // Swap array[i] and array[j]
                    int tmp = array[i];
                    array[i] = array[j];
                    array[j] = tmp;
                }
            }
        }
    }

    /**
     * Inserts a new integer value into the array, maintaining ascending order.
     * Assumes the array is already sorted before calling this method. Uses the
     * insertion logic (right-shift elements larger than the new value).
     *
     * @param value The integer value to be inserted
     */
    public void insert(int value) {
        int i = size - 1;
        while (i >= 0 && array[i] > value) {
            array[i + 1] = array[i]; // Shift element to the right
            i--;
        }
        array[i + 1] = value; // Insert value at the correct position
        size++; // Update the size after insertion
    }

    /**
     * Returns a string representation of the array, displaying all valid
     * elements.
     *
     * @return A space-separated string of the array elements.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            sb.append(array[i]).append(" ");
        }
        return sb.toString().trim();
    }

    /**
     * Prompts the user to enter a valid positive integer. Repeats the prompt
     * until a correct value is entered.
     *
     * @param prompt Custom message shown to the user
     * @return A validated positive integer input from the user
     */
    public static int getPositiveInt(String prompt) {
        Scanner sc = new Scanner(System.in);
        int n;

        while (true) {
            try {
                System.out.print(prompt);
                n = Integer.parseInt(sc.nextLine().trim());

                if (n > 0) {
                    return n;
                } else {
                    System.out.println("Input must be a positive integer.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a positive integer.");
            }
        }
    }
}
