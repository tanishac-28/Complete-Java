package Interfaces.Questions;

// Topic: Real-World Payment System Using Interfaces

public class Question15 {

    public static void main(String[] args) {

        Payment payment;

        payment = new UpiPayment();
        payment.processPayment(500);

        payment = new CardPayment();
        payment.processPayment(1000);

        payment = new NetBankingPayment();
        payment.processPayment(1500);

    }
}

interface Payment {

    void processPayment(double amount);

}

class UpiPayment implements Payment {

    @Override
    public void processPayment(double amount) {
        System.out.println("UPI Payment: Rs. " + amount);
    }

}

class CardPayment implements Payment {

    @Override
    public void processPayment(double amount) {
        System.out.println("Card Payment: Rs. " + amount);
    }

}

class NetBankingPayment implements Payment {

    @Override
    public void processPayment(double amount) {
        System.out.println("Net Banking Payment: Rs. " + amount);
    }

}

/*
Expected Output:

UPI Payment: Rs. 500.0
Card Payment: Rs. 1000.0
Net Banking Payment: Rs. 1500.0
*/