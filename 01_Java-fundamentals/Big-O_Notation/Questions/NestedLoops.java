public class NestedLoops {

    public static void main(String[] args) {

        int n = 4;

        // Outer loop executes n times.
        for (int i = 1; i <= n; i++) {

            // Inner loop also executes n times for each outer iteration.
            for (int j = 1; j <= n; j++) {
                System.out.println(i + " " + j);
            }
        }
    }
}

/*
Expected Output:

1 1
1 2
1 3
1 4
2 1
2 2
2 3
2 4
3 1
3 2
3 3
3 4
4 1
4 2
4 3
4 4

Total Iterations: 4 * 4 = 16

Time Complexity: O(n^2)
Space Complexity: O(1)
*/