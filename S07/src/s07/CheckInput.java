/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package s07;

import java.util.Scanner;

/**
 * S07 - Check student’s data format.
 *
 * @author QUYENTTTCE200993
 */
public class CheckInput {

    static Scanner sc = new Scanner(System.in);

    /**
     * Prompt the user to enter a valid double score from 0 to 10.
     *
     * @param msg The prompt message shown to the user.
     * @param errorMsg The error message shown when input is invalid.
     * @return A valid score (0 <= score <= 10)
     */
    public static double checking(String msg, String errorMsg) {
        double point = 0;
        boolean valid;

        do {
            valid = true;
            try {
                System.out.print(msg); // Show prompt
                point = Double.parseDouble(sc.nextLine()); // Read and parse input

                // Check valid range
                if (point < 0) {
                    System.out.println("Subject is greater than equal zero");
                    valid = false;
                } else if (point > 10) {
                    System.out.println("Subject is less than equal ten");
                    valid = false;
                }

            } catch (NumberFormatException e) {
                // Handle non-numeric input
                System.out.println("Subject is digit");
                valid = false;
            }

        } while (!valid);

        return point;
    }

    /**
     * Method of entering a user option and standardized into "n" or "y" value.
     *
     * @param msg Display when required to enter data.
     * @param errorMsg Report errors when importing incorrectly.
     * @return string "n" if users enter "next", "y" if entering "Continue".
     */
    public static String choice(String msg, String errorMsg) {
        String n = "";//Declare an empty string.
        boolean pass = true;// Reset the valid state before each input attempt.
        do {

            try {
                pass = true;
                System.out.print(msg);// Display the input request message.
                n = sc.nextLine();
                // standardize inputs into "n" or "y"
                if (n.equalsIgnoreCase("N")) {
                    n = "N";
                } else if (n.equalsIgnoreCase("Y")) {
                    n = "Y";
                } else // if wrong, display errors and request to re -enter
                {
                    System.out.println(errorMsg);
                    pass = false;
                }
            } catch (Exception e) {
                System.out.println(errorMsg);
                pass = false;
            }

        } while (!pass);// return valid value ("n" or "y")
        return n;
    }

    /**
     * Prompts the user to enter a valid class name.
     *
     * @param type type of class name
     * @return A properly formatted class name.
     */
    public String inputClassName(int type) {
        String id;
        while (true) {
            id = sc.nextLine().trim();
            if (id.matches("[A-Z]{2}\\d{1}") && !id.isEmpty()) {
                return id.toUpperCase();
            } else {
                System.out.print("Please enter Classname again (Must start with 2 uppercase words and 1 number). \nTry again:  ");
            }
        }
    }

    /**
     * Prompts the user to enter a valid student name.
     *
     * @param type type of name
     * @return A properly formatted name.
     */
    public String inputNameStudent(int type) {
        String nameStudent;
        while (true) {
            nameStudent = sc.nextLine().trim();
            if (nameStudent.matches("^[A-Za-z]+( [A-Za-z]+)*$")) {
                return nameStudent;
            } else {
                System.out.print("Name must contain only characters, separated by single spaces. \nTry again: ");
            }
        }
    }

}
