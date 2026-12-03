public class ComplexityAnalysis {

    public static void main(String[] args) {

        int n = 5;

        // O(1) - Constant Time
        System.out.println("Constant Time: " + n);

        // O(n) - Linear Time
        System.out.println("Linear Time:");

        for (int i = 1; i <= n; i++) {
            System.out.println(i);
        }

        // O(n^2) - Quadratic Time
        System.out.println("Quadratic Time:");

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // O(log n) - Logarithmic Time
        System.out.println("Logarithmic Time:");

        for (int i = 1; i <= n; i *= 2) {
            System.out.println(i);
        }
    }
}

/*
Expected Output:

Constant Time: 5
Linear Time:
1
2
3
4
5
Quadratic Time:
* * * * *
* * * * *
* * * * *
* * * * *
* * * * *
Logarithmic Time:
1
2
4

Time Complexity: O(n^2)
Space Complexity: O(1)

Overall Time Complexity is O(n^2)
because the quadratic section dominates the other sections.
*/