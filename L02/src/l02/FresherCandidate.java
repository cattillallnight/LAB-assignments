/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package l02;

import java.time.LocalDate;

/**
 * L02 - Java console program to manage Candidates of company. Represents a
 * Fresher candidate (recent graduate).
 *
 * @author QUYENTTTCE200993
 */
public class FresherCandidate extends Candidate {
// === FIELDS ===

// Year of graduation
    private int graduationDate;

// Academic rank at graduation (e.g., Excellent, Good)
    private String graduationRank;

// Educational institution name
    private String education;

// Minimum age allowed for fresher candidates
    private static final int MIN_AGE = 22;

// Maximum age allowed for fresher candidates
    private static final int MAX_AGE = 25;

// Current year from system time
    private static final int CURRENT_YEAR = LocalDate.now().getYear();

// Earliest valid birth year (based on MAX_AGE)
    private static final int MIN_YEAR = CURRENT_YEAR - MAX_AGE;

// Latest valid birth year (based on MIN_AGE)
    private static final int MAX_YEAR = CURRENT_YEAR - MIN_AGE;

    // === CONSTRUCTOR ===
    /**
     * Constructs a FresherCandidate with all required details.
     *
     * @param candidateID Candidate's unique ID
     * @param firstName First name
     * @param lastName Last name
     * @param birthDate Year of birth
     * @param address Home address
     * @param phone Phone number
     * @param email Email address
     * @param graduationDate Year of graduation
     * @param graduationRank Graduation classification (e.g., Excellent)
     * @param education School or university name
     * @param candidateType Type code (1 for Fresher)
     */
    public FresherCandidate(String candidateID, String firstName, String lastName, int birthDate,
            String address, String phone, String email,
            int graduationDate, String graduationRank, String education, int candidateType) {
        super(candidateID, firstName, lastName, birthDate, address, phone, email, candidateType);
        this.graduationDate = graduationDate;
        this.graduationRank = graduationRank;
        this.education = education;
    }

    // === GETTERS ===
    /**
     * Gets the graduation year.
     *
     * @return Graduation year
     */
    public int getGraduationDate() {
        return graduationDate;
    }

    /**
     * Gets the graduation rank.
     *
     * @return Graduation rank string
     */
    public String getGraduationRank() {
        return graduationRank;
    }

    /**
     * Gets the education (university/school name).
     *
     * @return Education string
     */
    public String getEducation() {
        return education;
    }

    // === SETTERS ===
    /**
     * Sets the graduation year.
     *
     * @param graduationDate Year of graduation to set
     */
    public void setGraduationDate(int graduationDate) {
        this.graduationDate = graduationDate;
    }

    /**
     * Sets the graduation rank.
     *
     * @param graduationRank Academic rank to assign
     */
    public void setGraduationRank(String graduationRank) {
        this.graduationRank = graduationRank;
    }

    /**
     * Sets the name of the educational institution.
     *
     * @param education Name of school/university
     */
    public void setEducation(String education) {
        this.education = education;
    }

    // === VALIDATION ===
    /**
     * Checks whether the birth year is valid for a fresher candidate. Age must
     * be between 22 and 25.
     *
     * @param year Year of birth
     * @throws IllegalArgumentException if age is out of allowed range
     */
    public static void checkYob(int year) throws IllegalArgumentException {
        int age = CURRENT_YEAR - year;
        if (age < MIN_AGE || age > MAX_AGE) {
            throw new IllegalArgumentException(String.format(
                    "Fresher candidate age must be between %d and %d (birth year between %d and %d). "
                    + "Provided birth year: %d (age: %d).",
                    MIN_AGE, MAX_AGE, MIN_YEAR, MAX_YEAR, year, age
            ));
        }
    }

    // === DISPLAY METHOD ===
    /**
     * Displays all candidate information in a table row format.
     *
     * @return Formatted row string
     */
    @Override
    public String toString() {
        return String.format("|%-12s|%-20s|%10d|%-50s|%10s|%-45s|%16d|%-25s|%-20s|%6s|\n",
                getCandidateID(), getFullName(), getBirthDate(), getAddress(),
                getPhone(), getEmail(), graduationDate, graduationRank, education, getCandidateType());
    }

    // === USER INPUT FACTORY METHOD ===
    /**
     * Prompts the user to input details and creates a FresherCandidate.
     * Includes validation for graduation year, rank, and education name.
     *
     * @return New FresherCandidate object
     */
    public static FresherCandidate inputCandidate() {
        // Reuse shared input prompts from Candidate class
        Candidate base = Candidate.getBaseInfo(1);

        int minGradYear = base.getBirthDate() + 22;
        int maxGradYear = LocalDate.now().getYear();

        // Graduation year input
        int gradYear = MyLib.getInputNumber(
                "Graduation year: ",
                "Must be between " + minGradYear + " and " + maxGradYear,
                minGradYear, maxGradYear
        );

        // Input rank using predefined options
        String[] validRanks = {"Excellence", "Good", "Fair", "Poor"};
        String rank = MyLib.getRankOfGraduation(
                "Graduation rank: ",
                "Valid options: Excellence, Good, Fair, Poor",
                validRanks
        );

        // Input education (school/university name)
        String education = MyLib.getCharInput(
                "University name: ",
                "Only letters and spaces allowed"
        );

        // Return completed FresherCandidate object
        return new FresherCandidate(
                base.getCandidateID(), base.getFirstName(), base.getLastName(),
                base.getBirthDate(), base.getAddress(), base.getPhone(), base.getEmail(),
                gradYear, rank, education, 1
        );
    }
}
