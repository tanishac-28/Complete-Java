package Topics;

// Topic: Multiple Catch Blocks

// Question 2:
// Write a Java program that performs division of two integers
// and accesses an element from an integer array.
//
// Requirements:
// 1. Declare an integer array.
// 2. Perform division inside a try block.
// 3. Access an array element using an index.
// 4. Handle ArithmeticException and
//    ArrayIndexOutOfBoundsException using separate catch blocks.
// 5. Print "Program continues..." after exception handling.

public class Question02 {

    public static void main(String[] args) {

        int numerator = 10;
        int denominator = 2;

        int[] nums = {10, 20, 30};

        int index = 2;

        try {
            int result = numerator / denominator;
            System.out.println("Result: " + result);

            System.out.println("Array Element: " + nums[index]);

        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");

        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index.");
        }

        System.out.println("Program continues...");
    }
}

/*
Expected Output:

Case 1:
Result: 5
Array Element: 30
Program continues...

Case 2:
Cannot divide by zero.
Program continues...

Case 3:
Result: 5
Invalid array index.
Program continues...

To test Case 2:
Change denominator = 2 to denominator = 0.

To test Case 3:
Change index = 2 to index = 5.
*/