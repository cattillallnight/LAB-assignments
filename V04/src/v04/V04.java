/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package v04;

import java.util.Scanner;

/**
 * V04 - Simple Slot Machine. Demonstrates basic use of randomness and file
 * saving in Java.
 *
 * @author QUYENTTTCE200993
 */
public class V04 {

    /**
     * Main class to run the Slot Machine Game.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // For user input
        SlotMachineGame game = new SlotMachineGame(); // Initialize the slot machine game logic

        System.out.printf("Welcome! Your current balance is $%.2f\n", game.getCurrentBalance()); // Show starting balance

        while (true) {
            if (game.getCurrentBalance() < game.getPlayFee()) { // Check if player has enough funds
                System.out.println("You have no more funds to continue. Game over.");
                game.exitGame(); // Exit and do any cleanup
                break;
            }

            System.out.println("\nPlease choose an option:"); // Show menu options
            System.out.println("1) Spin the slot machine");
            System.out.println("2) Save your game progress");
            System.out.println("3) Cash out and exit");

            String option = scanner.nextLine().trim(); // Read user input

            switch (option) {
                case "1":
                    game.play(); // Play the slot machine
                    break;
                case "2":
                    game.saveBalanceToFile(); // Save game progress
                    break;
                case "3":
                    game.exitGame(); // Cash out and exit
                    return;
                default:
                    System.out.println("Invalid input. Please enter 1, 2, or 3."); // Handle invalid input
            }
        }
    }
}
