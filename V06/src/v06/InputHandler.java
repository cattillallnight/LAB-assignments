/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package v06;

import java.util.Arrays;
import java.util.Scanner;

/**
 * V06 - Car Showroom
 *
 * Handles user interaction for selecting a car, choosing color, entering price,
 * and choosing a purchase day.
 *
 * @author QUYENTTTCE200993
 */
public class InputHandler {

    static Scanner scanner = new Scanner(System.in); // Scanner to receive input from the console

    /**
     * Starts the car selection and purchase process. Prompts the user
     * step-by-step to input car name, color, price, and day. Validates input at
     * each step and shows result if purchase conditions are met.
     */
    public void run() {
        // ===== CAR SELECTION =====
        String car = null;
        do {
            System.out.print("Choose a car name " + Arrays.toString(Car.values()) + ": ");
            String input = scanner.nextLine().trim().toUpperCase();

            // Check for empty input
            if (input.isEmpty()) {
                System.out.println("Error: Car name cannot be empty. Please enter option above.");
                continue;
            }

            // Match prefix with car enum (e.g. "AU" → "AUDI")
            car = Car.getCar(input);
            if (car == null) {
                System.out.println("Error: Invalid car name. Please enter option above.");
            }
        } while (car == null); // Repeat until valid car name is selected

        Car selectedCar = Car.valueOf(car); // Convert valid string to Car enum

        // ===== COLOR SELECTION =====
        String color = null;
        do {
            System.out.print("Available colors: " + Arrays.toString(selectedCar.getColors()) + ": ");
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.isEmpty()) {
                System.out.println("Error: Color cannot be empty. Please enter option above.");
                continue;
            }

            // Match color prefix to actual color name
            color = Color.getColor(input, selectedCar.getColors());
            if (color == null) {
                System.out.println("Error: Invalid color. Please enter option above.");
            }
        } while (color == null);

        // ===== PRICE VALIDATION =====
        int money = -1;
        do {
            System.out.print("Available prices: " + Arrays.toString(selectedCar.getPrices()) + ": ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Error: Price cannot be empty. Please enter a valid price from the available options.");
                continue;
            }

            try {
                money = Integer.parseInt(input); // Parse to number
            } catch (NumberFormatException e) {
                System.out.println("Error: Price must be a valid number.");
                continue;
            }

            // Check if price is in valid list, or discounted for NO_COLOR
            boolean validPrice = false;
            for (int p : selectedCar.getPrices()) {
                if (money == p) {
                    validPrice = true;
                    break;
                }
            }

            if (!validPrice) {
                System.out.println("Error: Please enter a valid price from the available options.");
                money = -1; // Reset if not valid
            }
        } while (money == -1);

        // ===== DAY SELECTION =====
        String day = null;
        do {
            System.out.print("Available days for " + car + ": " + Arrays.toString(selectedCar.getDaySells()) + ": ");
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.isEmpty()) {
                System.out.println("Error: Day cannot be empty. Please enter option above.");
                continue;
            }

            // Match prefix to full day name (within selectedCar's days only)
            day = Day.getDay(input, selectedCar.getDaySells());
            if (day == null) {
                System.out.println("Error: Invalid day. Please enter a valid prefix.");
            }
        } while (day == null);

        // ===== FINAL OUTPUT =====
        System.out.println("\nSell Car");
        System.out.println("Details:");
        System.out.println("Car: " + car);
        System.out.println("Color: " + color);

        if (color.equals("NO_COLOR")) {
            System.out.println("Price: " + (money - 100) + " (Original: " + money + ", Discount: 100)");
        } else {
            System.out.println("Price: " + money);
        }

        System.out.println("Purchase Day: " + day);
    }
}
