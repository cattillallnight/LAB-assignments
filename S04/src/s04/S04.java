/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s04;

import java.io.IOException;
import java.util.Scanner;

/**
 * S04 - A login function uses MD5 encryption for passwords
 *
 * @author QUYENTTTCE200993
 */
public class S04 {

    /**
     * The main method
     *
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        AccountManager manager = new AccountManager();
        Scanner sc = new Scanner(System.in);
        try {
            manager.loadFromFile("accounts.dat");
        } catch (IOException e) {
            System.out.println("Old data not found, starting with new data");
        }

        while (true) {
            System.out.println("============ Login Program =========");
            System.out.println("1. Add User");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Please choose one option: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    manager.addUserInteractive();
                    break;
                case "2":
                    manager.loginInteractive();
                    break;
                case "3":
                    try {
                        manager.saveToFile("accounts.dat");
                        System.out.println("Data saved successfully");
                    } catch (IOException e) {
                        System.out.println("Error saving data: " + e.getMessage());
                    }
                    System.out.println("Exiting program.");
                    return;
                default:
                    System.out.println("Invalid option. Please choose (1 - 3). Try again.");
            }
        }
    }
}
