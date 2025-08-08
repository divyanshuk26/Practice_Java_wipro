package encapsuolation;

public class BankAccount {
    private int balance;

    public void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    public int getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        BankAccount myAcc = new BankAccount();
        myAcc.deposit(10000);
        myAcc.withdraw(3000);
        System.out.println("CurrentBalance: " + myAcc.getBalance());
    }
}
