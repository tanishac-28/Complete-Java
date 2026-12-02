public class ArrayAccess {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        // Accessing array elements
        System.out.println("First Element: " + numbers[0]);
        System.out.println("Third Element: " + numbers[2]);

        // Updating an array element
        numbers[2] = 100;

        System.out.println("After Updating:");

        // Displaying updated array
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
    }
}

/*
Expected Output:

First Element: 10
Third Element: 30
After Updating:
10
20
100
40
50
*/