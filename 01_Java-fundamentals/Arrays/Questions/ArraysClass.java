import java.util.Arrays;

public class ArraysClass {

    public static void main(String[] args) {

        int[] numbers = {50, 20, 40, 10, 30};

        // 1. toString() - Display array
        System.out.println("Original Array: " + Arrays.toString(numbers));

        // 2. sort() - Sort array in ascending order
        Arrays.sort(numbers);
        System.out.println("Sorted Array: " + Arrays.toString(numbers));

        // 3. binarySearch() - Search an element in sorted array
        int result = Arrays.binarySearch(numbers, 30);
        System.out.println("Index of 30: " + result);

        // 4. equals() - Compare two arrays
        int[] another = {10, 20, 30, 40, 50};
        System.out.println("Arrays Equal: " + Arrays.equals(numbers, another));

        // 5. fill() - Fill all elements with a value
        int[] values = new int[5];
        Arrays.fill(values, 100);
        System.out.println("Filled Array: " + Arrays.toString(values));

        // 6. copyOf() - Copy an array
        int[] copied = Arrays.copyOf(numbers, numbers.length);
        System.out.println("Copied Array: " + Arrays.toString(copied));
    }
}

/*
Expected Output:

Original Array: [50, 20, 40, 10, 30]
Sorted Array: [10, 20, 30, 40, 50]
Index of 30: 2
Arrays Equal: true
Filled Array: [100, 100, 100, 100, 100]
Copied Array: [10, 20, 30, 40, 50]
*/