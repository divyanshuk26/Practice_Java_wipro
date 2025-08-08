package inheritance;

import java.util.Scanner;

class Account {
    String accountHolder;
    double balance;

    void setDetails(String name, double balance) {
        this.accountHolder = name;
        this.balance = balance;
    }

    void displayBalance() {
        System.out.println(accountHolder + "'s Current Balance: " + balance);
    }
}

class SavingsAccount extends Account {
    double interestRate;

    void setInterestRate(double rate) {
        this.interestRate = rate;
    }

    void addInterest() {
        double interest = balance * (interestRate / 100);
        balance += interest;
        System.out.println("Interest added: " + interest);
    }
}

class FixedDepositAccount extends SavingsAccount {
    int depositYears;

    void setDepositYears(int years) {
        this.depositYears = years;
    }

    void maturityAmount() {
        double maturity = balance * Math.pow(1 + (interestRate / 100), depositYears);
        System.out.println("Maturity amount after " + depositYears + " years: " + maturity);
    }
}

public class Practice3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        FixedDepositAccount fd = new FixedDepositAccount();

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        System.out.print("Enter Interest Rate (%): ");
        double rate = sc.nextDouble();

        System.out.print("Enter Deposit Years: ");
        int years = sc.nextInt();

        fd.setDetails(name, balance);
        fd.setInterestRate(rate);
        fd.setDepositYears(years);

        System.out.println("\n--- Account Summary ---");
        fd.displayBalance();
        fd.addInterest();
        fd.displayBalance();
        fd.maturityAmount();

        sc.close();
    }
}

