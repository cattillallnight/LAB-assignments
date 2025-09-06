/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package v03;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * V03 - File program handling FileHandler - A utility class for handling basic
 * file and directory operations.
 *
 * @author QUYENTTTCE200993
 */
public class FileHandler {

    // Stores the files found that are larger than a specified size
    private final List<File> largeFiles = new ArrayList<>();

    /**
     * Validates whether the given path exists in the file system.
     *
     * @param path The path to a file or directory.
     * @throws Exception If the path does not exist.
     */
    public void validatePath(String path) throws Exception {
        File file = new File(path);
        if (!file.exists()) {
            throw new Exception("Error: The specified path does not exist. Please check: " + path);
        }
    }

    /**
     * Returns the type of the given path.
     *
     * @param path The file system path to check.
     * @return A string indicating whether it is a file, directory, or unknown.
     */
    public String getPathType(String path) {
        File file = new File(path);
        if (file.isFile()) {
            return "file";
        } else if (file.isDirectory()) {
            return "directory";
        } else {
            return "Unknown path type";
        }
    }

    /**
     * Lists all Java source files (.java) in the specified directory and prints
     * them to the console.
     *
     * @param path The directory to search.
     * @throws Exception If the directory is invalid or inaccessible.
     */
    public void listJavaFiles(String path) throws Exception {
        File directory = ensureDirectory(path);

        if (directory.listFiles() == null) {
            throw new Exception("Error: Unable to read contents of the directory.");
        }

        int count = 0;
        for (File file : directory.listFiles(file -> file.isFile() && file.getName().endsWith(".java"))) {
            System.out.println(file.getName());
            count++;
        }

        System.out.println("Found " + count + " .java file(s).");
    }

    /**
     * Searches for files larger than the specified size in KB and stores them
     * in the global list.
     *
     * @param path The directory to scan.
     * @param sizeKB Minimum size in kilobytes.
     * @throws Exception If the path is invalid or not a directory.
     */
    public void findFilesLargerThan(String path, int sizeKB) throws Exception {
        File directory = ensureDirectory(path);

        largeFiles.clear();

        if (directory.listFiles() != null) {
            largeFiles.addAll(Arrays.asList(directory.listFiles(file -> file.isFile() && file.length() > sizeKB * 1024)));
        }
    }

    /**
     * Returns the list of large files found by findFilesLargerThan().
     *
     * @return List of large files.
     */
    public List<File> getLargeFiles() {
        return largeFiles;
    }

    /**
     * Appends a line of text to an existing file.
     *
     * @param path The file path.
     * @param content The text to append.
     * @return true if the write was successful.
     * @throws Exception If the file is not writable.
     */
    public boolean appendTextToFile(String path, String content) throws Exception {
        File file = ensureWritableFile(path);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
            writer.write(content);
            writer.newLine();
        }

        return true;
    }

    /**
     * Counts the total number of words in a file.
     *
     * @param path The path to the file.
     * @return The word count.
     * @throws Exception If the file cannot be read.
     */
    public int countWordsInFile(String path) throws Exception {
        File file = ensureReadableFile(path);
        int wordCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    String[] words = trimmed.split("\\s+");
                    wordCount += words.length;
                }
            }
        }

        return wordCount;
    }

    /**
     * Validates that the given path is a directory and is accessible.
     *
     * @param path The directory path.
     * @return File object for the directory.
     * @throws Exception If the directory is invalid or inaccessible.
     */
    private File ensureDirectory(String path) throws Exception {
        File dir = new File(path);
        if (!dir.exists() || !dir.isDirectory()) {
            throw new Exception("Error: Not a valid directory - " + path);
        }
        return dir;
    }

    /**
     * Validates that the given path is a writable file.
     *
     * @param path The file path.
     * @return File object for the file.
     * @throws Exception If the file is not writable.
     */
    private File ensureWritableFile(String path) throws Exception {
        File file = new File(path);
        if (!file.exists() || !file.isFile() || !file.canWrite()) {
            throw new Exception("Error: Cannot write to file - " + path);
        }
        return file;
    }

    /**
     * Validates that the given path is a readable file.
     *
     * @param path The file path.
     * @return File object for the file.
     * @throws Exception If the file is not readable.
     */
    private File ensureReadableFile(String path) throws Exception {
        File file = new File(path);
        if (!file.exists() || !file.isFile() || !file.canRead()) {
            throw new Exception("Error: Cannot read file - " + path);
        }
        return file;
    }
}
