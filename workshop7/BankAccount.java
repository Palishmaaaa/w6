package workshop7;
public class BankAccount {

    int accNo;
    String name;
    int balance;

    // Constructor
    BankAccount(int a, String n, int b) {
        accNo = a;
        name = n;
        balance = b;
    }

    // Deposit money
    void deposit(int amt) {
        balance = balance + amt;
        System.out.println(amt + " deposited");
    }

    // Withdraw money
    void withdraw(int amt) {
        if (amt <= balance) {
            balance = balance - amt;
            System.out.println(amt + " withdrawn");
        } else {
            System.out.println("Not enough balance");
        }
    }

    // Display balance
    void show() {
        System.out.println("Account No: " + accNo);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
        System.out.println();
    }
}