package classob;

import java.util.Scanner;

public class bankAccount {
    int balance = 0;

    void deposit(int amount) {
        balance = balance + amount;
        System.out.println("Amount deposited: " + amount);
    }

    void withdraw(int amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    void showBalance() {
        System.out.println("Current balance: " + balance);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        bankAccount account = new bankAccount();

        System.out.print("Enter amount to deposit: ");
        int dep = sc.nextInt();
        account.deposit(dep);

        System.out.print("Enter amount to withdraw: ");
        int wd = sc.nextInt();
        account.withdraw(wd);

        account.showBalance();
        
        sc.close(); 
    }
}
