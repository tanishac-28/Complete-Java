package Abstraction.Questions;

// Topic: Notification System Using an Abstract Class

public class Question13 {

    public static void main(String[] args) {

        Notification email = new EmailNotification();
        Notification sms = new SMSNotification();
        Notification push = new PushNotification();

        email.sendNotification("Welcome to our platform!");

        sms.sendNotification("Your OTP is 123456.");

        push.sendNotification("You have a new message.");

    }
}

abstract class Notification {

    // Abstract method
    abstract void sendNotification(String message);

}

class EmailNotification extends Notification {

    @Override
    void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}

class SMSNotification extends Notification {

    @Override
    void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

class PushNotification extends Notification {

    @Override
    void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

/*
Expected Output:

Email Notification: Welcome to our platform!
SMS Notification: Your OTP is 123456.
Push Notification: You have a new message.
*/