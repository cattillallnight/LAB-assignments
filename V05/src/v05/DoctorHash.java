/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package v05;

import java.util.ArrayList;

/**
 * V05 - Doctor Manager
 *
 * @author QUYENTTTCE200993
 */
public class DoctorHash {

    CheckInput ci = new CheckInput(); // Utility class for handling and validating user input
    ArrayList<Doctor> doctors = new ArrayList<>(); // List to store all doctor records

    /**
     * Adds a new doctor to the list after checking for duplicate ID. Prompts
     * user for doctor details (ID, name, specialization, availability).
     */
    public void addDoctor() {
        while (true) {
            String idDoc = ci.idDoctor();
            if (findDoctor(idDoc) != null) {
                System.out.println("Duplicate ID. Please enter a different ID!");
            } else {
                String name = ci.nameDoctor();
                String specialization = ci.specializationDoctor();
                int availability = ci.availabilityDoctor();
                doctors.add(new Doctor(idDoc, name, specialization, availability));
                System.out.println("Doctor added successfully!");
                return;
            }
        }
    }

    /**
     * Updates the information of an existing doctor by ID. Allows updating
     * name, specialization, or availability.
     */
    public void updateDoctor() {
        System.out.println("Current Doctor List:");
        printTable();
        while (true) {
            String idDoc = ci.idDoctor();
            Doctor doc = findDoctor(idDoc);
            if (doc == null) {
                System.out.println("Doctor with ID " + idDoc + " not found. Please try again.");
            } else {
                System.out.println("Updating Doctor: " + doc);
                System.out.println("What would you like to update?");
                System.out.println("1 - Name");
                System.out.println("2 - Specialization");
                System.out.println("3 - Availability");
                System.out.print("Enter your choice: ");
                int option = ci.option();
                switch (option) {
                    case 1:
                        doc.setName(ci.nameDoctor());
                        break;
                    case 2:
                        doc.setSpecialization(ci.specializationDoctor());
                        break;
                    case 3:
                        doc.setAvailability(ci.availabilityDoctor());
                        break;
                    default:
                        System.out.println("Invalid option. Must be from 1 - 3");
                        break;
                }
                System.out.println("Doctor updated successfully!");
                return;
            }
        }
    }

    /**
     * Deletes a doctor from the list by ID. If found, removes the doctor and
     * shows updated list.
     */
    public void deleteDoctor() {
        System.out.println("Current Doctor List:");
        printTable();
        String idDoc = ci.idDoctor();
        Doctor doc = findDoctor(idDoc);
        if (doc == null) {
            System.out.println("Doctor with ID " + idDoc + " not found.");
        } else {
            doctors.remove(doc);
            System.out.println("Doctor deleted successfully!");
            if (checkIsEmpty()) {
                System.out.println("No doctors remaining in the list.");
            } else {
                System.out.println("Table after deletion:");
                printTable();
            }
        }
    }

    /**
     * Searches for doctors by checking if the input keyword matches any field:
     * ID, name, specialization, or availability. Displays all matching results
     * in a formatted table.
     */
    public void searchDoctor() {
        String search = ci.inputSearch().toLowerCase().trim();
        boolean found = false;
        printHeader();
        int index = 1;
        for (Doctor doc : doctors) {
            if (doc.getId().toLowerCase().contains(search)
                    || doc.getName().toLowerCase().contains(search)
                    || doc.getSpecialization().toLowerCase().contains(search)
                    || String.valueOf(doc.getAvailability()).contains(search)) {
                printDoctor(doc, index++);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Do not find the right results.");
        } else {
            printFooter();
        }
    }

    /**
     * Finds a doctor by their ID.
     *
     * @param id The doctor ID to search for.
     * @return Doctor object if found, otherwise null.
     */
    public Doctor findDoctor(String id) {
        for (Doctor doc : doctors) {
            if (doc.getId().equalsIgnoreCase(id)) {
                return doc;
            }
        }
        return null;
    }

    /**
     * Checks if the doctor list is empty.
     *
     * @return true if list is empty, false otherwise.
     */
    public boolean checkIsEmpty() {
        return doctors.isEmpty();
    }

    /**
     * Prints the full doctor list in table format.
     */
    public void printTable() {
        if (checkIsEmpty()) {
            System.out.println("No doctors remaining in the list.");
            return;
        }
        printHeader();
        int index = 1;
        for (Doctor doc : doctors) {
            printDoctor(doc, index++);
        }
        printFooter();
    }

    /**
     * Prints table header.
     */
    private void printHeader() {
        System.out.printf("+-----+------------+--------------------------+----------------------+----------------+\n");
        System.out.printf("| %-3s |  %-10s| %-25s|  %-20s|  %-14s|\n", "No.", "ID", "Name", "Specialization", "Availability");
        System.out.println("+-----+------------+--------------------------+----------------------+----------------+");
    }

    /**
     * Prints a single doctor's info in table row format.
     *
     * @param doc The doctor object to print.
     * @param index Row number.
     */
    private void printDoctor(Doctor doc, int index) {
        System.out.printf("|%5d|  %-10s| %-25s|  %-20s|%14s  |\n",
                index, doc.getId(), doc.getName(), doc.getSpecialization(), doc.getAvailability());
    }

    /**
     * Prints table footer.
     */
    private void printFooter() {
        System.out.println("+-----+------------+--------------------------+----------------------+----------------+");
    }
}
