package Abstraction.Questions;

// Topic: Payment Processing System Using Abstraction

public class Question14 {

    public static void main(String[] args) {

        Payment payment;

        payment = new CreditCardPayment();
        payment.processPayment(5000);

        payment = new UPIPayment();
        payment.processPayment(2000);

        payment = new NetBankingPayment();
        payment.processPayment(3000);

    }
}

abstract class Payment {

    abstract void processPayment(double amount);

}

class CreditCardPayment extends Payment {

    @Override
    void processPayment(double amount) {
        System.out.println("Processing Credit Card Payment: " + amount);
    }
}

class UPIPayment extends Payment {

    @Override
    void processPayment(double amount) {
        System.out.println("Processing UPI Payment: " + amount);
    }
}

class NetBankingPayment extends Payment {

    @Override
    void processPayment(double amount) {
        System.out.println("Processing Net Banking Payment: " + amount);
    }
}

/*
Expected Output:

Processing Credit Card Payment: 5000.0
Processing UPI Payment: 2000.0
Processing Net Banking Payment: 3000.0
*/