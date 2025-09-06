/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package v05;

import java.util.Scanner;

/**
 * V05 - Doctor Manager Check the input of the user to valid
 *
 * @author QUYENTTTCE200993
 */
public class CheckInput {

    Scanner sc = new Scanner(System.in);

    /**
     * Prompts the user to enter an option and validates the input. Ensures the
     * input is an integer between 1 and 3.
     *
     * @return A valid integer option chosen by the user.
     */
    public int option() {
        while (true) {
            try {
                int n = Integer.parseInt(sc.nextLine());
                if (n >= 1 && n <= 3) {
                    return n;
                } else {
                    System.out.print("Please enter a number greater than 0: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid number! Must be from 1 to 3. Please enter again: ");
            }
        }
    }

    /**
     * Prompts the user to enter a valid doctor ID. The ID must follow the
     * format: "DOC" followed by three digits (e.g., DOC123).
     *
     * @return A valid doctor ID in uppercase format.
     */
    public String idDoctor() {
        String id;
        System.out.print("Please enter doctor ID: ");
        while (true) {
            id = sc.nextLine().trim();
            if (id.matches("^DOC\\d{3}$") && !id.isEmpty()) {
                return id.toUpperCase();
            } else {
                System.out.print("Error! Please doctor's ID again(Format must start with 'DOC' words and 3 numbers): ");
            }
        }
    }

    /**
     * Prompts the user to enter a valid doctor's full name. The name must
     * contain at least two words and only alphabetic characters with spaces.
     *
     * @return A properly formatted doctor name with correct capitalization.
     */
    public String nameDoctor() {
        String nameDoc;
        System.out.print("Please enter doctor name: ");
        while (true) {
            nameDoc = sc.nextLine().trim();
            if (nameDoc.matches("^[A-Za-z]+( [A-Za-z]+)+$")) {
                nameDoc = capitalizeName(nameDoc);
                return nameDoc;
            } else {
                System.out.print("Name must contain at least two words, only characters, separated by single spaces.");
            }
        }
    }

    /**
     * Prompts the user to enter a valid specialization. The specialization must
     * contain only alphabetic characters and spaces.
     *
     * @return A properly formatted specialization with correct capitalization.
     */
    public String specializationDoctor() {
        String specializationDoc;
        System.out.print("Please enter specialization: ");
        while (true) {
            specializationDoc = sc.nextLine().trim();
            if (specializationDoc.matches("[a-zA-Z]+( [a-zA-Z]+)*")) {
                specializationDoc = capitalizeName(specializationDoc);
                return specializationDoc;
            } else {
                System.out.print("Error! Please enter specialization again (Not Null or not contain special characters or numbers): ");
            }
        }
    }

    /**
     * Prompts the user to enter the doctor's availability. Ensures the input is
     * a positive integer.
     *
     * @return A valid availability value (greater than 0).
     */
    public int availabilityDoctor() {
        System.out.print("Availability: ");
        while (true) {
            try {
                int n = Integer.parseInt(sc.nextLine());
                if (n > 0) {
                    return n;
                } else {
                    System.out.print("Error! Please enter availability again (Not Null or greater 0): ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Please enter the correct format(positive integer): ");
            }
        }
    }

    /**
     * Prompts the user to enter a valid ID student.
     *
     * @return A properly formatted search.
     */
    public String inputSearch() {
        String search;
        System.out.print("Search term (Code, Name, Specialization, Availability): ");
        while (true) {
            search = sc.nextLine().trim();
            if (search.matches("[a-zA-Z0-9]+( [a-zA-Z0-9]+)*")) {
                return search;
            } else {
                System.out.print("Please enter a valid search term (No special characters, no multiple spaces): ");
            }
        }
    }

    /**
     * Count the number of words in the input chain, using spaces as a separate
     * sign.
     *
     * @param input string needs to count the number of words.
     * @return the number from the string, returns 0 if the string is empty or
     * null.
     */
    public int countString(String input) {
        return input.split("\\s+").length;
    }

    /**
     * Converts the first letter of each word in a name to uppercase.
     *
     * @param name The input name string.
     * @return The formatted name with each word capitalized.
     */
    public String capitalizeName(String name) {
        String[] words = name.trim().toLowerCase().split("\\s+");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1))
                        .append(" ");
            }
        }
        return result.toString().trim();
    }
}
