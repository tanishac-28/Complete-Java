public class ArrayComplexity {

    public static void main(String[] args) {

        int[] nums = {10, 20, 30, 40, 50};

        // Accessing an element by index takes constant time.
        System.out.println("First Element: " + nums[0]);

        // Searching an element requires traversing the array.
        int target = 40;
        boolean found = false;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == target) {
                found = true;
                break;
            }
        }

        System.out.println("Element Found: " + found);
    }
}

/*
Expected Output:

First Element: 10
Element Found: true

Array Access Time Complexity: O(1)
Linear Search Time Complexity: O(n)
Space Complexity: O(1)
*/