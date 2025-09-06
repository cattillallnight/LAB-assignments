/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package v04;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

/**
 * V04 - Simple Slot Machine. Demonstrates basic use of randomness and file
 * saving in Java.
 *
 * @author QUYENTTTCE200993
 */
public final class SlotMachineGame {

    private final String saveFile = "save.txt";
    private double playFee = 0.25;
    private final double rewardTwoMatch = 0.50;
    private final double rewardThreeMatch = 10.00;
    private final double rewardTripleSeven = 15.00;

    private double currentBalance;  // Player's current balance
    private final Random random = new Random();

    /**
     * Gets the current balance.
     *
     * @return current balance
     */
    public double getCurrentBalance() {
        return currentBalance;
    }

    /**
     * Sets the current balance.
     *
     * @param balance the new balance
     */
    public void setCurrentBalance(double balance) {
        this.currentBalance = balance;
    }

    /**
     * Gets the fee per play.
     *
     * @return the fee per play
     */
    public double getPlayFee() {
        return playFee;
    }

    /**
     * Sets the cost per play.
     *
     * @param playFee the new play cost
     */
    public void setPlayFee(double playFee) {
        this.playFee = playFee;
    }

    /**
     * Constructor. Loads saved balance or starts with default $10.00.
     */
    public SlotMachineGame() {
        currentBalance = loadBalanceFromFile();
    }

    /**
     * Loads the saved game balance from a file.
     *
     * @return the balance read from the file, or 10.00 if there's an error
     */
    public double loadBalanceFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(saveFile))) {
            double loaded = Double.parseDouble(reader.readLine());
            if (loaded <= 0) {
                System.out.println("The saved balance was invalid or zero. Resetting to $10.00.");
                return 10.00;
            }
            return loaded;
        } catch (Exception e) {
            System.out.println("Could not load saved game, error: " + e.getMessage());
            System.out.println("Starting with default $10.00.");
            return 10.00;
        }
    }

    /**
     * Saves the current balance to file.
     */
    public void saveBalanceToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(saveFile))) {
            writer.println(currentBalance);
            System.out.println("Your current balance has been saved successfully.");
        } catch (IOException e) {
            System.out.println("Unable to save your game at this time.");
        }
    }

    /**
     * Prints a thank-you message and displays the final balance when player
     * cashes out.
     */
    public void exitGame() {
        System.out.printf("Thanks for playing! Your final balance is $%.2f.\n", currentBalance);
    }

    /**
     * Simulates playing the slot machine: subtracts cost, generates random
     * digits, and awards based on result.
     */
    public void play() {
        if (currentBalance < playFee) {
            System.out.println("Insufficient balance to play. Ending the game.");
            return;
        }

        currentBalance -= playFee; // Deduct play fee

        int reel1 = random.nextInt(10); // Random digit from 0 to 9
        int reel2 = random.nextInt(10);
        int reel3 = random.nextInt(10);

        System.out.printf("Slot result: %d %d %d\n", reel1, reel2, reel3); // Display slot numbers

        if (reel1 == 7 && reel2 == 7 && reel3 == 7) {
            currentBalance += rewardTripleSeven;
            System.out.println("Lucky Sevens! You win $15.00!");
        } else if (reel1 == reel2 && reel2 == reel3) {
            currentBalance += rewardThreeMatch;
            System.out.println("Jackpot! You matched all three and win $10.00!");
        } else if (reel1 == reel2 || reel1 == reel3 || reel2 == reel3) {
            currentBalance += rewardTwoMatch;
            System.out.println("Nice! You matched two digits and win $0.50.");
        } else {
            System.out.println("No match. Better luck next time!");
        }

        System.out.printf("Your current balance is $%.2f\n", currentBalance);
    }
}
