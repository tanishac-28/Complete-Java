public class TypePromotion {
    public static void main(String[] args) {

        // Example 1: byte + byte = int
        byte a = 10;
        byte b = 20;
        int result1 = a + b;

        System.out.println("Byte + Byte: " + result1);

        // Example 2: short + short = int
        short x = 100;
        short y = 200;
        int result2 = x + y;

        System.out.println("Short + Short: " + result2);

        // Example 3: char + char = int
        char ch1 = 'A';
        char ch2 = 'B';
        int result3 = ch1 + ch2;

        System.out.println("Char + Char: " + result3);

        // Example 4: int + double = double
        int num = 10;
        double value = 5.5;
        double result4 = num + value;

        System.out.println("Int + Double: " + result4);

        // Example 5: int + long = long
        int number = 100;
        long bigNumber = 200L;
        long result5 = number + bigNumber;

        System.out.println("Int + Long: " + result5);
    }
}