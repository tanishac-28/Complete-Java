public class NestedLoops {
    public static void main(String[] args) {

        // 1. Basic Nested Loop
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }

        // 2. Right-Angled Triangle Pattern
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // 3. Multiplication Table (1 to 3)
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print(i * j + " ");
            }
            System.out.println();
        }
    }
}

/*
Expected Output:

1 2 3
1 2 3
1 2 3

*
* *
* * *
* * * *

1 2 3 4 5
2 4 6 8 10
3 6 9 12 15
*/