/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package s07;

import java.util.Scanner;

/**
 * S07 - Check student’s data format.
 *
 * @author QUYENTTTCE200993
 */
public class S07 {

    /**
     * The main method to start the program. Instantiates the StudentManagement
     * object, starts the program, and displays the report to user.
     *
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        boolean pass = true;
        do {
            try {
                Scanner sc = new Scanner(System.in);
                StudentManagement st = new StudentManagement(); // Game logic
                CheckInput ci = new CheckInput();
                while (true) // User interface
                {
                    System.out.print("Name: ");
                    String name = ci.inputNameStudent(1);
                    System.out.print("Classes: ");
                    String classRoom = ci.inputClassName(0);
                    double maths = CheckInput.checking("Maths: ", "Please enter again! Input score from 0-10!");
                    double chemistry = CheckInput.checking("chemistry: ", "Please enter again! Input score from 0-10!");
                    double physics = CheckInput.checking("Physics: ", "Please enter again! Input score from 0-10!");
                    st.createStudent(name, classRoom, maths, chemistry, physics);
                    st.listStudent(name, classRoom, maths, chemistry, physics);
                    String choice = CheckInput.choice("Do you want to enter more student information?(Y/N): ", "Please enter correctly as required! (Y/N): ");
                    if (!choice.equalsIgnoreCase("Y")) {
                        break;
                    }
                    st.testListStudent();
                }
                st.getPercentTypeStudent();
                st.print();
                break;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());//If any exception occurs while performing the conversions an error message will be printed.
                pass = false;
            }
        } while (!pass);
    }
}
