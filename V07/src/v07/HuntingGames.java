/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package v07;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.ThreadLocalRandom;

/**
 * V07 - Game guess integer.
 *
 * @author QUYENTTTCE200993 Manages game logic, prey number generation,
 * statistics, and best game tracking.
 */
class HuntingGames {

    private final ArrayList<Integer> turns = new ArrayList<>();
    private final ArrayList<Integer> hunts = new ArrayList<>();
    private final int maximum;
    private final int min;
    private int numberBePrey;
    private int totalGames;
    private int totalHunting;
    private int bestTurn;
    private int bestGames = Integer.MAX_VALUE;

    /**
     * Constructs a new HuntingGames instance with the specified range.
     *
     * @param maximum The maximum possible prey number (inclusive)
     * @param min The minimum possible prey number (inclusive)
     */
    public HuntingGames(int maximum, int min) {
        this.maximum = maximum;
        this.min = min;
    }

    /**
     * Retrieves the current prey number that the player is trying to guess.
     *
     * @return The prey number
     */
    public int getNumberBePrey() {
        return numberBePrey;
    }

    /**
     * Retrieves the minimum boundary for random prey number generation.
     *
     * @return The minimum value
     */
    public int getMin() {
        return min;
    }

    /**
     * Retrieves the maximum boundary for random prey number generation.
     *
     * @return The maximum value
     */
    public int getMaximum() {
        return maximum;
    }

    /**
     * Retrieves the total number of games that have been played.
     *
     * @return Total games count
     */
    public int getTotalGames() {
        return totalGames;
    }

    /**
     * Retrieves the total number of hunting attempts across all games.
     *
     * @return Total hunting attempts
     */
    public int getTotalHunting() {
        return totalHunting;
    }

    /**
     * Generates a random prey number within the configured range.
     */
    public void creatingNumberToHunt() {
        numberBePrey = ThreadLocalRandom.current().nextInt(min, maximum + 1);
    }

    /**
     * Provides a hint based on the player's guess.
     *
     * @param prey The player's guessed number
     */
    public void clue(int prey) {
        if (numberBePrey > prey) {
            System.out.println("Prey is greater than your guess.");
        } else if (numberBePrey < prey) {
            System.out.println("Prey is smaller than your guess.");
        }
    }

    /**
     * Increments the number of games played.
     */
    public void setTotalGames() {
        totalGames++;
    }

    /**
     * Increments the total number of hunting attempts.
     */
    public void setTotalHunting() {
        totalHunting++;
    }

    /**
     * Updates the best score if current game used fewer guesses.
     *
     * @param hunt Number of guesses in the current game
     * @param turn Turn number of the game
     */
    public void updateHighScore(int hunt, int turn) {
        if (hunt < bestGames) {
            bestGames = hunt;
            bestTurn = turn;
        }
    }

    /**
     * Records best-performing games. Clears old records if current is better.
     *
     * @param turn Current game turn number
     * @param bestGame Number of guesses used in this game
     */
    public void listBestGames(int turn, int bestGame) {
        if (hunts.isEmpty() || bestGame < hunts.get(0)) {
            turns.clear();
            hunts.clear();
            turns.add(turn);
            hunts.add(bestGame);
        } else if (bestGame == hunts.get(0)) {
            turns.add(turn);
            hunts.add(bestGame);
        }
    }

    /**
     * Displays all games with the best (lowest) number of guesses.
     */
    public void displayListBestGames() {
        for (int i = 0; i < turns.size(); i++) {
            System.out.println("Turn: " + turns.get(i) + ", Hunt: " + hunts.get(i));
        }
    }

    /**
     * Computes average number of guesses per game. Rounded to two decimal
     * places for clarity.
     *
     * @return Average guesses per game, or 0.0 if no games played
     */
    public double getAverageHunt() {
        if (totalGames == 0) {
            return 0.0;
        }
        double avg = (double) totalHunting / totalGames;
        return Math.round(avg * 100.0) / 100.0;
    }
}
