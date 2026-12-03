public class RecursiveComplexity {

    // Recursive method to calculate the sum from 1 to n.
    static int calculateSum(int n) {

        if (n == 0) {
            return 0;
        }

        return n + calculateSum(n - 1);
    }

    public static void main(String[] args) {

        int n = 5;

        int result = calculateSum(n);

        System.out.println("Sum: " + result);
    }
}

/*
Expected Output:

Sum: 15

Time Complexity: O(n)
Space Complexity: O(n)

Reason:
The method makes n recursive calls.
Each call uses stack memory until the recursion completes.
*/