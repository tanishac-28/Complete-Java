package Constructors.Questions;

// Topic: Initializing Bank Account Details Using a Constructor

class BankAccount {

    int accountNumber;
    String accountHolder;
    double balance;

    // Parameterized constructor
    BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Method to display account details
    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

public class Question12 {

    public static void main(String[] args) {

        BankAccount account = new BankAccount(1001, "Tanisha", 25000.0);

        account.displayDetails();
    }
}

/*
Expected Output:

Account Number: 1001
Account Holder: Tanisha
Balance: 25000.0
*/