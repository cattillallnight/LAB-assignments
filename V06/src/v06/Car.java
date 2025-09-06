/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package v06;

/**
 * V06 - Car Showroom
 *
 * @author QUYENTTTCE200993
 */
public enum Car {
    AUDI(new String[]{"WHITE", "YELLOW", "ORANGE", "NO_COLOR"}, new int[]{5500, 3000, 4500}, new String[]{"FRIDAY", "SUNDAY", "MONDAY"}),
    MERCEDES(new String[]{"GREEN", "BLUE", "PURPLE", "NO_COLOR"}, new int[]{5000, 6000, 8500}, new String[]{"TUESDAY", "SATURDAY", "WEDNESDAY"}),
    BMW(new String[]{"PINK", "RED", "BROWN", "NO_COLOR"}, new int[]{2500, 3000, 3500}, new String[]{"MONDAY", "SUNDAY", "THURSDAY"});
    private final int[] prices;
    private final String[] colors;
    private final String[] days;

    /**
     * Constructor for the Car class. Initializes the car's available colors,
     * prices, and days of sale.
     *
     * @param colors Array of available car colors.
     * @param prices Array of car prices.
     * @param days Array of days when the car is sold.
     */
    Car(String[] colors, int[] prices, String[] days) {
        this.colors = colors;
        this.prices = prices;
        this.days = days;
    }

    /**
     * Retrieves the prices of the car.
     *
     * @return An array of car prices.
     */
    public int[] getPrices() {
        return prices;
    }

    /**
     * Retrieves the available colors of the car.
     *
     * @return An array of car colors.
     */
    public String[] getColors() {
        return colors;
    }

    /**
     * Retrieves the days when the car is sold.
     *
     * @return An array of days of sale.
     */
    public String[] getDaySells() {
        return days;
    }

    /**
     * Searches for a car by its name prefix.
     *
     * @param car The prefix of the car name to search for.
     * @return The full car name if found, otherwise null.
     */
    public static String getCar(String car) {
        // Iterate through all car values.
        for (Car c : Car.values()) {
            String carToReturn = c.name();
            if (carToReturn.startsWith(car)) {
                return carToReturn;
            }
        }

        return null;
    }
}
