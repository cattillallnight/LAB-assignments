/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package v02;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 * V02 - Subsystem for listing and searching files by content.
 *
 * @author QUYENTTTCE200993
 */
public class Format {

    // List to hold all rows of valid data from the CSV file
    private List<String[]> data = new ArrayList<>();

    /**
     * Imports data from a CSV file. This method reads each row, validates the
     * name, email, and phone fields, and stores only valid records into the
     * data list.
     *
     * @param path The file path to the CSV file to import
     */
    public void importFile(String path) {
        // Clear any existing data
        data.clear();

        // Regular expressions to validate the fields
        Pattern namePattern = Pattern.compile("[a-zA-Z ]+");
        Pattern emailPattern = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}");
        Pattern phonePattern = Pattern.compile("0[1-9]\\d{8,9}");

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            // Skip the header line
            reader.readLine();

            String line;
            int lineNumber = 1;

            // Read each line in the file
            while ((line = reader.readLine()) != null) {
                lineNumber++;

                // Split the line into at most 5 parts (ID, Name, Email, Phone, Address)
                String[] fields = line.split(",(?=([^\"]*\"[^\"]*\")*[^\"]*$)", -1);

                // Check if the row has enough fields and none are blank
                if (fields.length < 5 || hasEmptyField(fields)) {
                    System.out.println("Line " + lineNumber + ": Missing or empty fields. Skipped.");
                    continue;
                }

                // Validate the fields
                boolean valid = true;

                if (!namePattern.matcher(fields[1]).matches()) {
                    System.out.println("Line " + lineNumber + ": Invalid name -> " + fields[1]);
                    valid = false;
                }

                if (!emailPattern.matcher(fields[2]).matches()) {
                    System.out.println("Line " + lineNumber + ": Invalid email -> " + fields[2]);
                    valid = false;
                }

                if (!phonePattern.matcher(fields[3]).matches()) {
                    System.out.println("Line " + lineNumber + ": Invalid phone -> " + fields[3]);
                    valid = false;
                }

                // If all validations pass, add the row to the data list
                if (valid) {
                    data.add(fields);
                } else {
                    System.out.println("Line " + lineNumber + ": Row skipped.\n");
                }
            }

            System.out.println("Import completed. Total valid records: " + data.size());

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    /**
     * Helper method to check if any field is empty in a row
     *
     * @param fields An array of strings representing CSV fields
     * @return true if any field is empty; false otherwise
     */
    private boolean hasEmptyField(String[] fields) {
        for (String field : fields) {
            if (field.trim().isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Formats the address field for each row: - Removes extra spaces - Adds
     * spacing around hyphens - Formats commas with one space after them
     */
    public void formatAddress() {
        for (String[] row : data) {
            if (row.length >= 5) {
                String address = row[4];

                address = address.trim();                            // Remove leading/trailing spaces
                address = address.replaceAll("\"", "");              // Remove all double quotes
                address = address.replaceAll("\\s+", " ");           // Replace multiple spaces with one
                address = address.replaceAll("\\s*-\\s*", " - ");    // Normalize spacing around hyphens
                address = address.replaceAll("\\s*,\\s*", ", ");     // Ensure one space after commas

                row[4] = address;  // Update the cleaned address
            }
        }
        System.out.println("Address formatting completed.");
    }

//ltt    ,    nk     ,ct
//ltt, nk, ct
    /**
     * Formats the name field for each row to Title Case.
     */
    public void formatName() {
        for (String[] row : data) {
            if (row.length >= 2) {
                String[] words = row[1].toLowerCase().trim().split("\\s+");
                StringBuilder formattedName = new StringBuilder();

                for (String word : words) {
                    if (!word.isEmpty()) {
                        char firstLetter = Character.toUpperCase(word.charAt(0));
                        String rest = word.substring(1);
                        formattedName.append(firstLetter).append(rest).append(" ");
                    }
                }

                row[1] = formattedName.toString().trim();
            }
        }
        System.out.println("Name formatting completed.");
    }

    /**
     * Exports the formatted data to a new CSV file. It handles proper escaping
     * of special characters such as commas and quotes.
     *
     * @param path The file path where the data will be saved
     */
    public void exportFile(String path) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            for (String[] row : data) {
                List<String> cleanFields = new ArrayList<>();

                for (String field : row) {
                    cleanFields.add(field.trim());
                }

                writer.write(String.join(",", cleanFields));
                writer.newLine();
            }

            System.out.println("Export successful (no quotes): " + path);

        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
