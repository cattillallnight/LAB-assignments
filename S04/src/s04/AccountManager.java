/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s04;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * S04 - A login function uses MD5 encryption for passwords
 *
 * @author QUYENTTTCE200993
 */
public class AccountManager {

    private final Map<String, Account> accounts = new HashMap<>();
    Scanner sc = new Scanner(System.in);

    /**
     * Checks if a username already exists
     *
     * @param username the username to check
     * @return true if exists, false otherwise
     */
    public boolean usernameExists(String username) {
        return accounts.containsKey(username.toLowerCase()); // dùng lowercase để không phân biệt hoa thường
    }

    /**
     * Adds a new account
     *
     * @param username account username
     * @param password hashed password
     * @param name full name
     * @param phone phone number
     * @param email email address
     * @param address home address
     * @param dob date of birth
     * @return total number of accounts
     * @throws Exception if input is invalid
     */
    public int addAccount(String username, String password, String name,
            String phone, String email, String address, String dob) throws Exception {
        String passwordHash = md5(password);
        Account acc = new Account(username, passwordHash, name, phone, email, address, dob);
        accounts.put(username.toLowerCase(), acc);
        return accounts.size();
    }

    /**
     * Attempts to login with given credentials
     *
     * @param username the username
     * @param password the password
     * @return true if login successful, false otherwise
     */
    public boolean login(String username, String password) {
        if (!accounts.containsKey(username.toLowerCase())) {
            return false;
        }
        Account acc = accounts.get(username.toLowerCase());
        String passwordHash = md5(password);
        return acc.getPasswordHash().equals(passwordHash);
    }

    /**
     * Generates MD5 hash from input string
     *
     * @param input the string to hash
     * @return MD5 hashed string in hexadecimal format
     */
    public String md5(String input) {
        try {
            // Create a MessageDigest instance for MD5
            MessageDigest md = MessageDigest.getInstance("MD5");

            // Convert input string to bytes and compute the hash
            byte[] bytes = md.digest(input.getBytes());

            // Create a StringBuilder to store the hash in hexadecimal format
            StringBuilder sb = new StringBuilder();

            // Convert each byte to a 2-digit hexadecimal string
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }

            // Return the final MD5 hash string
            return sb.toString();

        } catch (Exception e) {
            // Throw a runtime exception if any error occurs
            throw new RuntimeException("MD5 error: " + e.getMessage());
        }
    }

    /**
     * Validates a date string in dd/MM/yyyy format
     *
     * @param dateStr the date string
     * @return true if valid, false otherwise
     */
    boolean isValidDate(String dateStr) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            sdf.setLenient(false);
            sdf.parse(dateStr);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Adds a user via interactive console input.
     */
    public void addUserInteractive() {
        System.out.println("---------- Add User --------");

        String username;

        // Loop until a valid username is entered
        while (true) {
            try {
                // Prompt the user to enter an account name
                System.out.print("Account: ");
                username = sc.nextLine().trim(); // Read input and remove leading/trailing whitespace

                // Check if the username is empty
                if (username.isEmpty()) {
                    throw new Exception("Account cannot be empty.");
                }

                // Check if the username contains only letters or digits
                if (!username.matches("[a-zA-Z0-9]+")) {
                    throw new Exception("Account must contain only letters or digits.");
                }

                // Check if the username already exists in the system
                if (usernameExists(username)) {
                    throw new Exception("Account already exists.");
                }

                // Exit the loop if username is valid
                break;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        String password;

        // Loop until a valid password is entered and confirmed
        while (true) {
            try {
                // Prompt the user to enter a password
                System.out.print("Password: ");
                password = sc.nextLine().trim(); // Remove any leading/trailing whitespace

                // Check if the password is empty
                if (password.isEmpty()) {
                    throw new Exception("Password cannot be empty.");
                }

                // Prompt the user to confirm the password
                System.out.print("Confirm Password: ");
                String confirmPassword = sc.nextLine().trim();

                // Check if the password and confirmation match
                if (!password.equals(confirmPassword)) {
                    throw new Exception("Passwords do not match. Please re-enter.");
                }

                // If all checks pass, break the loop
                break;
            } catch (Exception e) {
                // Display the specific error message
                System.out.println("Error: " + e.getMessage());
            }
        }
        String name;

        // Loop until a valid name is entered
        while (true) {
            try {
                // Prompt the user to enter their name
                System.out.print("Name: ");
                name = sc.nextLine().trim(); // Trim leading/trailing spaces

                // Check if the input is empty
                if (name.isEmpty()) {
                    throw new Exception("Name cannot be empty.");
                }

                // Validate that the name only contains letters and spaces
                if (!name.matches("[a-zA-Z ]+")) {
                    throw new Exception("Name must contain only letters.");
                }

                // If valid, exit the loop
                break;
            } catch (Exception e) {
                // Display the specific error message
                System.out.println("Error: " + e.getMessage());
            }
        }

        String phone;

        // Loop until a valid phone number is entered
        while (true) {
            try {
                // Prompt the user to enter their phone number
                System.out.print("Phone: ");
                phone = sc.nextLine().trim(); // Remove leading/trailing whitespace
                if (!phone.matches("0[1-9]\\d{8,9}")) {
                    throw new Exception("Phone number must start with 0 followed by a digit from 1 to 9, and be 10 to 11 digits long.");
                }

                break;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        String email;
        while (true) {
            try {
                System.out.print("Email: ");
                email = sc.nextLine().trim();
                if (!email.matches("[a-zA-Z]+([._-]?[a-zA-Z0-9]+)*@([a-zA-Z0-9]+(-[a-zA-Z0-9]+)*\\.)+[a-zA-Z]{2,}")) {
                    throw new Exception("Invalid email format. Email must be in the form: username@domain.extension");
                }
                break;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        String address;
        while (true) {
            try {
                System.out.print("Address: ");
                address = sc.nextLine().trim();
                if (address.isEmpty()) {
                    throw new Exception("Address cannot be empty.");
                }
                break;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        String dob;
        while (true) {
            try {
                System.out.print("DOB: ");
                dob = sc.nextLine().trim();
                if (!isValidDate(dob)) {
                    throw new Exception("Date of birth must be in format dd/MM/yyyy.");
                }
                break;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        try {
            int id = addAccount(username, password, name, phone, email, address, dob);
            System.out.println("Account created successfully with ID: " + id);
        } catch (Exception e) {
            System.out.println("Account creation failed: " + e.getMessage());
        }
    }

    /**
     * Logs in a user via interactive console input.
     */
    public void loginInteractive() {
        System.out.println("------------- Login ----------------");

        System.out.print("Username: ");
        String username = sc.nextLine().trim();

        System.out.print("Password: ");
        String password = sc.nextLine().trim();

        if (accounts.containsKey(username)) {
            Account acc = accounts.get(username);
            String hashedInputPassword = md5(password);
            if (acc.getPasswordHash().equals(hashedInputPassword)) {

                System.out.println("-------- Welcome --------");
                System.out.print("Hi " + username + ", do you want change password now? Y/N: ");
                String choice = sc.nextLine().trim();
                if (choice.equalsIgnoreCase("Y")) {
                    changePasswordInteractive(acc);
                }
            } else {
                System.out.println("Incorrect username or password.");
            }
        } else {
            System.out.println("Incorrect username or password.");
        }
    }

    /**
     * Changes password via console input
     *
     * @param acc the account to change password for
     */
    private void changePasswordInteractive(Account acc) {
        System.out.print("Old password: ");
        String oldPass = sc.nextLine().trim();

        if (!acc.getPasswordHash().equals(md5(oldPass))) {
            System.out.println("Old password is incorrect.");
            return;
        }

        System.out.print("New password: ");
        String newPass = sc.nextLine().trim();

        System.out.print("Renew password: ");
        String renewPass = sc.nextLine().trim();

        if (!newPass.equals(renewPass)) {
            System.out.println("New password and renew password do not match.");
            return;
        }

        acc.setPasswordHash(md5(newPass));
        System.out.println("Password changed successfully.");
    }

    /**
     * Saves account list to a file
     *
     * @param filename the file name to save to
     * @throws IOException if write fails
     */
    public void saveToFile(String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Account acc : accounts.values()) {
                writer.println(String.join("|",
                        acc.getUsername(),
                        acc.getPasswordHash(),
                        acc.getName(),
                        acc.getPhone(),
                        acc.getEmail(),
                        acc.getAddress(),
                        acc.getDob()
                ));
            }
        }
    }

    /**
     * Loads account list from a file
     *
     * @param filename the file name to load from
     * @throws IOException if read fails
     */
    public void loadFromFile(String filename) throws IOException {
        accounts.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 7) {
                    Account acc = new Account(
                            parts[0], parts[1], parts[2],
                            parts[3], parts[4], parts[5], parts[6]
                    );
                    accounts.put(acc.getUsername().toLowerCase(), acc);
                }
            }
        }
    }
}
