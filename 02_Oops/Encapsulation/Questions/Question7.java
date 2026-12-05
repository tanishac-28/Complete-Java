package Encapsulation.Questions;

// Topic: Encapsulation Using Deposit and Withdrawal Methods

class BankAccount {

    private double balance;

    // Constructor: Initializes the account balance
    BankAccount(double balance) {
        this.balance = balance;
    }

    // Getter: Retrieves the current account balance
    public double getBalance() {
        return balance;
    }

    // Method: Deposits money into the account
    public void deposit(double amount) {

        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Method: Withdraws money from the account
    public void withdraw(double amount) {

        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Invalid withdrawal amount.");
        }
    }
}

public class Question7 {

    public static void main(String[] args) {

        BankAccount account = new BankAccount(10000.0);

        System.out.println("Initial Balance: " + account.getBalance());

        // Depositing money
        account.deposit(5000.0);

        System.out.println("Balance after deposit: " + account.getBalance());

        // Withdrawing money
        account.withdraw(3000.0);

        System.out.println("Balance after withdrawal: " + account.getBalance());

        // Trying to withdraw more than available balance
        account.withdraw(20000.0);

        System.out.println("Final Balance: " + account.getBalance());
    }
}

/*
Expected Output:

Initial Balance: 10000.0
Deposit successful.
Balance after deposit: 15000.0
Withdrawal successful.
Balance after withdrawal: 12000.0
Invalid withdrawal amount.
Final Balance: 12000.0
*/