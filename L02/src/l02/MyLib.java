/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package l02;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * L02 - Java console program to manage Candidates of company. Used in L02 Java
 * console program for managing company candidates.
 *
 * @author QUYENTTTCE200993
 */
public class MyLib {

    // Scanner for reading input from the user
    private static final Scanner scanner = new Scanner(System.in);

    // Track used candidate IDs, emails, and phone numbers to enforce uniqueness
    private static final ArrayList<String> candidateIDs = new ArrayList<>();
    private static final ArrayList<String> emails = new ArrayList<>();
    private static final ArrayList<String> phoneNumbers = new ArrayList<>();

    /**
     * Prompts the user to input a string containing only letters and spaces.
     *
     * @param prompt Prompt message shown to user.
     * @param errorMessage Error message displayed when input is invalid.
     * @return A validated name string.
     */
    public static String getCharInput(String prompt, String errorMessage) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (isValidCharInput(input)) {
                return input;
            } else {
                System.out.println(errorMessage);
            }
        } while (true);
    }

    /**
     * Validates that input contains only alphabetic characters and single
     * spaces.
     *
     * @param str Input string.
     * @return True if valid, false otherwise.
     */
    private static boolean isValidCharInput(String str) {
        return str != null && str.matches("^[A-Za-z]+( [A-Za-z]+)*$");
    }

    /**
     * Prompts the user to enter a valid and unique Vietnamese-format phone
     * number.
     *
     * @param prompt Prompt message to show.
     * @param formatErrorMessage Error for invalid format.
     * @param duplicateErrorMessage Error if phone number is duplicated.
     * @return A valid phone number.
     */
    public static String getPhone(String prompt, String formatErrorMessage, String duplicateErrorMessage) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (!isValidPhone(input)) {
                System.out.println(formatErrorMessage);
            } else if (phoneNumbers.contains(input)) {
                System.out.println(duplicateErrorMessage);
            } else {
                phoneNumbers.add(input);
                return input;
            }
        } while (true);
    }

    /**
     * Validates Vietnamese phone number format: starts with 0, 10–11 digits.
     *
     * @param str Input string.
     * @return True if valid, false otherwise.
     */
    private static boolean isValidPhone(String str) {
        return str != null && str.matches("0[1-9]\\d{8,9}");
    }

    /**
     * Prompts the user to enter a valid and unique email address.
     *
     * @param prompt Message to display for email input.
     * @param formatErrorMessage Message for invalid format.
     * @param duplicateErrorMessage Message if email already exists.
     * @return A valid, unique email string.
     */
    public static String getEmail(String prompt, String formatErrorMessage, String duplicateErrorMessage) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            String lowerEmail = input.toLowerCase();
            if (!isValidEmail(input)) {
                System.out.println(formatErrorMessage);
            } else if (emails.contains(lowerEmail)) {
                System.out.println(duplicateErrorMessage);
            } else {
                emails.add(lowerEmail);
                return input;
            }
        } while (true);
    }

    /**
     * Validates general email format using regex.
     *
     * @param str Email input string.
     * @return True if valid, false otherwise.
     */
    private static boolean isValidEmail(String str) {
        return str != null && str.matches("^[a-zA-Z0-9]+([._%+-]?[a-zA-Z0-9]+)*@([a-zA-Z0-9]+(-[a-zA-Z0-9]+)*\\.)+[a-zA-Z]{2,}$");
    }

    /**
     * Prompts the user to input a number within a specific range.
     *
     * @param prompt Prompt message.
     * @param errorMessage Error message if input is invalid.
     * @param min Minimum allowed value.
     * @param max Maximum allowed value.
     * @return A valid number within the given range.
     */
    public static int getInputNumber(String prompt, String errorMessage, int min, int max) {
        int input;
        do {
            System.out.print(prompt);
            try {
                input = Integer.parseInt(scanner.nextLine().trim());
                if (input >= min && input <= max) {
                    return input;
                } else {
                    System.out.println(errorMessage);
                }
            } catch (NumberFormatException e) {
                System.out.println(errorMessage);
            }
        } while (true);
    }

    /**
     * Prompts the user to input a graduation rank from allowed values.
     *
     * @param prompt Message to display.
     * @param errorMessage Error shown if input is not in allowed list.
     * @param validOptions List of valid rank strings.
     * @return A valid graduation rank.
     */
    public static String getRankOfGraduation(String prompt, String errorMessage, String[] validOptions) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            for (String option : validOptions) {
                if (input.equalsIgnoreCase(option)) {
                    return input;
                }
            }
            System.out.println(errorMessage);
        } while (true);
    }

    /**
     * Prompts the user to confirm a Yes/No decision.
     *
     * @param prompt Prompt message to user.
     * @param errorMessage Error message if input is invalid.
     * @return True for "Y", False for "N".
     */
    public static boolean getChoice(String prompt, String errorMessage) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim().toUpperCase();
            switch (input) {
                case "Y":
                    return true;
                case "N":
                    return false;
                default:
                    System.out.println(errorMessage);
            }
        } while (true);
    }

    /**
     * Prompts the user to input a candidate ID in format: 2 uppercase letters +
     * 6 digits.
     *
     * @param prompt Prompt message.
     * @param formatErrorMessage Error if format is invalid.
     * @param duplicateErrorMessage Error if ID already used.
     * @return A valid, unique candidate ID.
     */
    public static String getCandidateID(String prompt, String formatErrorMessage, String duplicateErrorMessage) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim();

            if (!isValidCandidateID(input)) {
                System.out.println(formatErrorMessage);
            } else if (candidateIDs.contains(input)) {
                System.out.println(duplicateErrorMessage);
            } else {
                candidateIDs.add(input);
                return input;
            }
        } while (true);
    }

    /**
     * Validates candidate ID format (e.g., AB123456).
     *
     * @param str Candidate ID string.
     * @return True if format is valid, false otherwise.
     */
    private static boolean isValidCandidateID(String str) {
        return str != null && str.matches("[A-Z]{2}\\d{6}");
    }

    /**
     * Prompts the user to input a valid address. Address must contain both
     * letters and digits, allow only valid characters, and prevent repeated
     * special characters.
     *
     * @param prompt Prompt message.
     * @param errorMessage Message if input is invalid.
     * @return A valid address string.
     */
    public static String getAddress(String prompt, String errorMessage) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (isValidAddress(input)) {
                return input;
            } else {
                System.out.println(errorMessage);
            }
        } while (true);
    }

    /**
     * Validates address format. Address must: - Include only letters, digits,
     * space, ',', '-', '/', '_' - Contain at least one letter and one digit -
     * Not contain repeated special characters
     *
     * @param address Input address string.
     * @return True if valid, false otherwise.
     */
    private static boolean isValidAddress(String address) {
        if (!address.matches("^[a-zA-Z0-9\\s,\\-/_]+$")) {
            return false;
        }
        if (!address.matches(".*[a-zA-Z].*")) {
            return false;
        }
        if (!address.matches(".*[0-9].*")) {
            return false;
        }
        if (address.matches(".*([\\s,\\-/_])\\1+.*")) {
            return false;
        }
        return true;
    }

    /**
     * Adds an existing candidate ID, email, and phone number to the internal
     * list to track duplicates. Typically used when loading from a data file.
     *
     * @param id Candidate ID.
     * @param email Email (case-insensitive).
     * @param phone Phone number.
     */
    public static void addExistingData(String id, String email, String phone) {
        if (!candidateIDs.contains(id)) {
            candidateIDs.add(id);
        }

        String lowerEmail = email.toLowerCase();
        if (!emails.contains(lowerEmail)) {
            emails.add(lowerEmail);
        }

        if (!phoneNumbers.contains(phone)) {
            phoneNumbers.add(phone);
        }
    }
}
