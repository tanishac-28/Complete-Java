public class LinearTime {

    public static void main(String[] args) {

        int[] nums = {10, 20, 30, 40, 50};

        // Traversing an array requires visiting each element once.
        for (int i = 0; i < nums.length; i++) {
            System.out.println(nums[i]);
        }
    }
}

/*
Expected Output:

10
20
30
40
50

Time Complexity: O(n)
Space Complexity: O(1)
*/