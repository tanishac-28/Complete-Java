public class RelationalAndLogicalOp {

    public static void main(String[] args) {

        // 1. Relational Operators
        int a = 10;
        int b = 5;

        System.out.println("Equal: " + (a == b));
        System.out.println("Not Equal: " + (a != b));
        System.out.println("Greater Than: " + (a > b));
        System.out.println("Less Than: " + (a < b));
        System.out.println("Greater or Equal: " + (a >= b));
        System.out.println("Less or Equal: " + (a <= b));

        // 2. Logical AND (both conditions must be true)
        int age = 20;
        System.out.println("Eligible: " + (age >= 18 && age <= 60));

        // 3. Logical OR (at least one condition must be true)
        boolean hasEmail = false;
        boolean hasPhone = true;
        System.out.println("Can Login: " + (hasEmail || hasPhone));

        // 4. Logical NOT (reverses the boolean value)
        boolean isRaining = false;
        System.out.println("Is Not Raining: " + (!isRaining));

        // 5. Short-Circuit AND
        int x = 5;
        boolean result1 = (x > 10) && (++x > 5);
        System.out.println("AND Result: " + result1);
        System.out.println("X after AND: " + x);

        // 6. Short-Circuit OR
        int y = 5;
        boolean result2 = (y < 10) || (++y > 5);
        System.out.println("OR Result: " + result2);
        System.out.println("Y after OR: " + y);
    }
}

/*
Expected Output:

Equal: false
Not Equal: true
Greater Than: true
Less Than: false
Greater or Equal: true
Less or Equal: false
Eligible: true
Can Login: true
Is Not Raining: true
AND Result: false
X after AND: 5
OR Result: true
Y after OR: 5
*/