public class BitwiseShiftOp {

    public static void main(String[] args) {

        // 1. Bitwise AND
        int a = 5;  // Binary: 0101
        int b = 3;  // Binary: 0011
        System.out.println("Bitwise AND: " + (a & b));

        // 2. Bitwise OR
        System.out.println("Bitwise OR: " + (a | b));

        // 3. Bitwise XOR
        System.out.println("Bitwise XOR: " + (a ^ b));

        // 4. Bitwise Complement
        System.out.println("Bitwise NOT: " + (~a));

        // 5. Left Shift
        int x = 5;
        System.out.println("Left Shift: " + (x << 1));

        // 6. Signed Right Shift
        int y = 8;
        System.out.println("Right Shift: " + (y >> 1));

        // 7. Unsigned Right Shift
        int z = -8;
        System.out.println("Unsigned Right Shift: " + (z >>> 1));
    }
}

/*
Expected Output:

Bitwise AND: 1
Bitwise OR: 7
Bitwise XOR: 6
Bitwise NOT: -6
Left Shift: 10
Right Shift: 4
Unsigned Right Shift: 2147483644
*/