package com.AtmMachine.module;
import java.util.Scanner;

class IncorrectPinException extends Exception {
    public IncorrectPinException(String message) {
        super(message);
    }
}

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] accountNumbers = {111, 222, 333};
        int[] pins = {1234, 5678, 0000};
        int[] balances = {5000, 10000, 7500};

        System.out.println("Insert your card");
        System.out.print("Enter your PIN: ");
        int enteredPin = sc.nextInt();

        System.out.print("Enter your Account Number: ");
        int acc = sc.nextInt();

        try {
            boolean isValidUser = false;

            for (int i = 0; i < accountNumbers.length; i++) {
                if (acc == accountNumbers[i]) {
                    isValidUser = true;

                    if (enteredPin != pins[i]) {
                        throw new IncorrectPinException("Incorrect PIN entered.");
                    } else {
                        System.out.println("Welcome to your account");
                        System.out.println("Your current balance is: ₹" + balances[i]);

                        System.out.println("\nChoose Transaction:");
                        System.out.println("1. Withdraw");
                        System.out.println("2. Deposit");
                        System.out.print("Enter your choice: ");
                        int choice = sc.nextInt();

                        switch (choice) {
                            case 1:
                                System.out.print("Enter amount to withdraw: ₹");
                                int withdraw = sc.nextInt();
                                if (withdraw > balances[i]) {
                                    System.out.println("Insufficient balance.");
                                } else {
                                    balances[i] -= withdraw;
                                    System.out.println("Withdrawal successful.");
                                    System.out.println("Remaining balance: ₹" + balances[i]);
                                }
                                break;

                            case 2:
                                System.out.print("Enter amount to deposit: ₹");
                                int deposit = sc.nextInt();
                                balances[i] += deposit;
                                System.out.println("Deposit successful.");
                                System.out.println("Updated balance: ₹" + balances[i]);
                                break;

                            default:
                                System.out.println("Invalid option.");
                        }
                    }
                    break;
                }
            }

            if (!isValidUser) {
                System.out.println("Account not found.");
            }

        } catch (IncorrectPinException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Transaction completed. Remove your card");
        }

        sc.close();
    }
}
