public class ArithmeticOp {

    public static void main(String[] args) {

        // 1. Arithmetic Operators
        int a = 10;
        int b = 3;

        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Remainder: " + (a % b));

        // 2. Unary Plus and Minus
        int number = 10;

        System.out.println("Unary Plus: " + (+number));
        System.out.println("Unary Minus: " + (-number));

        // 3. Pre-Increment
        int x = 5;
        System.out.println("Pre-Increment: " + (++x));

        // 4. Post-Increment
        int y = 5;
        System.out.println("Post-Increment: " + (y++));
        System.out.println("After Post-Increment: " + y);

        // 5. Pre-Decrement
        int p = 5;
        System.out.println("Pre-Decrement: " + (--p));

        // 6. Post-Decrement
        int q = 5;
        System.out.println("Post-Decrement: " + (q--));
        System.out.println("After Post-Decrement: " + q);

        // 7. Logical NOT
        boolean isJavaEasy = true;
        System.out.println("Logical NOT: " + (!isJavaEasy));

        // 8. String Concatenation
        System.out.println("Language: " + "Java");
    }
}

/*
Expected Output:

Addition: 13
Subtraction: 7
Multiplication: 30
Division: 3
Remainder: 1
Unary Plus: 10
Unary Minus: -10
Pre-Increment: 6
Post-Increment: 5
After Post-Increment: 6
Pre-Decrement: 4
Post-Decrement: 5
After Post-Decrement: 4
Logical NOT: false
Language: Java
*/