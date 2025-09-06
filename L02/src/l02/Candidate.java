/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package l02;

import java.time.LocalDate;

/**
 * L02 - Java console program to manage Candidates of company. This abstract
 * class represents a general Candidate and contains common fields and behavior.
 * Subclasses like ExperienceCandidate, FresherCandidate, and InternCandidate
 * extend this class.
 *
 * @author QUYENTTTCE200993
 */
public abstract class Candidate {

// === FIELDS ===
// Unique candidate ID (e.g., AB123456)
    private String candidateID;

// First name of the candidate
    private String firstName;

// Last name of the candidate
    private String lastName;

// Year of birth
    private int birthDate;

// Residential address
    private String address;

// Phone number (starts with 0, 10–11 digits)
    private String phone;

// Email address (must be in valid format)
    private String email;

// Candidate type: "0" = Experience, "1" = Fresher, "2" = Intern
    private String candidateType;

// Current year used for validation
    protected static final int CURRENT_YEAR = LocalDate.now().getYear();

    // === CONSTRUCTOR ===
    /**
     * Initializes a new Candidate with shared information.
     *
     * @param candidateID Unique ID for the candidate
     * @param firstName First name
     * @param lastName Last name
     * @param birthDate Year of birth
     * @param address Address
     * @param phone Phone number
     * @param email Email address
     * @param candidateType Candidate type (0 = Experience, 1 = Fresher, 2 =
     * Intern)
     */
    public Candidate(String candidateID, String firstName, String lastName, int birthDate,
            String address, String phone, String email, int candidateType) {
        this.candidateID = candidateID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.candidateType = String.valueOf(candidateType);
    }

    // === GETTERS ===
    /**
     * Gets the candidate's ID.
     *
     * @return Candidate ID as string.
     */
    public String getCandidateID() {
        return candidateID;
    }

    /**
     * Gets the candidate's first name.
     *
     * @return First name.
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Gets the candidate's last name.
     *
     * @return Last name.
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Gets the candidate's year of birth.
     *
     * @return Birth year.
     */
    public int getBirthDate() {
        return birthDate;
    }

    /**
     * Gets the candidate's address.
     *
     * @return Address.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Gets the candidate's phone number.
     *
     * @return Phone number as string.
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Gets the candidate's email.
     *
     * @return Email address.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Gets the candidate's type.
     *
     * @return Candidate type ("0", "1", or "2").
     */
    public String getCandidateType() {
        return candidateType;
    }

    /**
     * Returns the full name of the candidate in format "FirstName LastName".
     *
     * @return Full name as a string.
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }

    // === SETTERS ===
    /**
     * Sets the candidate's ID.
     *
     * @param candidateID New candidate ID.
     */
    public void setCandidateID(String candidateID) {
        this.candidateID = candidateID;
    }

    /**
     * Sets the candidate's first name.
     *
     * @param firstName New first name.
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Sets the candidate's last name.
     *
     * @param lastName New last name.
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Sets the candidate's year of birth.
     *
     * @param birthDate New birth year.
     */
    public void setBirthDate(int birthDate) {
        this.birthDate = birthDate;
    }

    /**
     * Sets the candidate's address.
     *
     * @param address New address.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Sets the candidate's phone number.
     *
     * @param phone New phone number.
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * Sets the candidate's email.
     *
     * @param email New email address.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Sets the candidate's type.
     *
     * @param candidateType New candidate type as string.
     */
    public void setCandidateType(String candidateType) {
        this.candidateType = candidateType;
    }

    // === FORMATTED DISPLAY ===
    /**
     * Returns a formatted string representing candidate information in table
     * row format. Used for displaying candidate lists.
     *
     * @param i Row index (used as serial number)
     * @return Formatted table row string of candidate information.
     */
    public String toString(int i) {
        return String.format("|%3d|%-12s|%-20s|%10d|%-50s|%10s|%-45s|%6s|\n",
                i, getCandidateID(), getFullName(), getBirthDate(), getAddress(), getPhone(), getEmail(), getCandidateType());
    }

    // === SHARED INPUT METHOD ===
    /**
     * Collects shared candidate information from the user, including ID, name,
     * birth year, address, phone, and email. Validates format and uniqueness as
     * needed. Used by subclasses to avoid duplicating input code.
     *
     * @param type Candidate type (0 = Experience, 1 = Fresher, 2 = Intern)
     * @return An anonymous subclass of Candidate with base fields initialized.
     */
    public static Candidate getBaseInfo(int type) {
        // Input and validate candidate ID
        String candidateID = MyLib.getCandidateID(
                "Candidate ID: ",
                "Please enter ID again (Format must start with 2 uppercase letters and 6 digits): ",
                "This ID already exists. Please enter a different ID.");

        // Input and validate names
        String firstName = MyLib.getCharInput("First Name: ",
                "Input must only contain letters and single spaces between words");
        String lastName = MyLib.getCharInput("Last Name: ",
                "Input must only contain letters and single spaces between words");

        // Input and validate year of birth
        int yob;
        while (true) {
            try {
                yob = MyLib.getInputNumber(
                        "Birth Date: ",
                        "Birth year must be a positive integer between 1900 and " + CURRENT_YEAR,
                        1900, CURRENT_YEAR);

                switch (type) {
                    case 0:
                        ExperienceCandidate.checkYob(yob);
                        break;
                    case 1:
                        FresherCandidate.checkYob(yob);
                        break;
                    case 2:
                        InternCandidate.checkYob(yob);
                        break;
                }
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        // Input and validate address
        String address = MyLib.getAddress("Address: ",
                "Input must only contain letters, numbers, spaces, ',', '-', '/'. Example: 111, Ninh Kieu, Can Tho");

        // Input and validate phone
        String phone = MyLib.getPhone("Phone number: ",
                "Phone number must be 10 or 11 digits, start with 0, and contain only numbers",
                "This phone number already exists. Please enter a different phone number.");

        // Input and validate email
        String email = MyLib.getEmail("Email: ",
                "The input must follow this form <account>@<domain>.x. Account: 6–30 characters, domain: at least 2.",
                "This email already exists. Please enter a different email.");

        // Return anonymous object with initialized shared fields
        return new Candidate(candidateID, firstName, lastName, yob, address, phone, email, type) {
        };
    }
}
