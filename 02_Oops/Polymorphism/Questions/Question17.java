package Polymorphism.Questions;

// Topic: Polymorphism Using an Interface

public class Question17 {

    public static void main(String[] args) {

        // Interface reference holding different implementation objects
        Payment payment;

        payment = new CreditCard();
        payment.processPayment();

        payment = new UPI();
        payment.processPayment();

        payment = new NetBanking();
        payment.processPayment();

    }
}

interface Payment {

    void processPayment();
}

class CreditCard implements Payment {

    @Override
    public void processPayment() {
        System.out.println("Payment processed using Credit Card.");
    }
}

class UPI implements Payment {

    @Override
    public void processPayment() {
        System.out.println("Payment processed using UPI.");
    }
}

class NetBanking implements Payment {

    @Override
    public void processPayment() {
        System.out.println("Payment processed using Net Banking.");
    }
}

/*
Expected Output:

Payment processed using Credit Card.
Payment processed using UPI.
Payment processed using Net Banking.
*/