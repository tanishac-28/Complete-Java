package Abstraction.Questions;

// Topic: Banking System Using Abstraction

public class Question12 {

    public static void main(String[] args) {

        BankAccount savings = new SavingsAccount(10000);
        BankAccount current = new CurrentAccount(20000);

        savings.deposit(2000);
        savings.withdraw(3000);
        savings.displayBalance();

        System.out.println();

        current.deposit(5000);
        current.withdraw(4000);
        current.displayBalance();

    }
}

abstract class BankAccount {

    double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    // Abstract methods
    abstract void deposit(double amount);

    abstract void withdraw(double amount);

    // Concrete method
    void displayBalance() {
        System.out.println("Available Balance: " + balance);
    }

}

class SavingsAccount extends BankAccount {

    SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    void deposit(double amount) {
        balance += amount;
        System.out.println("Savings Account: Deposited " + amount);
    }

    @Override
    void withdraw(double amount) {

        if (amount <= balance) {
            balance -= amount;
            System.out.println("Savings Account: Withdrawn " + amount);
        } else {
            System.out.println("Insufficient Balance.");
        }

    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(double balance) {
        super(balance);
    }

    @Override
    void deposit(double amount) {
        balance += amount;
        System.out.println("Current Account: Deposited " + amount);
    }

    @Override
    void withdraw(double amount) {

        if (amount <= balance) {
            balance -= amount;
            System.out.println("Current Account: Withdrawn " + amount);
        } else {
            System.out.println("Insufficient Balance.");
        }

    }
}

/*
Expected Output:

Savings Account: Deposited 2000.0
Savings Account: Withdrawn 3000.0
Available Balance: 9000.0

Current Account: Deposited 5000.0
Current Account: Withdrawn 4000.0
Available Balance: 21000.0
*/