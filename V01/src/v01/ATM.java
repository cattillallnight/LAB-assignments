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
import java.util.HashMap;
import java.util.Map;

/**
 * V01 - Simulate ATM’s operation
 *
 * @author QuyenTTTCE200993
 */
public class ATM {

    private Map<String, Account> accounts = new HashMap<>();
    private Input input = new Input();
    private Account currentUser;

    // Load all accounts from file into memory
    private void loadAccounts() {
        accounts.clear();
        try (BufferedReader br = new BufferedReader(new FileReader("accounts.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(" \\| ");
                if (data.length == 5) {
                    Account acc = new Account(data[0], data[1], data[2], Double.parseDouble(data[3]), data[4]);
                    accounts.put(data[0], acc);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading accounts.");
        }
    }

    // Register a new account
    public void register() {
        String accNum;
        while (true) {
            accNum = input.inputAccount("Enter new account number (14 digits): ", "Invalid. Try again: ", true);
            if (!accounts.containsKey(accNum)) {
                break;
            }
            System.out.println("Account number already exists. Choose another.");
        }

        String pin;
        while (true) {
            pin = input.inputAccount("Enter new PIN (6 digits): ", "Invalid. Try again: ", false);
            String confirm = input.inputAccount("Confirm PIN: ", "Invalid. Try again: ", false);
            if (pin.equals(confirm)) {
                break;
            }
            System.out.println("PINs do not match.");
        }

        String name = input.inputName();
        double balance = input.inputMoney("Enter initial deposit: ", "Invalid amount. Try again.");
        String currency = input.inputCurrency();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("accounts.txt", true))) {
            bw.write(accNum + " | " + pin + " | " + name + " | " + balance + " | " + currency);
            bw.newLine();
            System.out.println("Account created successfully.");
        } catch (IOException e) {
            System.out.println("Error saving new account.");
        }
        loadAccounts();
    }

    // Handle user login and actions
    public void login() {
        String accNum = input.inputAccount("Enter account number: ", "Invalid. Try again: ", true);
        String pin = input.inputAccount("Enter PIN: ", "Invalid. Try again: ", false);

        Account acc = accounts.get(accNum);
        if (acc != null && acc.getPin().equals(pin)) {
            currentUser = acc;
            System.out.println("Login successful. Welcome " + acc.getName() + "!");
            userMenu();
        } else {
            System.out.println("Invalid credentials.");
        }
    }

    // Submenu for logged-in users
    private void userMenu() {
        while (true) {
            System.out.println("\n--- ATM Menu ---");
            System.out.println("1. Withdraw");
            System.out.println("2. Transfer");
            System.out.println("0. Logout");

            int choice = input.inputChoice("Choose option: ", "Invalid. Try again.", 0, 2);
            switch (choice) {
                case 1:
                    withdraw();
                    break;
                case 2:
                    transfer();
                    break;
                case 0:
                    currentUser = null;
                    return;
            }
        }
    }

    private void withdraw() {
        double amt = input.inputMoney("Enter amount to withdraw: ", "Invalid amount. Try again.");
        if (amt > 0 && amt <= currentUser.getBalance()) {
            currentUser.setBalance(currentUser.getBalance() - amt);
            currentUser.saveTransaction("Withdraw", amt);
            currentUser.updateAccountFile();
            System.out.println("Withdrawal successful. Balance: " + currentUser.getBalance() + " " + currentUser.getCurrency());
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    private void transfer() {
        if (accounts.size() < 2) {
            System.out.println("Not enough accounts to transfer.");
            return;
        }

        String receiverNum = input.inputAccount("Enter recipient account number: ", "Invalid. Try again: ", true);
        Account receiver = accounts.get(receiverNum);
        if (receiver == null || receiver == currentUser) {
            System.out.println("Invalid recipient.");
            return;
        }

        double amt = input.inputMoney("Enter amount to transfer: ", "Invalid amount. Try again.");
        if (amt > 0 && amt <= currentUser.getBalance()) {
            currentUser.setBalance(currentUser.getBalance() - amt);
            receiver.setBalance(receiver.getBalance() + amt);
            currentUser.saveTransaction("Transfer to " + receiverNum, amt);
            receiver.saveTransaction("Received from " + currentUser.getAccountNumber(), amt);
            currentUser.updateAccountFile();
            receiver.updateAccountFile();
            System.out.println("Transfer successful.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    // Start the ATM UI
    public void run() {
        loadAccounts();
        while (true) {
            System.out.println("\n--- ATM System ---");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("0. Exit");
            int choice = input.inputChoice("Choose option: ", "Invalid. Try again.", 0, 2);
            switch (choice) {
                case 1:
                    login();
                    break;
                case 2:
                    register();
                    break;
                case 0:
                    return;
            }
        }
    }
}
