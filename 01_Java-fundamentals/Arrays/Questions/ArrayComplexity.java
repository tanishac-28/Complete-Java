public class ArrayComplexity {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        // O(1) - Accessing an element
        System.out.println("Element: " + numbers[2]);

        // O(n) - Traversing an array
        System.out.println("All Elements:");

        for (int number : numbers) {
            System.out.println(number);
        }

        // O(n) - Linear search
        int target = 40;
        int index = -1;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                index = i;
                break;
            }
        }

        System.out.println("Found at Index: " + index);
    }
}

/*
Expected Output:

Element: 30
All Elements:
10
20
30
40
50
Found at Index: 3
*/