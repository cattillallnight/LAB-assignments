/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package l02;

import java.time.LocalDate;
import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.*;
import java.util.List;

/**
 * L02 - Java console program to manage Candidates of company. This class
 * represents information of overall candidate.
 *
 * @author QUYENTTTCE200993
 */
public class CandidateManagement {

    // List of experienced candidates
    private final ArrayList<ExperienceCandidate> expCdd = new ArrayList<>();

// List of fresher candidates
    private final ArrayList<FresherCandidate> freCdd = new ArrayList<>();

// List of intern candidates
    private final ArrayList<InternCandidate> intCdd = new ArrayList<>();

// Utility class for input handling and validation
    private final MyLib myLib = new MyLib();

// Current year used for age and graduation calculations
    private final int currentYear = LocalDate.now().getYear();

// Header for displaying experienced candidates
    private final String exHeader = "===========EXPERIENCE CANDIDATE============\n";

// Header for displaying fresher candidates
    private final String freHeader = "===========FRESHER CANDIDATE==============\n";

// Header for displaying intern candidates
    private final String inHeader = "===========INTERN CANDIDATE==============\n";

    /**
     * Launches the candidate management system with menu-driven interface.
     */
    public void start() {
        try {
            while (true) {
                System.out.println("CANDIDATE MANAGEMENT SYSTEM");
                System.out.println("1. Experience");
                System.out.println("2. Fresher");
                System.out.println("3. Internship");
                System.out.println("4. Searching");
                System.out.println("5. Load candidates from file");
                System.out.println("6. Exit\n");

                int option = myLib.getInputNumber(
                        "Please choose: ",
                        "The choice must be between 1 and 6", 1, 6);

                switch (option) {
                    case 1:
                    case 2:
                    case 3:
                        do {
                            addCandidate(option - 1);
                            System.out.println("Candidate created successfully!");
                        } while (myLib.getChoice("Do you want to add another? (Y/N): ", "Please enter 'Y' or 'N'."));
                        System.out.println(showFullList());
                        break;
                    case 4:
                        if (expCdd.isEmpty() && freCdd.isEmpty() && intCdd.isEmpty()) {
                            System.out.println("List of candidates is empty. Please add candidates first.\n");
                            break;
                        }
                        System.out.println(showListName());
                        String keyword = myLib.getCharInput(
                                "Input Candidate name (First name or Last name): ",
                                "Input must contain only letters and spaces!");
                        int type = myLib.getInputNumber(
                                "Input type of candidate (0: Experience, 1: Fresher, 2: Intern): ",
                                "Type must be between 0 and 2.", 0, 2);
                        System.out.println(searching(keyword.toLowerCase(), type));
                        break;
                    case 5:
                        loadFromFile();
                        System.out.println("Load successful!\n");
                        break;
                    case 6:
                        System.out.println("Program exited. Goodbye!");
                        return;
                }
            }

        } catch (Exception ex) {
            System.out.println("An error occurred: " + ex.getMessage());
        }
    }

    /**
     * Adds a new candidate of a specified type and saves to file.
     *
     * @param type 0 = Experience, 1 = Fresher, 2 = Intern
     */
    public void addCandidate(int type) {
        Candidate candidate = null;
        switch (type) {
            case 0:
                candidate = ExperienceCandidate.inputCandidate();
                expCdd.add((ExperienceCandidate) candidate);
                break;
            case 1:
                candidate = FresherCandidate.inputCandidate();
                freCdd.add((FresherCandidate) candidate);
                break;
            case 2:
                candidate = InternCandidate.inputCandidate();
                intCdd.add((InternCandidate) candidate);
                break;
        }
        saveCandidateToFile(candidate);
        System.out.println("Candidate created and saved successfully!");
    }

    /**
     * Shows all candidate names grouped by type.
     *
     * @return Formatted string of candidate names
     */
    public String showListName() {
        StringBuilder result = new StringBuilder("List of candidates:\n");
        result.append(expCdd.isEmpty() ? exHeader + " List is empty.\n" : showCandidates(expCdd, exHeader));
        result.append(freCdd.isEmpty() ? freHeader + " List is empty.\n" : showCandidates(freCdd, freHeader));
        result.append(intCdd.isEmpty() ? inHeader + " List is empty.\n" : showCandidates(intCdd, inHeader));
        return result.toString();
    }

    /**
     * Displays candidates of a specific list with header.
     *
     * @param candidates List of candidates
     * @param header Section header
     * @return String listing names
     */
    public String showCandidates(ArrayList<? extends Candidate> candidates, String header) {
        if (candidates.isEmpty()) {
            return header + " List is empty.\n";
        }
        StringBuilder result = new StringBuilder(header);
        for (Candidate candidate : candidates) {
            result.append(candidate.getFullName()).append("\n");
        }
        return result.toString();
    }

    /**
     * Repeats a string multiple times.
     *
     * @param s The string to repeat (e.g. "-")
     * @param count Number of times to repeat
     * @return A string consisting of s repeated count times
     */
    private String repeat(String s, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(s);
        }
        return sb.toString();
    }

    /**
     * Builds a simple table with basic candidate information.
     *
     * @param candidates List of candidates to display
     * @return Formatted table string
     */
    private String buildSimpleTable(List<? extends Candidate> candidates) {
        if (candidates.isEmpty()) {
            return "No candidates found.\n";
        }

        // Dynamic width calculations
        int maxNameLength = "Fullname".length();
        int maxAddressLength = "Address".length();
        int maxEmailLength = "Email".length();
        for (Candidate c : candidates) {
            maxNameLength = Math.max(maxNameLength, c.getFullName().length());
            maxAddressLength = Math.max(maxAddressLength, c.getAddress().length());
            maxEmailLength = Math.max(maxEmailLength, c.getEmail().length());
        }

        // Fixed widths for other columns
        int noWidth = 4, birthWidth = 10, phoneWidth = 12, typeWidth = 4;

        // Build format string
        String rowFormat = "| %" + noWidth + "s | %-" + maxNameLength + "s | %"
                + birthWidth + "s | %-" + maxAddressLength + "s | %-" + phoneWidth + "s | %-" + maxEmailLength + "s | %"
                + typeWidth + "s |\n";

        // Header/footer border
        String line = "+"
                + repeat("-", noWidth + 2) + "+"
                + repeat("-", maxNameLength + 2) + "+"
                + repeat("-", birthWidth + 2) + "+"
                + repeat("-", maxAddressLength + 2) + "+"
                + repeat("-", phoneWidth + 2) + "+"
                + repeat("-", maxEmailLength + 2) + "+"
                + repeat("-", typeWidth + 2) + "+\n";

        StringBuilder result = new StringBuilder();
        result.append(line);
        result.append(String.format(rowFormat, "No.", "Fullname", "Birthdate", "Address", "Phone", "Email", "Type"));
        result.append(line);

        int no = 1;
        for (Candidate c : candidates) {
            result.append(String.format(rowFormat,
                    no++, c.getFullName(), c.getBirthDate(), c.getAddress(),
                    c.getPhone(), c.getEmail(), c.getCandidateType()));
        }

        result.append(line);
        return result.toString();
    }

    /**
     * Searches for candidates by name and type.
     *
     * @param keyWord The keyword to search
     * @param searchType The type of candidate (0, 1, or 2)
     * @return Matching candidates in table format
     */
    public String searching(String keyWord, int searchType) {
        ArrayList<? extends Candidate> list;
        switch (searchType) {
            case 0:
                list = expCdd;
                break;
            case 1:
                list = freCdd;
                break;
            case 2:
                list = intCdd;
                break;
            default:
                return "Invalid candidate type. Please choose option above.\n";
        }

        ArrayList<Candidate> matches = new ArrayList<>();
        for (Candidate c : list) {
            if (c.getFullName().toLowerCase().contains(keyWord)) {
                matches.add(c);
            }
        }

        if (matches.isEmpty()) {
            return "No candidates found.\n";
        }

        StringBuilder result = new StringBuilder("The candidates found:\n");
        result.append(buildSimpleTable(matches));
        return result.toString();
    }

    /**
     * Displays the full details of all candidates.
     *
     * @return Formatted candidate information
     */
    public String showFullList() {
        StringBuilder result = new StringBuilder();
        if (expCdd.isEmpty() && freCdd.isEmpty() && intCdd.isEmpty()) {
            result.append("List of candidate is empty.\n");
        } else {
            result.append("List of candidate:\n");
            if (!expCdd.isEmpty()) {
                result.append(exHeader);
                result.append(buildSimpleTable(expCdd));
            }
            if (!freCdd.isEmpty()) {
                result.append(freHeader);
                result.append(buildSimpleTable(freCdd));
            }
            if (!intCdd.isEmpty()) {
                result.append(inHeader);
                result.append(buildSimpleTable(intCdd));
            }
        }
        return result.toString();
    }

    /**
     * Saves a candidate to file (input.txt) in a structured format.
     *
     * @param c Candidate to save
     */
    private void saveCandidateToFile(Candidate c) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("input.txt", true))) {
            StringBuilder sb = new StringBuilder();
            sb.append(c.getCandidateType()).append("|")
                    .append(c.getCandidateID()).append("|")
                    .append(c.getFirstName()).append("|")
                    .append(c.getLastName()).append("|")
                    .append(c.getBirthDate()).append("|")
                    .append(c.getAddress()).append("|")
                    .append(c.getPhone()).append("|")
                    .append(c.getEmail());
            if (c instanceof ExperienceCandidate) {
                ExperienceCandidate e = (ExperienceCandidate) c;
                sb.append("|").append(e.getExpInYear()).append("|").append(e.getProSkill());
            } else if (c instanceof FresherCandidate) {
                FresherCandidate f = (FresherCandidate) c;
                sb.append("|").append(f.getGraduationDate()).append("|").append(f.getGraduationRank()).append("|").append(f.getEducation());
            } else if (c instanceof InternCandidate) {
                InternCandidate i = (InternCandidate) c;
                sb.append("|").append(i.getMajors()).append("|").append(i.getSemester()).append("|").append(i.getUniversityName());
            }
            writer.write(sb.toString());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error saving to file: " + e.getMessage());
        }
    }

    /**
     * Loads candidate data from input.txt and populates the candidate lists.
     */
    public void loadFromFile() {
        File file = new File("input.txt");
        if (!file.exists()) {
            System.out.println("No saved candidates found.");
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length < 8) {
                    continue;
                }
                int type = Integer.parseInt(parts[0]);
                String id = parts[1], first = parts[2], last = parts[3];
                int birth = Integer.parseInt(parts[4]);
                String address = parts[5], phone = parts[6], email = parts[7];
                switch (type) {
                    case 0:
                        if (parts.length >= 10) {
                            int exp = Integer.parseInt(parts[8]);
                            String skill = parts[9];
                            expCdd.add(new ExperienceCandidate(id, first, last, birth, address, phone, email, exp, skill, type));
                            MyLib.addExistingData(id, email, phone);
                        }
                        break;
                    case 1:
                        if (parts.length >= 11) {
                            int grad = Integer.parseInt(parts[8]);
                            String rank = parts[9], edu = parts[10];
                            freCdd.add(new FresherCandidate(id, first, last, birth, address, phone, email, grad, rank, edu, type));
                            MyLib.addExistingData(id, email, phone);
                        }
                        break;
                    case 2:
                        if (parts.length >= 11) {
                            String major = parts[8], university = parts[10];
                            int semester = Integer.parseInt(parts[9]);
                            intCdd.add(new InternCandidate(id, first, last, birth, address, phone, email, major, semester, university, type));
                            MyLib.addExistingData(id, email, phone);
                        }
                        break;
                    default:
                        System.out.println("Unknown candidate type: " + type);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
