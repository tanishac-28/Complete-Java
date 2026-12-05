package Interfaces.Questions;

// Topic: Interface Inheritance Using extends

public class Question9 {

    public static void main(String[] args) {

        SmartDevice device = new SmartPhone();

        device.start();
        device.connectInternet();

    }
}

interface Device {

    void start();

}

interface SmartDevice extends Device {

    void connectInternet();

}

class SmartPhone implements SmartDevice {

    @Override
    public void start() {
        System.out.println("Smartphone is starting.");
    }

    @Override
    public void connectInternet() {
        System.out.println("Internet connected.");
    }

}

/*
Expected Output:

Smartphone is starting.
Internet connected.
*/