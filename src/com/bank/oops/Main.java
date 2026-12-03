package com.bank.oops;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankService bank = new BankService();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("       BANK MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Check Balance");
            System.out.println("6. Display Account Details");
            System.out.println("7. Display All Accounts");
            System.out.println("8. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                sc.nextLine();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account Holder Name: ");
                    String savingsName = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double savingsBalance = sc.nextDouble();
                    sc.nextLine();

                    bank.createSavingsAccount(
                        savingsName, savingsBalance
                    );
                    break;

                case 2:
                    System.out.print("Enter Account Holder Name: ");
                    String currentName = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double currentBalance = sc.nextDouble();
                    sc.nextLine();

                    bank.createCurrentAccount(
                        currentName, currentBalance
                    );
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    int depositAccount = sc.nextInt();

                    System.out.print("Enter Deposit Amount: ");
                    double depositAmount = sc.nextDouble();
                    sc.nextLine();

                    bank.depositMoney(
                        depositAccount, depositAmount
                    );
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    int withdrawAccount = sc.nextInt();

                    System.out.print("Enter Withdrawal Amount: ");
                    double withdrawAmount = sc.nextDouble();
                    sc.nextLine();

                    bank.withdrawMoney(
                        withdrawAccount, withdrawAmount
                    );
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    int balanceAccount = sc.nextInt();
                    sc.nextLine();

                    bank.checkBalance(balanceAccount);
                    break;

                case 6:
                    System.out.print("Enter Account Number: ");
                    int detailsAccount = sc.nextInt();
                    sc.nextLine();

                    bank.displayAccount(detailsAccount);
                    break;

                case 7:
                    bank.displayAllAccounts();
                    break;

                case 8:
                    System.out.println(
                        "Thank you for using our bank!"
                    );
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}
