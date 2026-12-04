class BankAccount {

    String accountHolder;
    int accountNumber;
    double balance;

    // Method to deposit money.
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }

    // Method to withdraw money.
    void withdraw(double amount) {

        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    // Method to display account details.
    void displayDetails() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

public class Question5 {

    public static void main(String[] args) {

        // Creating a BankAccount object.
        BankAccount account1 = new BankAccount();

        account1.accountHolder = "Tanisha";
        account1.accountNumber = 123456;
        account1.balance = 10000.0;

        // Performing deposit and withdrawal operations.
        account1.deposit(5000.0);
        account1.withdraw(3000.0);

        // Displaying updated account details.
        account1.displayDetails();
    }
}

/*
Expected Output:

Deposited: 5000.0
Withdrawn: 3000.0
Account Holder: Tanisha
Account Number: 123456
Balance: 12000.0
*/