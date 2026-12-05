package Encapsulation.Questions;

// Topic: Encapsulation Using Private Bank Account Details

class BankAccount {

    // Private instance variables
    private int accountNumber;
    private String accountHolder;
    private double balance;

    // Setter: Used to set or modify account number
    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    // Setter: Used to set or modify account holder name
    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    // Setter: Used to set or modify account balance
    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Getter: Used to retrieve account number
    public int getAccountNumber() {
        return accountNumber;
    }

    // Getter: Used to retrieve account holder name
    public String getAccountHolder() {
        return accountHolder;
    }

    // Getter: Used to retrieve account balance
    public double getBalance() {
        return balance;
    }
}

public class Question3 {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        // Setting account details using setter methods
        account.setAccountNumber(1001);
        account.setAccountHolder("Tanisha");
        account.setBalance(25000.0);

        // Retrieving account details using getter methods
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Account Holder: " + account.getAccountHolder());
        System.out.println("Balance: " + account.getBalance());
    }
}

/*
Expected Output:

Account Number: 1001
Account Holder: Tanisha
Balance: 25000.0
*/