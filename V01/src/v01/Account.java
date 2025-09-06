/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package v01;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * V01 - Simulate ATM’s operation
 *
 * @author QuyenTTTCE200993
 */
public class Account {

    private String accountNumber;
    private String pin;
    private String name;
    private double balance;
    private String currency;

    public Account(String accountNumber, String pin, String name, double balance, String currency) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.name = name;
        this.balance = balance;
        this.currency = currency;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getPin() {
        return pin;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public String getCurrency() {
        return currency;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Save a transaction to file
    public void saveTransaction(String type, double amount) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("transactions.txt", true))) {
            bw.write(accountNumber + " | " + type + " | " + amount + " " + currency);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error saving transaction.");
        }
    }

    // Update account information in the file
    public void updateAccountFile() {
        try {
            List<String> lines = new ArrayList<>();
            BufferedReader br = new BufferedReader(new FileReader("accounts.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(" \\| ");
                if (data[0].equals(this.accountNumber)) {
                    lines.add(accountNumber + " | " + pin + " | " + name + " | " + balance + " | " + currency);
                } else {
                    lines.add(line);
                }
            }
            br.close();

            BufferedWriter bw = new BufferedWriter(new FileWriter("accounts.txt"));
            for (String l : lines) {
                bw.write(l);
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
            System.out.println("Error updating account file.");
        }
    }
}
