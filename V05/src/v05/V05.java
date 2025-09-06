/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package v05;

import java.util.Scanner;

/**
 * V05 - Doctor Manager
 *
 * @author QUYENTTTCE200993
 */
public class V05 {

    /**
     * The main entry point of the program.
     *
     * @param args the command-line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DoctorHash doc = new DoctorHash();
        do {
            System.out.println("========= Doctor Management ===========");
            System.out.print("1. Add Doctor\n"
                    + "2. Update Doctor\n"
                    + "3. Delete Doctor\n"
                    + "4. Search Doctor\n"
                    + "5. Exit\n"
                    + "6. Show\n"
                    + "Please choose a number: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.println("--- Add Doctor ---");
                    doc.addDoctor();
                    break;
                case "2":
                    System.out.println("--- Update Doctor ---");
                    if (doc.checkIsEmpty()) {
                        System.out.println("Drum list!");
                        break;
                    }
                    doc.updateDoctor();
                    break;
                case "3":
                    System.out.println("--- Delete Doctor ---");
                    if (doc.checkIsEmpty()) {
                        System.out.println("Drum list!");
                        break;
                    }
                    doc.deleteDoctor();
                    break;
                case "4":
                    System.out.println("--- Search Doctor ---");
                    if (doc.checkIsEmpty()) {
                        System.out.println("Drum list!");
                        break;
                    }
                    doc.searchDoctor();
                    break;
                case "5":
                    System.out.println("Thank you for using the system!");
                    return;
                case "6":
                    doc.printTable();
                    break;
                default:
                    System.out.println("Invalid choice! Please enter a number between 1 and 6.");
            }
        } while (true);
    }
}
