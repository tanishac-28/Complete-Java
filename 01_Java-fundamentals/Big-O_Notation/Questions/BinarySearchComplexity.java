public class BinarySearchComplexity {

    public static void main(String[] args) {

        int[] nums = {10, 20, 30, 40, 50, 60, 70};

        int target = 50;

        int left = 0;
        int right = nums.length - 1;

        // Binary search repeatedly divides the search space into half.
        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                System.out.println("Element found at index: " + mid);
                break;
            } 
            else if (nums[mid] < target) {
                left = mid + 1;
            } 
            else {
                right = mid - 1;
            }
        }
    }
}

/*
Expected Output:

Element found at index: 4

Time Complexity:
Best Case: O(1)
Average Case: O(log n)
Worst Case: O(log n)

Space Complexity: O(1)
*/