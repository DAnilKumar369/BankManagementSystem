package com.bank.oops;


public class SavingsAccount extends BankAccount {

    public SavingsAccount(int accountNumber, String accountHolder,
                          double balance) {
        super(accountNumber, accountHolder, balance);
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        }
        else if (amount <= getBalance()) {
            deductBalance(amount);
            System.out.println("Withdrawal successful!");
            System.out.println("Remaining Balance: " + getBalance());
        }
        else {
            System.out.println("Insufficient balance!");
        }
    }

    @Override
    public void displayDetails() {
        System.out.println("\n--- Savings Account ---");
        super.displayDetails();
    }
}

