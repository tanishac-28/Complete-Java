package Encapsulation.Questions;


// Topic: Encapsulation Using Secure Bank Account Management

public class Question15 {

    public static void main(String[] args) {

        BankAccount account = new BankAccount("Tanisha", 10000);

        System.out.println("Account Holder: " + account.getAccountHolder());
        System.out.println("Initial Balance: " + account.getBalance());

        // Depositing money
        account.deposit(5000);

        // Withdrawing money
        account.withdraw(3000);

        // Attempting an invalid withdrawal
        account.withdraw(20000);

        // Attempting an invalid deposit
        account.deposit(-1000);

        System.out.println("Final Balance: " + account.getBalance());
    }
}

class BankAccount {

    private String accountHolder;
    private double balance;

    // Constructor: Initializes account details
    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;

        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
    }

    // Getter: Used to retrieve the account holder's name
    public String getAccountHolder() {
        return accountHolder;
    }

    // Getter: Used to retrieve the current account balance
    public double getBalance() {
        return balance;
    }

    // Deposit: Adds money to the account after validating the amount
    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdrawal: Deducts money only when sufficient balance is available
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        }
    }
}

/*
Expected Output:

Account Holder: Tanisha
Initial Balance: 10000.0
Deposit successful.
Withdrawal successful.
Insufficient balance.
Invalid deposit amount.
Final Balance: 12000.0
*/