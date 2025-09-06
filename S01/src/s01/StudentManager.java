package s01;

import java.io.*;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

/**
 * S01 - Manage student
 *
 * @author QuyenTTTCE200993
 */
public class StudentManager {

    private static final String FILE_NAME = "Student.txt"; // File to store student data
    private List<Student> students; // List to hold student objects
    private Scanner scanner = new Scanner(System.in); // Scanner for user input (separate from main)

    /**
     * Constructor: loads the student list from file when the object is created.
     * If loading fails, an empty list is initialized.
     */
    public StudentManager() {
        students = new ArrayList<>(); // Initialize empty list
        try {
            loadStudentsFromFile(); // Load student list from file
        } catch (IOException e) {
            System.out.println("Error loading students from file: " + e.getMessage());
        }
    }

    /**
     * Prompts user to enter a new student's information, validates the input,
     * adds the student to the list, sorts the list, and saves it to the file.
     */
    public void enterStudent() {
        System.out.println("Enter new student:");

        // Input and validate student code
        String code;
        while (true) { // Start an infinite loop to repeatedly prompt for input
            System.out.print("Student code: ");
            code = scanner.nextLine().trim();

            if (code.isEmpty()) { // Check if the input is empty
                System.out.println("Student code cannot be empty.");
                continue; // Go back to the beginning of the loop
            }

            if (!code.matches("^SV\\d{6}$")) { // Check if code does not match the pattern: 2 uppercase letters + 6 digits
                System.out.println("Invalid format. Must be 2 letters followed by 6 digits.");
                continue; // Ask again
            }

            // Check for duplicate student codes
            boolean exists = false;
            for (Student s : students) {
                if (s.getCode().equalsIgnoreCase(code)) {
                    exists = true;
                    break;
                }
            }

            if (exists) {
                System.out.println("Error: Student code already exists. Please enter a unique code.");
                continue; // request to input again
            }

            break; // Exit the loop if the input is valid and unique
        }

        String name;
        while (true) { // Start an infinite loop to validate the name input
            System.out.print("Student name: ");
            name = scanner.nextLine().trim();

            if (name.isEmpty()) { // Check if the input is empty
                System.out.println("Name cannot be empty.");
                continue; // Repeat the loop
            }

            if (!name.matches("^[A-Za-z]+( [A-Za-z]+)*$")) { // Check if name format is invalid
                System.out.println("Name must only contain letters and single spaces between words (no numbers or special characters).");
                continue; // Repeat the loop
            }

            break; // Exit the loop if the name is valid
        }

        // Input and validate date of birth (must be between 18 and 26 years old)
        LocalDate dob; // Declare a variable to store the date of birth
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy"); // Define the expected date format

        int currentYear = LocalDate.now().getYear(); // Get the current year
        int minYear = currentYear - 26; // Minimum allowed year of birth (age 26)
        int maxYear = currentYear - 18; // Maximum allowed year of birth (age 18)

        while (true) {
            System.out.print("Date of birth: ");
            String dobInput = scanner.nextLine().trim(); // Read and trim user input

            try {
                dob = LocalDate.parse(dobInput, formatter); // Try to parse the input using the specified date format
                int age = Period.between(dob, LocalDate.now()).getYears(); // Calculate the age from the date of birth

                if (age < 18 || age > 26) { // Check if age is outside the valid range
                    System.out.printf("Student age must be between 18 and 26 years (i.e., born between %d and %d).\n", minYear, maxYear);
                } else {
                    break; // Exit the loop if age is valid
                }

            } catch (DateTimeParseException e) { // Catch parsing errors if the input doesn't match the format
                System.out.println("Invalid date format. Use dd-MMM-yyyy (e.g., 01-Jan-2000)."); // Show error message
            }
        }

        double point; // Input and validate learning point 

        while (true) { // Start an infinite loop to repeatedly ask for valid input
            System.out.print("Learning point: ");
            String pointInput = scanner.nextLine().trim();

            if (pointInput.isEmpty()) {
                System.out.println("Learning point cannot be empty.");
                continue; // Continue to the next iteration
            }

            try {
                point = Double.parseDouble(pointInput); // Try to convert the input to a double

                if (point < 0.0 || point > 4.0) { // Check if GPA is out of the allowed range
                    System.out.println("Learning point must be between 0.0 and 4.0."); // Show range error message
                    continue; // Ask again
                }

                break; // Exit the loop if the input is valid

            } catch (NumberFormatException e) { // Catch error if input is not a valid number
                System.out.println("Learning point must be a numeric value."); // Show format error message
            }
        }

        // Save updated student list to file
        try {
            saveStudentsToFile();
        } catch (IOException e) {
            System.out.println("Error saving student: " + e.getMessage());
        }
    }

    /**
     * Searches for students by name (case-insensitive) and displays matching
     * results.
     */
    public void lookupStudent() {
        System.out.print("Please enter student name: "); // Prompt user to enter the name to search
        String nameToFind = scanner.nextLine().toLowerCase(); // Read input and convert it to lowercase for case-insensitive comparison
        boolean found = false; // A flag to track if any matching student is found

        for (Student s : students) { // Iterate through the list of students
            if (s.getName().toLowerCase().contains(nameToFind)) { // Check if the student's name contains the search keyword
                System.out.println(s.toString());
                found = true; // Set flag to true if a match is found
            }
        }

        if (!found) { // If no matching student was found
            System.out.println("Student not found."); // Display not found message
        }
    }

    /**
     * Displays the full list of students in the console.
     */
    public void displayStudentList() {
        System.out.println("Student list:");
        for (Student s : students) {
            System.out.println(s.toString());
        }
    }

    /**
     * Loads student list from a file and stores directly to the class-level
     * list.
     *
     * @throws IOException If file reading fails
     */
    private void loadStudentsFromFile() throws IOException {
        students.clear(); // Clear the existing list before loading
        File file = new File(FILE_NAME); // Create a File object with the specified file name
        if (!file.exists()) {
            return; // Return if the file does not exist
        }

        BufferedReader reader = new BufferedReader(new FileReader(file)); // Create a BufferedReader to read the file line by line
        String line;

        while ((line = reader.readLine()) != null) { // Read lines until the end of the file
            if (!line.equals("#")) { // Ignore lines that contain only the '#' marker
                students.add(Student.fromFileString(line)); // Convert the line to a Student object and add to the list
            }
        }

        reader.close(); // Close the file reader to free system resources
    }

    /**
     * Saves the current student list to the file. Each student entry is
     * followed by "#" as a separator.
     *
     * @throws IOException If file writing fails
     */
    private void saveStudentsToFile() throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));
        for (Student s : students) {
            writer.write(s.toFileString()); // Write student as string
            writer.newLine();
            writer.write("#"); // Write separator
            writer.newLine();
        }
        writer.close();
    }
}
