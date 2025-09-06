/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package l02;

import java.time.LocalDate;

/**
 * L02 - Java console program to manage Candidates of company. This class
 * represents a candidate with work experience.
 *
 * @author QUYENTTTCE200993
 */
public class ExperienceCandidate extends Candidate {

    // === FIELDS ===
    private int expInYear; // Number of years of experience
    private String proSkill; // Professional skill of the individual

    // Constants used for validating age
    private static final int MIN_AGE = 23; // Minimum allowed age for experience candidate
    private static final int MAX_AGE = 65; // Maximum allowed age for experience candidate
    private static final int CURRENT_YEAR = LocalDate.now().getYear(); // Get the current year
    private static final int MIN_YEAR = CURRENT_YEAR - MAX_AGE; // Earliest valid birth year
    private static final int MAX_YEAR = CURRENT_YEAR - MIN_AGE; // Latest valid birth year

    // === CONSTRUCTOR ===
    /**
     * Constructs an ExperienceCandidate with all required information.
     *
     * @param candidateID Candidate's unique ID
     * @param firstName First name
     * @param lastName Last name
     * @param birthDate Year of birth
     * @param address Residential address
     * @param phone Contact phone number
     * @param email Email address
     * @param expInYear Number of years of work experience
     * @param proSkill Main professional skill
     * @param candidateType Candidate type (should be 0 for Experience)
     */
    public ExperienceCandidate(String candidateID, String firstName, String lastName, int birthDate,
            String address, String phone, String email,
            int expInYear, String proSkill, int candidateType) {
        super(candidateID, firstName, lastName, birthDate, address, phone, email, candidateType);
        this.expInYear = expInYear;
        this.proSkill = proSkill;
    }

    // === GETTERS & SETTERS ===
    /**
     * Gets the number of years of work experience.
     *
     * @return Years of work experience
     */
    public int getExpInYear() {
        return expInYear;
    }

    /**
     * Sets the number of years of work experience.
     *
     * @param expInYear New value for experience years
     */
    public void setExpInYear(int expInYear) {
        this.expInYear = expInYear;
    }

    /**
     * Gets the professional skill.
     *
     * @return Professional skill of the candidate
     */
    public String getProSkill() {
        return proSkill;
    }

    /**
     * Sets the professional skill.
     *
     * @param proSkill New value for professional skill
     */
    public void setProSkill(String proSkill) {
        this.proSkill = proSkill;
    }

    // === VALIDATION METHOD ===
    /**
     * Validates whether a given birth year is acceptable for an Experience
     * Candidate (must result in age between 23 and 65).
     *
     * @param year Birth year to validate
     * @throws IllegalArgumentException if the age is out of range
     */
    public static void checkYob(int year) {
        int age = CURRENT_YEAR - year;
        if (age < MIN_AGE || age > MAX_AGE) {
            throw new IllegalArgumentException(String.format(
                    "Experience candidate age must be between %d and %d (birth year between %d and %d). "
                    + "Provided birth year: %d (age: %d).",
                    MIN_AGE, MAX_AGE, MIN_YEAR, MAX_YEAR, year, age
            ));
        }
    }

    // === DISPLAY METHOD ===
    /**
     * Returns a formatted string suitable for console display in a table. Used
     * when listing all experience candidates.
     *
     * @return Candidate details as a formatted string row
     */
    @Override
    public String toString() {
        return String.format("|%-12s|%-20s|%10d|%-50s|%10s|%-45s|%20d|%-25s|%6s|\n",
                getCandidateID(), getFullName(), getBirthDate(), getAddress(),
                getPhone(), getEmail(), expInYear, proSkill, getCandidateType());
    }

    // === INPUT METHOD ===
    /**
     * Handles user input to create a new ExperienceCandidate. Includes
     * validation for birth year and years of experience.
     *
     * @return Fully initialized ExperienceCandidate object
     */
    public static ExperienceCandidate inputCandidate() {
        // Collect shared base info using Candidate's method
        Candidate base = Candidate.getBaseInfo(0);

        // Determine maximum valid experience based on age
        int currentYear = LocalDate.now().getYear();
        int maxExp = currentYear - base.getBirthDate() - 22;

        // Dynamic message for experience year prompt
        String message;
        if (maxExp <= 1) {
            message = "Must be exactly 1 year.";
        } else {
            message = "Must be between 1 and " + maxExp;
        }

        // Prompt user to input valid experience year
        int expYear = MyLib.getInputNumber("Years of Experience: ", message, 1, maxExp);

        // Prompt user to input professional skill
        String proSkill = MyLib.getCharInput(
                "Professional Skill: ",
                "Input must contain only letters and spaces."
        );

        // Return fully initialized experience candidate object
        return new ExperienceCandidate(
                base.getCandidateID(),
                base.getFirstName(),
                base.getLastName(),
                base.getBirthDate(),
                base.getAddress(),
                base.getPhone(),
                base.getEmail(),
                expYear,
                proSkill,
                0
        );
    }
}
