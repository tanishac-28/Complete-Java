package Interfaces.Questions;

// Topic: Implementing Multiple Interfaces

public class Question3 {

    public static void main(String[] args) {

        Smartphone smartphone = new Smartphone();

        smartphone.takePhoto();
        smartphone.playMusic();

    }
}

interface Camera {

    void takePhoto();

}

interface MusicPlayer {

    void playMusic();

}

class Smartphone implements Camera, MusicPlayer {

    @Override
    public void takePhoto() {
        System.out.println("Smartphone is taking a photo.");
    }

    @Override
    public void playMusic() {
        System.out.println("Smartphone is playing music.");
    }

}

/*
Expected Output:

Smartphone is taking a photo.
Smartphone is playing music.
*/