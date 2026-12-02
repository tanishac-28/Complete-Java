public class PassByValue {

    // Method receiving a copy of primitive value
    static void changeValue(int number) {
        number = 100;
    }

    // Method receiving a copy of object reference
    static void changeObjectValue(int[] numbers) {
        numbers[0] = 100;
    }

    // Reassigning the copied reference
    static void changeReference(int[] numbers) {
        numbers = new int[]{500, 600};
    }

    public static void main(String[] args) {

        // Primitive example
        int number = 10;

        changeValue(number);

        System.out.println("Primitive: " + number);

        // Object reference example
        int[] numbers = {10, 20};

        changeObjectValue(numbers);

        System.out.println("Array value: " + numbers[0]);

        changeReference(numbers);

        System.out.println("After reassignment: " + numbers[0]);
    }
}

/*
Expected Output:

Primitive: 10
Array value: 100
After reassignment: 100
*/