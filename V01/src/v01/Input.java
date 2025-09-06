/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package v01;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

/**
 * V01 - Simulate ATM’s operation
 *
 * @author QuyenTTTCE200993
 */
public class Input {

    private Scanner sc = new Scanner(System.in);

    public int inputChoice(String msg, String errorMsg, int min, int max) {
        int n;
        while (true) {
            try {
                System.out.print(msg);
                n = Integer.parseInt(sc.nextLine().trim());
                if (n >= min && n <= max) {
                    return n;
                }
            } catch (NumberFormatException e) {
                // Continue loop
            }
            System.out.println(errorMsg);
        }
    }

    public String inputAccount(String msg, String errorMsg, boolean isAccount) {
        System.out.print(msg);
        while (true) {
            String input = sc.nextLine().trim();
            if (isAccount && input.matches("\\d{14}")) {
                return input;
            }
            if (!isAccount && input.matches("\\d{6}")) {
                return input;
            }
            System.out.print(errorMsg);
        }
    }

    public String inputName() {
        System.out.print("--Enter full name: ");
        while (true) {
            String name = sc.nextLine().trim();
            if (name.matches("[A-Za-z]+( [A-Za-z]+)+")) {
                return capitalize(name);
            }
            System.out.print("Invalid. Please enter at least two words using letters only: ");
        }
    }

    public String capitalize(String name) {
        String[] parts = name.toLowerCase().split(" ");
        StringBuilder result = new StringBuilder();
        for (String part : parts) {
            result.append(Character.toUpperCase(part.charAt(0))).append(part.substring(1)).append(" ");
        }
        return result.toString().trim();
    }

    public double inputMoney(String msg, String errorMsg) {
        double amt;
        while (true) {
            try {
                System.out.print(msg);
                amt = Double.parseDouble(sc.nextLine().trim());
                if (amt > 0) {
                    return amt;
                }
            } catch (NumberFormatException e) {
                // Ignore
            }
            System.out.println(errorMsg);
        }
    }

    public String inputCurrency() {
        Set<String> valid = new HashSet<>(Arrays.asList("USD", "VND", "YEN"));
        System.out.print("--Enter currency (USD/VND/YEN): ");
        while (true) {
            String curr = sc.nextLine().trim().toUpperCase();
            if (valid.contains(curr)) {
                return curr;
            }
            System.out.print("Invalid currency. Try again (USD/VND/YEN): ");
        }
    }
}
