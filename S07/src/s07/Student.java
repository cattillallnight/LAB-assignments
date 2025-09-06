/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package s07;

/**
 * S07 - Check student’s data format.
 *
 * @author QUYENTTTCE200993
 */
public class Student {

    private String name;
    private String classRoom;
    private double math;
    private double physical;
    private double chemistry;
    private double average;
    private String type;

    /**
     * Constructor initiates Student object with input information
     *
     * @param name Student's information name enter from keyboard.
     * @param classRoom Student's information class enter from keyboard.
     * @param math Student's information point math enter from keyboard.
     * @param physical Student's information mark physical enter from keyboard.
     * @param chemistry Student's information mark chemistry enter from
     * keyboard.
     */
    public Student(String name, String classRoom, double math, double physical, double chemistry) {
        this.name = name;
        this.classRoom = classRoom;
        this.math = math;
        this.physical = physical;
        this.chemistry = chemistry;
        this.average = (math + chemistry + physical) / 3.0;
        this.type = classifyStudent(this.average);
    }

    /**
     * Getter method to get student's classroom information.
     *
     * @return name of the student's class.
     */
    public String getClassRoom() {
        return classRoom;
    }

    /**
     * Setter method to update student's classrooms.
     *
     * @param classRoom Name of the new classroom.
     */
    public void setClassRoom(String classRoom) {
        this.classRoom = classRoom;
    }

    /**
     * Getter method to get student's math scores.
     *
     * @return value of math points.
     */
    public double getMath() {
        return math;
    }

    /**
     * Setter method to update student's math subject scores.
     *
     * @param math new score of Math.
     */
    public void setMath(double math) {
        this.math = math;
    }

    /**
     * Getter method to get student's physical scores.
     *
     * @return value of physical points.
     */
    public double getPhysical() {
        return physical;
    }

    /**
     * Setter method to update student's physical subject scores.
     *
     * @param physical new score of Physics.
     */
    public void setPhysical(double physical) {
        this.physical = physical;
    }

    /**
     * Getter method to get student's chemistry scores.
     *
     * @return value of chemistry points.
     */
    public double getChemistry() {
        return chemistry;
    }

    /**
     * Setter method to update student's chemistry points.
     *
     * @param chemistry New score of Chemistry.
     */
    public void setChemistry(double chemistry) {
        this.chemistry = chemistry;
    }

    /**
     * Get Student's average.
     *
     * @return Average of Student.
     */
    public double getAverage() {
        return average;
    }

    /**
     * Receive student ratings.
     *
     * @return Type of Student.
     */
    public String getType() {
        return type;
    }

    /**
     * The method of classifying students is based on the average score
     *
     * @param average The average score after being calculated.
     * @return classfyStudent String "A","B","C","D".
     */
    private String classifyStudent(double average) {//sai
        if (average > 7.5) {
            return "A";
        } else if (average >= 6) {
            return "B";
        } else if (average >= 4) {
            return "C";
        } else {
            return "D";
        }
    }

    /**
     * Overwrite toString method to display student information.
     *
     * @return toString String
     */
    @Override
    public String toString() {
        return "Name: " + name + "\n"
                + "Classes: " + classRoom + "\n"
                + "AVG: " + String.format("%.2f", average) + "\n"
                + "Type: " + type;
    }

}
