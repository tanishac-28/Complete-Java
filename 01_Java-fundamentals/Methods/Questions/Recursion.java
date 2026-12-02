public class Recursion {

    // Recursive method to calculate factorial
    static int factorial(int number) {

        // Base case
        if (number == 0 || number == 1) {
            return 1;
        }

        // Recursive call
        return number * factorial(number - 1);
    }

    public static void main(String[] args) {

        int result = factorial(5);

        System.out.println("Factorial: " + result);
    }
}

/*
Expected Output:

Factorial: 120
*/