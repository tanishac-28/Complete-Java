package Interfaces.Questions;

// Topic: Private Methods in an Interface

public class Question8 {

    public static void main(String[] args) {

        Payment payment = new OnlinePayment();

        payment.makePayment();

    }
}

interface Payment {

    default void makePayment() {

        validatePayment();
        System.out.println("Payment completed successfully.");

    }

    // Private method: Used internally by the interface.
    private void validatePayment() {

        System.out.println("Payment validation successful.");

    }

}

class OnlinePayment implements Payment {

}

/*
Expected Output:

Payment validation successful.
Payment completed successfully.
*/