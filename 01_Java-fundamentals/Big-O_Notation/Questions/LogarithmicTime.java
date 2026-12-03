public class LogarithmicTime {

    public static void main(String[] args) {

        int n = 16;

        // The value of i doubles in every iteration.
        for (int i = 1; i <= n; i *= 2) {
            System.out.println(i);
        }
    }
}

/*
Expected Output:

1
2
4
8
16

Total Iterations: 5

Time Complexity: O(log n)
Space Complexity: O(1)
*/