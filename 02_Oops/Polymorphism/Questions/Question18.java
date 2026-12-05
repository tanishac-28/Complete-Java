package Polymorphism.Questions;

// Topic: Real-World Payment System Using Polymorphism

public class Question18 {

    public static void main(String[] args) {

        Payment payment;

        // Credit Card Payment
        payment = new CreditCardPayment();
        payment.processPayment(5000);

        // UPI Payment
        payment = new UpiPayment();
        payment.processPayment(2500);

        // Net Banking Payment
        payment = new NetBankingPayment();
        payment.processPayment(10000);

    }
}

abstract class Payment {

    abstract void processPayment(double amount);
}

class CreditCardPayment extends Payment {

    @Override
    void processPayment(double amount) {
        System.out.println("Credit Card Payment: Rs. " + amount);
    }
}

class UpiPayment extends Payment {

    @Override
    void processPayment(double amount) {
        System.out.println("UPI Payment: Rs. " + amount);
    }
}

class NetBankingPayment extends Payment {

    @Override
    void processPayment(double amount) {
        System.out.println("Net Banking Payment: Rs. " + amount);
    }
}

/*
Expected Output:

Credit Card Payment: Rs. 5000.0
UPI Payment: Rs. 2500.0
Net Banking Payment: Rs. 10000.0
*/