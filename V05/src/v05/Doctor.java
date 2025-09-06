/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package v05;

/**
 * V05 - Doctor Manager Represents a Doctor with basic professional information.
 *
 * @author QUYENTTTCE200993
 */
public class Doctor {

    // Unique identifier for the doctor (e.g., "D001")
    private String id;

    // Full name of the doctor
    private String name;

    // The medical specialty of the doctor (e.g., "Cardiologist", "Neurologist")
    private String specialization;

    // The number of available working hours or slots (e.g., number of shifts per week)
    private int availability;

    /**
     * Constructs a Doctor object with the given details.
     *
     * @param id Unique identifier for the doctor
     * @param name Doctor's name
     * @param specialization Doctor's area of expertise
     * @param availability Number of available working hours or shifts
     */
    public Doctor(String id, String name, String specialization, int availability) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.availability = availability;
    }

    /**
     * Retrieves the unique identifier of the doctor.
     *
     * @return The doctor's ID as a string.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the unique identifier for the doctor.
     *
     * @param id The new ID to be assigned to the doctor.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Retrieves the doctor's name.
     *
     * @return The name of the doctor as a string.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the doctor.
     *
     * @param name The new name to be assigned to the doctor.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the doctor's specialization.
     *
     * @return The doctor's specialization as a string.
     */
    public String getSpecialization() {
        return specialization;
    }

    /**
     * Sets the doctor's specialization.
     *
     * @param specialization The new specialization to be assigned to the
     * doctor.
     */
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    /**
     * Retrieves the doctor's availability.
     *
     * @return The number of available working hours or shifts.
     */
    public int getAvailability() {
        return availability;
    }

    /**
     * Sets the doctor's availability.
     *
     * @param availability The new number of available working hours or shifts.
     */
    public void setAvailability(int availability) {
        this.availability = availability;
    }

    /**
     * Returns the doctor's information in a formatted string. The format
     * includes the doctor's code, name, specialization, and availability.
     *
     * @return the doctor's information in a formatted string.
     */
    @Override
    public String toString() {
        return String.format("| %-10s | %-20s | %-20s | %14d |", id, name, specialization, availability);
    }
}
