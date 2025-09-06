/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package l02;

import java.time.LocalDate;

/**
 * L02 - Java console program to manage Candidates of company. Represents an
 * InternCandidate with additional attributes for major, semester, and
 * university.
 *
 * @author QUYENTTTCE200993
 */
public class InternCandidate extends Candidate {

    // === FIELDS ===
    private String majors; // Student's field of study or major
    private int semester; // Current semester the student is enrolled in
    private String universityName; // Name of the university the student attends

    private static final int CURRENT_YEAR = LocalDate.now().getYear(); // Gets the current year from the system
    private static final int MIN_AGE = 18; // Minimum acceptable age for a student
    private static final int MAX_AGE = 23; // Maximum acceptable age for a student
    private static final int MIN_YEAR = CURRENT_YEAR - MAX_AGE; // Earliest birth year allowed
    private static final int MAX_YEAR = CURRENT_YEAR - MIN_AGE; // Latest birth year allowed

    // === CONSTRUCTOR ===
    /**
     * Constructs an InternCandidate instance with complete details.
     *
     * @param candidateID Unique candidate ID
     * @param firstName First name
     * @param lastName Last name
     * @param birthDate Year of birth
     * @param address Residential address
     * @param phone Contact number
     * @param email Email address
     * @param majors Major field of study
     * @param semester Current semester (1–12)
     * @param universityName University or institution name
     * @param candidateType Candidate type (2 for Intern)
     */
    public InternCandidate(String candidateID, String firstName, String lastName, int birthDate,
            String address, String phone, String email,
            String majors, int semester, String universityName, int candidateType) {
        super(candidateID, firstName, lastName, birthDate, address, phone, email, candidateType);
        this.majors = majors;
        this.semester = semester;
        this.universityName = universityName;
    }

    // === GETTERS ===
    /**
     * Gets the candidate's major field of study.
     *
     * @return Major
     */
    public String getMajors() {
        return majors;
    }

    /**
     * Gets the candidate's current semester.
     *
     * @return Semester
     */
    public int getSemester() {
        return semester;
    }

    /**
     * Gets the candidate's university name.
     *
     * @return University name
     */
    public String getUniversityName() {
        return universityName;
    }

    // === SETTERS ===
    /**
     * Sets the candidate's major field.
     *
     * @param majors Major to set
     */
    public void setMajors(String majors) {
        this.majors = majors;
    }

    /**
     * Sets the current semester.
     *
     * @param semester Semester to set (1–12)
     */
    public void setSemester(int semester) {
        this.semester = semester;
    }

    /**
     * Sets the university name.
     *
     * @param universityName University name to set
     */
    public void setUniversityName(String universityName) {
        this.universityName = universityName;
    }

    // === VALIDATION ===
    /**
     * Validates the year of birth for intern candidates. Interns must be
     * between 18 and 23 years old.
     *
     * @param year Year of birth to check
     * @throws IllegalArgumentException if age is out of range
     */
    public static void checkYob(int year) throws IllegalArgumentException {
        int age = CURRENT_YEAR - year;
        if (age < MIN_AGE || age > MAX_AGE) {
            throw new IllegalArgumentException(String.format(
                    "Intern candidate age must be between %d and %d (birth year between %d and %d). "
                    + "Provided birth year: %d (age: %d).",
                    MIN_AGE, MAX_AGE, MIN_YEAR, MAX_YEAR, year, age));
        }
    }

    // === TO STRING ===
    /**
     * Returns a formatted string representing the intern candidate's
     * information. Used for tabular display.
     *
     * @return A formatted table row of intern data
     */
    @Override
    public String toString() {
        return String.format("|%-12s|%-20s|%10d|%-50s|%10s|%-45s|%-20s|%8d|%-20s|%6s|\n",
                getCandidateID(), getFullName(), getBirthDate(), getAddress(),
                getPhone(), getEmail(), majors, semester, universityName, getCandidateType());
    }

    // === INPUT METHOD ===
    /**
     * Handles input specific to intern candidates and creates an
     * InternCandidate object. Includes input for majors, semester, and
     * university name.
     *
     * @return A fully initialized InternCandidate
     */
    public static InternCandidate inputCandidate() {
        Candidate base = Candidate.getBaseInfo(2); // Shared input: ID, name, contact, etc.

        // Input major field of study
        String majors = MyLib.getCharInput("Majors: ", "Input must contain only letters and spaces.");

        // Input semester (1–12)
        int semester = MyLib.getInputNumber("Semester (1–12): ", "Input must be between 1 and 12", 1, 12);

        // Input university name
        String universityName = MyLib.getCharInput("University name: ", "Input must contain only letters and spaces.");

        // Return a new InternCandidate object with full information
        return new InternCandidate(
                base.getCandidateID(), base.getFirstName(), base.getLastName(),
                base.getBirthDate(), base.getAddress(), base.getPhone(), base.getEmail(),
                majors, semester, universityName, 2
        );
    }
}
