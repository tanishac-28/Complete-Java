public class ConstantTime {

    public static void main(String[] args) {

        int[] nums = {10, 20, 30, 40, 50};

        // Accessing an array element using its index takes constant time.
        int result = nums[2];

        System.out.println("Element at index 2: " + result);
    }
}

/*
Expected Output:

Element at index 2: 30

Time Complexity: O(1)
Space Complexity: O(1)
*/