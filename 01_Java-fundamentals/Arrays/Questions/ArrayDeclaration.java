public class ArrayDeclaration {

    public static void main(String[] args) {

        // 1. Array creation with fixed size
        int[] numbers = new int[5];

        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;

        System.out.println("First Array:");

        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }

        // 2. Direct initialization
        int[] values = {100, 200, 300};

        System.out.println("Second Array:");

        for (int i = 0; i < values.length; i++) {
            System.out.println(values[i]);
        }

        // 3. Declaration and initialization separately
        int[] marks;

        marks = new int[]{85, 90, 95};

        System.out.println("Third Array:");

        for (int i = 0; i < marks.length; i++) {
            System.out.println(marks[i]);
        }
    }
}

/*
Expected Output:

First Array:
10
20
30
0
0
Second Array:
100
200
300
Third Array:
85
90
95
*/