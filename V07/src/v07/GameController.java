/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package v07;

import java.util.Scanner;

/**
 * V07 - Game guess integer.
 *
 * @author QUYENTTTCE200993 Controls the flow of the game, manages user input,
 * and prints game summary.
 */
public class GameController {

    private final Scanner sc = new Scanner(System.in);

    /**
     * Main loop to start and control the game.
     */
    public void startGame() {
        int entryMin = getInt("Please enter min value the scope of hunting: ");
        int entryMax;

        // Ensure maximum is greater than minimum
        do {
            entryMax = getInt("Please enter max value the scope of hunting: ");
            if (entryMax <= entryMin) {
                System.out.println("Max must be greater than min.");
            }
        } while (entryMax <= entryMin);

        HuntingGames game = new HuntingGames(entryMax, entryMin);
        boolean playAgain;
        int turn = 0;

        // Loop to play multiple rounds
        do {
            turn++;
            game.setTotalGames();
            game.creatingNumberToHunt();
            int hunts = 0;
            int prey;

            System.out.println("Turn " + turn + ": The prey is from " + game.getMin() + " to " + game.getMaximum());

            // Player keeps guessing until the correct number is found
            do {
                System.out.println("Hunt #" + (hunts + 1));
                prey = getInt("Please enter the prey you want to hunt: ");
                hunts++;
                game.setTotalHunting();
                game.clue(prey);
            } while (prey != game.getNumberBePrey());

            game.updateHighScore(hunts, turn);
            game.listBestGames(turn, hunts);
            System.out.println("Congratulations! You captured the prey after " + hunts + " hunting.");

            playAgain = getYesNo("Do you want to hunt again? Y/N");
        } while (playAgain);

        // Show game summary
        printSummary(game);
    }

    /**
     * Prompts user for a valid integer.
     *
     * @param prompt Message shown to the user
     * @return Valid integer entered by the user
     */
    private int getInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = sc.nextLine().trim();
                if (input.isEmpty()) {
                    System.out.println("Input cannot be empty.");
                    continue;
                }
                return Integer.parseInt(input);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    /**
     * Prompts user for a Yes/No response.
     *
     * @param prompt Message to display
     * @return true if user responds with yes, false otherwise
     */
    private boolean getYesNo(String prompt) {
        System.out.println(prompt);
        while (true) {
            String input = sc.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) {
                return true;
            }
            if (input.equals("n") || input.equals("no")) {
                return false;
            }
            System.out.println("Invalid selection. Please enter Y or N.");
        }
    }

    /**
     * Prints the final game summary including statistics and best performances.
     *
     * @param game The game instance from which to retrieve stats
     */
    private void printSummary(HuntingGames game) {
        System.out.println("----- GAMES SUMMARY -----");
        System.out.println("Total Game Turns: " + game.getTotalGames());
        System.out.println("Total Hunts: " + game.getTotalHunting());
        System.out.println("Average Hunt per Turn: " + game.getAverageHunt());
        System.out.println("----- Best Games -----");
        game.displayListBestGames();
    }
}
