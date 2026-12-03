package com.bank.oops;

public abstract class BankAccount {

    // Encapsulation: private variables
    private int accountNumber;
    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(int accountNumber, String accountHolder,
                       double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Getters
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful!");
            System.out.println("Updated Balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Protected method for child classes
    protected void deductBalance(double amount) {
        balance -= amount;
    }

    // Abstract method
    public abstract void withdraw(double amount);

    // Display account details
    public void displayDetails() {
        System.out.println("\nAccount Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Balance: " + balance);
    }
}

