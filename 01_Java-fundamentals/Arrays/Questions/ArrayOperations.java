public class ArrayOperations {

    public static void main(String[] args) {

        int[] numbers = {10, 25, 5, 40, 15};

        // 1. Calculate sum
        int sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        System.out.println("Sum: " + sum);

        // 2. Find maximum element
        int max = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        System.out.println("Maximum: " + max);

        // 3. Find minimum element
        int min = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }

        System.out.println("Minimum: " + min);

        // 4. Reverse array in place
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {

            int temp = numbers[left];
            numbers[left] = numbers[right];
            numbers[right] = temp;

            left++;
            right--;
        }

        System.out.print("Reversed Array: ");

        for (int number : numbers) {
            System.out.print(number + " ");
        }

        System.out.println();

        // 5. Linear search
        int target = 25;
        int foundIndex = -1;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] == target) {
                foundIndex = i;
                break;
            }
        }

        System.out.println("Index of " + target + ": " + foundIndex);
    }
}

/*
Expected Output:

Sum: 95
Maximum: 40
Minimum: 5
Reversed Array: 15 40 5 25 10
Index of 25: 3
*/