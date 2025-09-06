package s07;

import java.util.ArrayList;

/**
 * S07 - Check student’s data format.
 *
 * This class manages a list of students and provides functionalities to add
 * students, check if the list is empty, and calculate the percentage of
 * students by grade type (A, B, C, D).
 *
 * @author QUYENTTTCE200993
 */
public class StudentManagement {

    // List to store student objects
    private ArrayList<Student> students = new ArrayList<>();

    /**
     * Checks if the list of students is empty. If empty, throws an Exception to
     * notify the user.
     *
     * @throws Exception when the student list is empty.
     */
    public void testListStudent() throws Exception {
        if (students.isEmpty()) {
            throw new Exception("Management list of students is empty, please enter the information to perform the next step!");
        }
    }

    /**
     * Creates a new Student object with the provided information.
     *
     * @param name Name of the student.
     * @param classes The student's class name.
     * @param maths Mathematics score.
     * @param chemistry Chemistry score.
     * @param physics Physics score.
     * @return A new Student object.
     */
    public Student createStudent(String name, String classes, double maths, double chemistry, double physics) {
        return new Student(name, classes, maths, chemistry, physics);
    }

    /**
     * Adds a new student to the students list using the given information.
     *
     * @param name Name of the student.
     * @param classes The student's class name.
     * @param maths Mathematics score.
     * @param chemistry Chemistry score.
     * @param physics Physics score.
     */
    public void listStudent(String name, String classes, double maths, double chemistry, double physics) {
        students.add(createStudent(name, classes, maths, chemistry, physics));
    }

    /**
     * Calculates the percentage of students according to their grade types (A,
     * B, C, D). This version uses separate counters for each grade type instead
     * of a map.
     *
     * @return A formatted string containing the percentage of students in each
     * grade category.
     */
    public String getPercentTypeStudent() {
        int total = students.size();
        int a = 0, b = 0, c = 0, d = 0;

        // Count number of each type
        for (Student s : students) {
            String type = s.getType();
            if (type.equals("A")) {
                a++;
            } else if (type.equals("B")) {
                b++;
            } else if (type.equals("C")) {
                c++;
            } else if (type.equals("D")) {
                d++;
            }
        }

        // Avoid division by zero
        if (total == 0) {
            return "-------- Classification Info -----\nA: 0.00%\nB: 0.00%\nC: 0.00%\nD: 0.00%\n";
        }

        // Create result string
        String result = "-------- Classification Info -----\n";
        result += "A: " + String.format("%.2f", a * 100.0 / total) + "%\n";
        result += "B: " + String.format("%.2f", b * 100.0 / total) + "%\n";
        result += "C: " + String.format("%.2f", c * 100.0 / total) + "%\n";
        result += "D: " + String.format("%.2f", d * 100.0 / total) + "%\n";

        return result;
    }

    /**
     * Prints all students' information and the classification percentages.
     */
    public void print() {
        int count = 1;
        for (Student student : students) {
            System.out.println("------ Student" + count + " Info ------");
            System.out.println(student);
            count++;
        }
        System.out.println(getPercentTypeStudent());
    }
}
