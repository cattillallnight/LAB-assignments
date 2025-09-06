/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s09;

/**
 * S09 - Program to insert new element into an existing array.
 *
 * @author QUYENTTTCE200993
 */
public class S09 {

    /**
     * Main class to handle retrieving valid data from the user.
     *
     * @param args start the program.
     */
    public static void main(String[] args) {
        int size = Array.getPositiveInt("Enter size of array: ");
        Array arr = new Array(size);

        arr.input();
        arr.sort();
        System.out.println("Sorted array:\n" + arr);

        int newVal = Array.getPositiveInt("Enter value to insert: ");
        arr.insert(newVal);
        System.out.println("Array after insertion:\n" + arr);
    }
}
