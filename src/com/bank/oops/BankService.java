package com.bank.oops;


import java.util.HashMap;
import java.util.Map;

public class BankService {

    private Map<Integer, BankAccount> accounts = new HashMap<>();

    private int nextAccountNumber = 1001;

    // Create Savings Account
    public void createSavingsAccount(String name, double balance) {

        int accountNumber = nextAccountNumber++;

        BankAccount account = new SavingsAccount(
            accountNumber, name, balance
        );

        accounts.put(accountNumber, account);

        System.out.println("\nSavings Account Created Successfully!");
        System.out.println("Account Number: " + accountNumber);
    }

    // Create Current Account
    public void createCurrentAccount(String name, double balance) {

        int accountNumber = nextAccountNumber++;

        BankAccount account = new CurrentAccount(
            accountNumber, name, balance
        );

        accounts.put(accountNumber, account);

        System.out.println("\nCurrent Account Created Successfully!");
        System.out.println("Account Number: " + accountNumber);
    }

    // Deposit money
    public void depositMoney(int accountNumber, double amount) {

        BankAccount account = accounts.get(accountNumber);

        if (account != null) {
            account.deposit(amount);
        } else {
            System.out.println("Account not found!");
        }
    }

    // Withdraw money
    public void withdrawMoney(int accountNumber, double amount) {

        BankAccount account = accounts.get(accountNumber);

        if (account != null) {
            account.withdraw(amount);
        } else {
            System.out.println("Account not found!");
        }
    }

    // Check account balance
    public void checkBalance(int accountNumber) {

        BankAccount account = accounts.get(accountNumber);

        if (account != null) {
            System.out.println("Account Holder: "
                    + account.getAccountHolder());
            System.out.println("Available Balance: "
                    + account.getBalance());
        } else {
            System.out.println("Account not found!");
        }
    }

    // Display one account
    public void displayAccount(int accountNumber) {

        BankAccount account = accounts.get(accountNumber);

        if (account != null) {
            account.displayDetails();
        } else {
            System.out.println("Account not found!");
        }
    }

    // Display all accounts
    public void displayAllAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts available!");
            return;
        }

        System.out.println("\n--- All Bank Accounts ---");

        for (BankAccount account : accounts.values()) {
            account.displayDetails();
        }
    }
}
