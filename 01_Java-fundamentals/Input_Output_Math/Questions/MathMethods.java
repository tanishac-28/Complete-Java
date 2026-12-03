public class MathMethods {

    public static void main(String[] args) {

        int number = -25;
        double value = 25.67;

        
        // Returns the absolute value
        System.out.println("Absolute Value: " + Math.abs(number));


        // Returns the square root
        System.out.println("Square Root: " + Math.sqrt(25));

        
        // Returns the power of a number
        System.out.println("Power: " + Math.pow(2, 3));


        // Rounds to the nearest integer
        System.out.println("Round: " + Math.round(value));


        // Returns the smallest integer greater than or equal to the value
        System.out.println("Ceil: " + Math.ceil(value));


        // Returns the largest integer less than or equal to the value
        System.out.println("Floor: " + Math.floor(value));


        // Returns the maximum and minimum values
        System.out.println("Maximum: " + Math.max(10, 20));
        System.out.println("Minimum: " + Math.min(10, 20));


        // Returns the value of PI
        System.out.println("PI: " + Math.PI);
    }
}

/*
Expected Output:

Absolute Value: 25
Square Root: 5.0
Power: 8.0
Round: 26
Ceil: 26.0
Floor: 25.0
Maximum: 20
Minimum: 10
PI: 3.141592653589793
*/