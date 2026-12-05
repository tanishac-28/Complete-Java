package Polymorphism.Questions;

// Topic: Polymorphism Using an Abstract Class

public class Question16 {

    public static void main(String[] args) {

        // Parent reference holding different child objects
        Payment payment;

        payment = new CreditCardPayment();
        payment.processPayment();

        payment = new UpiPayment();
        payment.processPayment();

        payment = new CashPayment();
        payment.processPayment();

    }
}

abstract class Payment {

    // Abstract method
    abstract void processPayment();
}

class CreditCardPayment extends Payment {

    @Override
    void processPayment() {
        System.out.println("Payment processed using Credit Card.");
    }
}

class UpiPayment extends Payment {

    @Override
    void processPayment() {
        System.out.println("Payment processed using UPI.");
    }
}

class CashPayment extends Payment {

    @Override
    void processPayment() {
        System.out.println("Payment processed using Cash.");
    }
}

/*
Expected Output:

Payment processed using Credit Card.
Payment processed using UPI.
Payment processed using Cash.
*/