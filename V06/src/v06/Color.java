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
public enum Color {
    WHITE, YELLOW, ORANGE, GREEN, BLUE, PURPLE, PINK, RED, BROWN, NO_COLOR;

    /**
     * Searches for a color by its name prefix.
     *
     * @param color The prefix of the color name to search for.
     * @param availableColors
     * @return The full color name if found, otherwise null.
     */
    public static String getColor(String color, String[] availableColors) {
        // Iterate through the availableColors array to find a color that starts with the given 'color' string
        for (String c : availableColors) {
            if (c.startsWith(color)) {
                return c;
            }
        }
        // If no matching color is found, check whether 'color' is a prefix of "NO_COLOR"
        for (String c : availableColors) {
            if ("NO_COLOR".startsWith(color)) {
                return "NO_COLOR";
            }
        }
        return null;
    }
}
