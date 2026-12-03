package com.bank.oops;


public class CurrentAccount extends BankAccount {

    private final double overdraftLimit = 5000;

    public CurrentAccount(int accountNumber, String accountHolder,
                          double balance) {
        super(accountNumber, accountHolder, balance);
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        }
        else if (amount <= getBalance() + overdraftLimit) {
            deductBalance(amount);
            System.out.println("Withdrawal successful!");
            System.out.println("Remaining Balance: " + getBalance());
        }
        else {
            System.out.println("Overdraft limit exceeded!");
        }
    }

    @Override
    public void displayDetails() {
        System.out.println("\n--- Current Account ---");
        super.displayDetails();
        System.out.println("Overdraft Limit: " + overdraftLimit);
    }
}

