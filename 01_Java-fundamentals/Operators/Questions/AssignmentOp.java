public class AssignmentOp {

    public static void main(String[] args) {

        // 1. Simple Assignment
        int a = 10;
        System.out.println("Simple Assignment: " + a);

        // 2. Addition Assignment
        a += 5;  // a = a + 5
        System.out.println("After += : " + a);

        // 3. Subtraction Assignment
        a -= 3;  // a = a - 3
        System.out.println("After -= : " + a);

        // 4. Multiplication Assignment
        a *= 2;  // a = a * 2
        System.out.println("After *= : " + a);

        // 5. Division Assignment
        a /= 4;  // a = a / 4
        System.out.println("After /= : " + a);

        // 6. Remainder Assignment
        a %= 3;  // a = a % 3
        System.out.println("After %= : " + a);

        // 7. Compound Assignment with byte
        byte number = 10;
        number += 5; // Implicit narrowing conversion
        System.out.println("Byte Value: " + number);
    }
}

/*
Expected Output:

Simple Assignment: 10
After += : 15
After -= : 12
After *= : 24
After /= : 6
After %= : 0
Byte Value: 15
*/