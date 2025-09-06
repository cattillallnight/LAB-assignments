/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s03;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * S03 - English – English dictionary
 *
 * @author QUYENTTTCE200993
 */
public class DictionaryManager {

    private String word, meaning, search;
    private List<String> wordList = new ArrayList<>();
    private List<String> meaningList = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    /**
     * Default constructor.
     */
    public DictionaryManager() {
        loadAllData();
    }

    /**
     * Gets the current word
     *
     * @return the word
     */
    public String getWord() {
        return word;
    }

    /**
     * Sets the current word
     *
     * @param word the word to set
     */
    public void setWord(String word) {
        this.word = word;
    }

    /**
     * Gets the current meaning
     *
     * @return the meaning
     */
    public String getMeaning() {
        return meaning;
    }

    /**
     * Sets the current meaning
     *
     * @param meaning the meaning to set
     */
    public void setMeaning(String meaning) {
        this.meaning = meaning;
    }

    /**
     * Adds a new word and its meaning to the dictionary after validating
     * inputs.
     */
    public void addNewWord() {
        while (true) {
            System.out.print("Enter a new word: ");
            word = sc.nextLine().trim(); // Read and trim the user input

            // Check if the input contains only letters
            if (word.matches("[a-zA-Z]+")) {
                // Check if the word already exists in the dictionary
                if (isWordExist(word)) {
                    System.out.println("This word is already present in the dictionary.");
                    return; // Exit the method if the word exists
                }
                break; // Valid word, proceed to next step
            }

            System.out.println("Only letters are allowed. Please try again.");
        }

        while (true) {
            System.out.print("Meaning: ");
            meaning = sc.nextLine().trim(); // Read and trim the user input

            // Check if the meaning is not empty and contains only letters and one space between words
            if (!meaning.isEmpty() && meaning.matches("^[a-zA-Z]+( [a-zA-Z]+)*$")) {
                break; // Valid meaning, proceed to process the word
            }

            System.out.println("Meaning must contain only letters and one space between words. Please try again.");
        }

        // Add the new word and its meaning to the dictionary
        processWord(word, meaning, false);
    }

    /**
     * Checks if a word exists in the dictionary
     *
     * @param wordToCheck the word to check
     * @return true if word exists, false otherwise
     */
    private boolean isWordExist(String wordToCheck) {
        // Iterate through each word in the existing word list
        for (String existingWord : wordList) {
            // Compare words ignoring case differences
            if (existingWord.equalsIgnoreCase(wordToCheck)) {
                return true; // Word found in the dictionary
            }
        }
        return false; // Word not found in the dictionary
    }

    /**
     * Processes word operations (add/update)
     *
     * @param word the word to process
     * @param meaning the meaning of the word
     * @param isUpdate true for update, false for add
     */
    public void processWord(String word, String meaning, boolean isUpdate) {
        int index = -1;

        // Find the index of the word in the wordList (case-insensitive)
        for (int i = 0; i < wordList.size(); i++) {
            if (wordList.get(i).equalsIgnoreCase(word)) {
                index = i;
                break;
            }
        }

        if (isUpdate) {
            // If updating, check if the word exists
            if (index != -1) { //word exists
                // Update the meaning at the found index
                meaningList.set(index, meaning); //update word in meaningList
                saveAllData(); // Save changes to persistent storage
                System.out.println("Word updated successfully!");
            } else {
                // Word not found, cannot update
                System.out.println("Cannot update. Word not found.");
            }
        } else {
            // If adding a new word, ensure it does not already exist
            if (index == -1) { //word does not already exist
                wordList.add(word);       // Add new word
                meaningList.add(meaning); // Add corresponding meaning
                saveAllData();            // Save changes
                System.out.println("New word added successfully!");
            } else {
                // Word already exists, cannot add duplicate
                System.out.println("This word already exists. Cannot add.");
            }
        }
    }

    /**
     * Edits an existing word in the dictionary.
     */
    public void updateWord() {
        while (true) {
            System.out.print("Enter a word to update: ");
            String wordToUpdate = sc.nextLine().trim();  // Read user input and trim spaces

            // Validate that the word contains only alphabet characters
            if (!wordToUpdate.matches("[a-zA-Z]+")) {
                System.out.println("Error: Only alphabet characters are accepted.");
                continue; // Ask again if validation fails
            }

            // Check if the word exists in the dictionary
            if (!isWordExist(wordToUpdate)) {
                System.out.println("Error: Word not found in the dictionary.");
                continue; // Ask again if the word does not exist
            }

            // Prompt for the new meaning of the word
            while (true) {
                System.out.print("Meaning: ");
                meaning = sc.nextLine().trim();

                // Ensure the meaning is not empty
                if (!meaning.isEmpty() && meaning.matches("^[a-zA-Z]+( [a-zA-Z]+)*$")) {
                    break; // Valid meaning, proceed to process the word
                }

                System.out.println("Error: Meaning cannot be empty.");
            }

            // Update the word with the new meaning
            processWord(wordToUpdate, meaning, true);
            break; // Exit the outer loop after successful update
        }
    }

    /**
     * Searches for a word in the dictionary and displays its meaning. It
     * performs both exact and partial (substring) matches.
     */
    public void searchWord() {
        while (true) {
            System.out.print("Enter a word to look up: ");
            search = sc.nextLine().trim().toLowerCase();

            if (!search.matches("[a-zA-Z]+")) {
                System.out.println("Only alphabet characters are allowed. Please try again.");
                continue;
            }
            break;
        }

        // Variables to store exact match result (if found)
        String exactWord = null;
        String exactMeaning = null;

        // Lists to store partial match results
        List<String> similarWords = new ArrayList<>();
        List<String> similarMeanings = new ArrayList<>();

        // Loop through the word list to search for matches
        for (int i = 0; i < wordList.size(); i++) {
            String currentWord = wordList.get(i).toLowerCase();

            // Check for exact match (case-insensitive)
            if (search.equals(currentWord)) {
                exactWord = wordList.get(i);
                exactMeaning = meaningList.get(i);

                break; // Stop searching once exact match is found
            } // If no exact match found yet, check for partial match
            else if (currentWord.contains(search)) {
                similarWords.add(wordList.get(i));
                similarMeanings.add(meaningList.get(i));
            }
        }

        // Display exact match result if found
        if (exactWord != null) {
            System.out.println("Result:");
            System.out.println("Word: " + exactWord);
            System.out.println("Meaning: " + exactMeaning);
            System.out.println("------------------------");
        } // If no exact match, show partial match results (if any)
        else if (!similarWords.isEmpty()) {
            System.out.println("Similar words found:");
            for (int i = 0; i < similarWords.size(); i++) {
                System.out.println("Word: " + similarWords.get(i));
                System.out.println("Meaning: " + similarMeanings.get(i));
                System.out.println("------------------------");
            }
        } // If no matches at all
        else {
            System.out.println("No match found for: " + search);
        }
    }

    /**
     * Loads all words and their meanings from data files categorized by initial
     * letters.
     */
    private void loadAllData() {
        for (char c = 'a'; c <= 'z'; c++) {
            Path indexPath = Paths.get(c + "_index.dat");
            Path meaningPath = Paths.get(c + "_meaning.dat");

            if (Files.exists(indexPath) && Files.exists(meaningPath)) {
                try {
                    wordList.addAll(Files.readAllLines(indexPath));
                    meaningList.addAll(Files.readAllLines(meaningPath));
                } catch (IOException e) {
                    System.out.println("Failed to load data for letter: " + c); //Permission denied or invalid path
                }
            }
        }
    }

    /**
     * Saves all words and their meanings into separate data files categorized
     * by initial letters.
     */
    private void saveAllData() {
        for (char c = 'a'; c <= 'z'; c++) {
            List<String> wordsForChar = new ArrayList<>();
            List<String> meaningsForChar = new ArrayList<>();

            for (int i = 0; i < wordList.size(); i++) {
                if (Character.toLowerCase(wordList.get(i).charAt(0)) == c) {
                    wordsForChar.add(wordList.get(i));
                    meaningsForChar.add(meaningList.get(i));
                }
            }

            if (!wordsForChar.isEmpty()) {
                try {
                    Files.write(Paths.get(c + "_index.dat"), wordsForChar);
                    Files.write(Paths.get(c + "_meaning.dat"), meaningsForChar);
                } catch (IOException e) {
                    System.out.println("Failed to save data for letter: " + c);  //Permission denied or invalid path
                }
            }
        }
    }
}
