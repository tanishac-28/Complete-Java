package Interfaces.Questions;

// Topic: Multiple Inheritance Through Interfaces

public class Question10 {

    public static void main(String[] args) {

        SmartPhone phone = new SmartPhone();

        phone.takePhoto();
        phone.playMusic();
        phone.makeCall();

    }
}

interface Camera {

    void takePhoto();

}

interface MusicPlayer {

    void playMusic();

}

interface Calling {

    void makeCall();

}

class SmartPhone implements Camera, MusicPlayer, Calling {

    @Override
    public void takePhoto() {
        System.out.println("Taking a photo.");
    }

    @Override
    public void playMusic() {
        System.out.println("Playing music.");
    }

    @Override
    public void makeCall() {
        System.out.println("Making a call.");
    }

}

/*
Expected Output:

Taking a photo.
Playing music.
Making a call.
*/