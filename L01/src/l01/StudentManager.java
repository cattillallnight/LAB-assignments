package l01;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * L01 - Create a Java console program to manage students.
 *
 * @author QuyenTTTCE200993
 */
public class StudentManager {

    private List<Student> students = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    CheckEntry ce = new CheckEntry();

    /**
     * Creates a new student by prompting user input. Validates ID and student
     * name to ensure uniqueness. Stops if there are 10 students or if the user
     * opts to cancel.
     */
    public void createStudent() {
        String name;
        while (true) {
            // Test before add the studetns
            if (!checkList()) {
                return;
            }

            String id = ce.inputId();
            Student s = checkId(id);
            if (s != null) {
                System.out.println("ID already exists. The owner of this ID is: " + s.getNameStudent());
                name = s.getNameStudent();
            } else {
                name = ce.inputNameStudent();
            }

            while (true) {
                String semester = ce.inputSemester();
                if (!checkSemester(semester, id)) {
                    String course = ce.inputNameCourse();
                    if (browserStudent(id, semester, course)) {
                        System.out.println("This ID has registered this " + course + " in the semester: " + semester);
                        System.out.println("Please enter again!");
                    } else {
                        students.add(new Student(id, name, semester, course));
                        System.out.println("Create successful student!");

                        // Test after add the studetns
                        if (!checkList()) {
                            return;
                        }
                        break; // out the loop
                    }
                } else {
                    System.out.println("Signed up all the courses of this period, please select another period.");
                }
            }
        }
    }

    /**
     * This method searches for students by name or ID and sorts the result by
     * name. After searching, the matching students will be displayed in a
     * sorted list.
     */
    public void searchAndSort() {
        while (true) {
            String nameSearch = ce.inputSearch().toLowerCase().trim();
            String indexStr = searchStudent(nameSearch); // find by name

            if (indexStr != null) {
                int[] matchingIndexes = Arrays.stream(indexStr.trim().split("\\s+"))
                        .mapToInt(Integer::parseInt)
                        .toArray();

                //print table
                System.out.println("+-----+----------+----------------------+------------+--------------+");
                System.out.println("| No. | ID       | Student Name         | Semester   | Course Name  |");
                System.out.println("+-----+----------+----------------------+------------+--------------+");

                for (int i = 0; i < matchingIndexes.length; i++) {
                    int idx = matchingIndexes[i];
                    Student s = students.get(idx);
                    System.out.printf("| %-3d | %-8s | %-20s | %-10s | %-12s |\n",
                            i + 1, s.getId(), s.getNameStudent(), s.getSemester(), s.getNameCourse());
                }

                System.out.println("+-----+----------+----------------------+------------+--------------+");
                break;
            } else {
                System.out.println("No student name found! Please search again.");
            }
        }
    }

    /**
     * Updates or deletes a student based on their ID. Prompts the user for
     * actions to update the student details or delete the student from the
     * list.
     */
    public void updateAndDelete() {
        String id = ce.inputId();
        String indexId = searchStudent(id);
        if (indexId != null) {
            int[] numbersId = Arrays.stream(indexId.trim().split("\\s+"))
                    .mapToInt(Integer::parseInt)
                    .toArray();
            while (true) {
                int index = ce.inputIndex() - 1;
                if (index < students.size() && Arrays.stream(numbersId).anyMatch(n -> n == index)) {
                    Student s = students.get(index);
                    String choice = ce.choice("Update (U) or Delete (D)? ", "Please enter the correct format!", true);
                    if (choice.equalsIgnoreCase("U")) {
                        while (true) {
                            String semester = ce.inputSemester();
                            if (!checkSemester(semester, id)) {
                                String course = ce.inputNameCourse();
                                if (browserStudent(id, semester, course)) {
                                    System.out.println("This ID has registered this " + course + " in the semester:" + semester);
                                    System.out.println("Please enter again!");
                                } else {
                                    s.setSemester(semester);
                                    s.setNameCourse(course);
                                    System.out.println("Update students successfully!");
                                    break;
                                }
                            } else {
                                System.out.println("Signed up all the course of this semester, please select another semester.");
                            }
                        }
                    } else if (choice.equalsIgnoreCase("D")) {
                        students.remove(s);
                        System.out.println("Delete success: " + s);
                    }
                    String option = ce.choice("Continue (N) or Exit (E)? ", "Please enter the correct format!", false);
                    if (option.equalsIgnoreCase("N")) {
                        indexId = searchStudent(id);
                        if (indexId != null) {
                            numbersId = Arrays.stream(indexId.trim().split("\\s+"))
                                    .mapToInt(Integer::parseInt)
                                    .toArray();
                        } else {
                            System.out.println("No input ID found. ");
                            return;
                        }
                    } else if (option.equalsIgnoreCase("E")) {
                        System.out.println("Exited!");
                        return;
                    }
                } else {
                    System.out.println("Please enter the correct index !");
                }
            }
        } else {
            System.out.println("No input ID found. ");
        }
    }

    /**
     * Searches for a student by their ID in the list of students. If found,
     * prints the position of the student in the list and returns their
     * index(es).
     *
     * @param id The ID of the student to search for.
     * @return A string containing the index(es) of the student in the list,
     * separated by spaces if multiple matches exist. Returns {@code null} if no
     * student with the given ID is found.
     */
    public String searchStudent(String id) {
        StringBuilder reIndex = new StringBuilder();

        List<Student> matched = new ArrayList<>();
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                matched.add(s);
            }
        }

        if (matched.isEmpty()) {
            System.out.println("No student found with ID: " + id);
            return null;
        }
        int maxNameLength = matched.stream()
                .mapToInt(s -> s.getNameStudent().length())
                .max()
                .orElse(25);

        int nameWidth = Math.max(maxNameLength + 5, 25);
        int totalWidth = 5 + 10 + nameWidth + 10 + 9 + 6;
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < totalWidth; i++) {
            line.append('-');
        }

        System.out.println(line.toString());
        System.out.printf("|%-5s|%-10s|%-" + nameWidth + "s|%-10s|%-9s|\n", "No.", "ID", "Name", "Semester", "Course");
        System.out.println(line.toString());

        int index = 1;
        for (Student s : matched) {
            System.out.printf("|%5d|%-10s|%-" + nameWidth + "s|%-10s|%-9s|\n",
                    index++, s.getId(), s.getNameStudent(), s.getSemester(), s.getNameCourse());
            reIndex.append(students.indexOf(s)).append(" ");
        }
        System.out.println(line.toString());
        return reIndex.toString().trim();
    }

    /**
     * Prints the table of students in a formatted way.
     */
    public void printTable() {
        if (students.isEmpty()) {
            System.out.println("No student data to display.");
            return;
        }

        int maxNameLength = students.stream()
                .mapToInt(s -> s.getNameStudent().length())
                .max().orElse(25);

        int nameWidth = Math.max(maxNameLength + 5, 25);

        int totalWidth = 5 + 10 + nameWidth + 10 + 9 + 6;
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < totalWidth; i++) {
            line.append('-');
        }

        System.out.println(line.toString());
        System.out.printf("|%-5s|%-10s|%-" + nameWidth + "s|%-10s|%-9s|\n", "No.", "ID", "Name", "Semester", "Course");
        System.out.println(line.toString());

        int index = 1;
        for (Student s : students) {
            System.out.printf("|%5d|%-10s|%-" + nameWidth + "s|%-10s|%-9s|\n",
                    index++, s.getId(), s.getNameStudent(), s.getSemester(), s.getNameCourse());
        }
        System.out.println(line.toString());
    }

    /**
     * Generates a report of students, showing the total count of each
     * student-course combination.
     */
    public void report() {
        if (students.isEmpty()) {
            System.out.println("No student data to display.");
            return;
        }

        Map<String, Integer> courseCount = new HashMap<>();
        for (Student s : students) {
            String key = s.getId() + " - " + s.getNameStudent() + " - " + s.getNameCourse();
            courseCount.put(key, courseCount.getOrDefault(key, 0) + 1);
        }

        int maxNameLength = courseCount.keySet().stream()
                .mapToInt(key -> key.split(" - ")[1].length())
                .max().orElse(25);

        int nameWidth = Math.max(maxNameLength + 5, 25);
        int totalWidth = 5 + 10 + nameWidth + 8 + 16 + 6;
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < totalWidth; i++) {
            line.append('-');
        }

        System.out.println();
        System.out.println(line.toString());
        System.out.printf("| %-3s | %-8s | %-" + nameWidth + "s | %-6s | %-14s |%n", "No.", "ID", "Student Name", "Course", "Total Courses");
        System.out.println(line.toString());

        int index = 1;
        for (Map.Entry<String, Integer> entry : courseCount.entrySet()) {
            String[] parts = entry.getKey().split(" - ");
            System.out.printf("| %3d | %-8s | %-" + nameWidth + "s | %-6s | %14d |%n",
                    index++, parts[0], parts[1], parts[2], entry.getValue());
        }

        System.out.println(line.toString());
    }

    /**
     * Checks if a student with the given ID, semester, and course already
     * exists in the list.
     *
     * @param id The student's ID.
     * @param semester The semester as an integer.
     * @param course The course name.
     * @return true if a student with the same ID, semester, and course exists;
     * otherwise, false.
     */
    public boolean browserStudent(String id, String semester, String course) {
        for (Student s : students) {
            if (s.getId().equals(id) && s.getSemester().equals(semester) && s.getNameCourse().equals(course)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if all required courses (Java, .NET, C/C++) are present in the
     * given semester.
     *
     * @param semester The semester to check.
     * @param id The student ID registers that semester.
     * @return true if all three courses exist in the semester, false otherwise.
     */
    public boolean checkSemester(String semester, String id) {
        boolean hasJava = false, hasDotNet = false, hasCCpp = false;
        for (Student student : students) {
            if (student.getSemester().equalsIgnoreCase(semester) && student.getId().equalsIgnoreCase(id)) {
                switch (student.getNameCourse()) {
                    case "Java":
                        hasJava = true;
                        break;
                    case ".Net":
                        hasDotNet = true;
                        break;
                    case "C/C++":
                        hasCCpp = true;
                        break;
                }
            }
        }
        return hasJava && hasDotNet && hasCCpp;
    }

    /**
     * Check if the student ID exists on the list. If any, return that ID. If
     * not, return the error message.
     *
     * @param id Student ID needs to check.
     * @return student if found, or Null if not existed.
     */
    public Student checkId(String id) {
        for (Student st : students) {
            if (st.getId().equals(id)) {
                return st;
            }
        }
        return null;
    }

    /**
     * Check whether the student list is empty or not.
     *
     * @return True if the list of empty students, on the contrary, returns
     * False.
     */
    public boolean checkIsEmpty() {
        return students.isEmpty();
    }

    /**
     * Checks if the list of students has reached the limit (10) and prompts the
     * user to proceed or cancel.
     *
     * @return True if continuing, false if canceled.
     */
    public boolean checkList() {
        if (students.size() >= 10) {
            System.out.print("Do you want to order now (Y/N)?");
            while (true) {
                String choice = sc.nextLine().toLowerCase().trim();
                switch (choice) {
                    case "y": // Continue with the program
                        return true;
                    case "n": // Exit method
                        System.out.println("Cancellation of students!");
                        return false;
                    default:
                        System.out.println("Please enter the correct format!");
                }
            }
        }
        return true;
    }

    public void loadStudentsFromFile(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            students.clear();
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String id = parts[0].trim();
                    String name = parts[1].trim();
                    String semester = parts[2].trim();
                    String course = parts[3].trim();
                    students.add(new Student(id, name, semester, course));
                }
            }

        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    /**
     * Displays a menu to the user for various student management operations.
     * Options include creating, searching, updating, deleting, and generating
     * reports.
     */
    public void menu() {
        int count = 0;
        while (true) {
            System.out.println("-----WELCOME TO STUDENT MANAGEMENT-----");
            System.out.println("1. Create");
            System.out.println("2. Find and Sort");
            System.out.println("3. Update/Delete");
            System.out.println("4. Report");
            System.out.println("5. Exit");
            System.out.println("6. Print sample");
            int choice = ce.add("          Please choose: ", "Pleaase enter correct format!");
            switch (choice) {
                case 1:
                    createStudent();
                    break;
                case 2:
                    if (checkIsEmpty()) {
                        System.out.println("List of students are empty!");
                        break;
                    }
                    searchAndSort();
                    break;
                case 3:
                    if (checkIsEmpty()) {
                        System.out.println("List of students are empty!");
                        break;
                    }
                    updateAndDelete();
                    break;
                case 4:
                    if (checkIsEmpty()) {
                        loadStudentsFromFile("student.txt");
                    }
                    report();
                    break;
                case 5: {
                    System.out.println("Exiting...");
                    return;
                }
                case 6:
                    if (checkIsEmpty()) {
                        loadStudentsFromFile("infor.txt");
                        System.out.println("Sample loaded:");
                        for (Student s : students) {
                            
                        }
                    } else {
                        System.out.println("The list already contains students. Do not load sample.");
                    }
                    printTable();
                    break;
                default:
                    System.out.println("Invalid choice, please choose from 1 - 6. Try again.");
            }
        }
    }
}
