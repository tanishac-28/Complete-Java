package Inheritance.Questions;

// Topic: Inheritance-Based Payment System Using Method Overriding

public class Question17 {

    public static void main(String[] args) {

        // Creating objects of different payment methods
        CreditCardPayment creditCard = new CreditCardPayment();
        UPIPayment upi = new UPIPayment();

        // Processing payments
        creditCard.processPayment(5000);
        upi.processPayment(2000);
    }
}

// Parent class
class Payment {

    void processPayment(double amount) {
        System.out.println("Processing payment of Rs. " + amount);
    }
}

// Child class 1
class CreditCardPayment extends Payment {

    @Override
    void processPayment(double amount) {
        System.out.println("Processing credit card payment of Rs. " + amount);
    }
}

// Child class 2
class UPIPayment extends Payment {

    @Override
    void processPayment(double amount) {
        System.out.println("Processing UPI payment of Rs. " + amount);
    }
}

/*
Expected Output:

Processing credit card payment of Rs. 5000.0
Processing UPI payment of Rs. 2000.0
*/