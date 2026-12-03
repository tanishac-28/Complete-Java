import java.util.Random;

public class RandomNumbers {

    public static void main(String[] args) {

        // Create Random object
        Random random = new Random();

        // Generate a random integer
        int number = random.nextInt(100);

        // Generate a random double between 0.0 and 1.0
        double decimal = Math.random();

        // Generate a random integer between 1 and 10
        int dice = random.nextInt(10) + 1;

        // Display generated random values
        System.out.println("Random Number (0-99): " + number);
        System.out.println("Random Decimal: " + decimal);
        System.out.println("Dice Number (1-10): " + dice);
    }
}

/*
Expected Output:

Random Number (0-99): 47
Random Decimal: 0.638291
Dice Number (1-10): 8

Note:
Random values will be different each time the program runs.
The above values are only examples.
*/