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
public enum Day {
    SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY;

    /**
     * Searches for a full day name from the provided list of available days,
     * based on a given prefix (e.g. "m" → "MONDAY").
     *
     * @param prefix The input prefix to search for (case-insensitive and
     * expected in uppercase).
     * @param availableDays The list of allowed day names for the current
     * context (e.g. car sale days).
     * @return The full day name if a match is found, otherwise null.
     */
    public static String getDay(String prefix, String[] availableDays) {
        for (String d : availableDays) {
            if (d.startsWith(prefix)) {
                return d;
            }
        }
        return null;
    }
}
