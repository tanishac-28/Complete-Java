public class All_imp_patterns {
    public static void main(String[] args) {

        int n = 5;

        // 1. Solid Square
        System.out.println("1. Solid Square");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // 2. Rectangle
        System.out.println("\n2. Rectangle");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 7; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // 3. Right-Angled Triangle
        System.out.println("\n3. Right-Angled Triangle");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // 4. Inverted Right-Angled Triangle
        System.out.println("\n4. Inverted Triangle");
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // 5. Right-Aligned Triangle
        System.out.println("\n5. Right-Aligned Triangle");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // 6. Pyramid
        System.out.println("\n6. Pyramid");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // 7. Inverted Pyramid
        System.out.println("\n7. Inverted Pyramid");
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // 8. Diamond
        System.out.println("\n8. Diamond");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // 9. Hollow Square
        System.out.println("\n9. Hollow Square");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        // 10. Hollow Rectangle
        System.out.println("\n10. Hollow Rectangle");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 7; j++) {
                if (i == 1 || i == 3 || j == 1 || j == 7) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        // 11. Hollow Right-Angled Triangle
        System.out.println("\n11. Hollow Triangle");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if (j == 1 || j == i || i == n) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        // 12. Hollow Pyramid
        System.out.println("\n12. Hollow Pyramid");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                if (j == 1 || j == 2 * i - 1 || i == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        // 13. Hollow Diamond
        System.out.println("\n13. Hollow Diamond");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                if (j == 1 || j == 2 * i - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                if (j == 1 || j == 2 * i - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        // 14. Butterfly
        System.out.println("\n14. Butterfly");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // 15. Hourglass
        System.out.println("\n15. Hourglass");
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = 2; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // 16. X Pattern
        System.out.println("\n16. X Pattern");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i == j || i + j == n + 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        // 17. Plus Pattern
        System.out.println("\n17. Plus Pattern");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i == 3 || j == 3) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        // 18. Zigzag Pattern
        System.out.println("\n18. Zigzag Pattern");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 13; j++) {
                if ((i == 1 && j % 4 == 1) ||
                    (i == 2 && j % 2 == 1) ||
                    (i == 3 && j % 4 == 3)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        // 19. Floyd's Triangle
        System.out.println("\n19. Floyd's Triangle");
        int number = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(number + " ");
                number++;
            }
            System.out.println();
        }

        // 20. 0-1 Triangle
        System.out.println("\n20. 0-1 Triangle");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if ((i + j) % 2 == 0) {
                    System.out.print("1 ");
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }
}





/*
==================== EXPECTED OUTPUTS ====================

1. SOLID SQUARE
* * * * *
* * * * *
* * * * *
* * * * *
* * * * *

2. RECTANGLE
* * * * * * *
* * * * * * *
* * * * * * *

3. RIGHT-ANGLED TRIANGLE
*
* *
* * *
* * * *
* * * * *

4. INVERTED TRIANGLE
* * * * *
* * * *
* * *
* *
*

5. RIGHT-ALIGNED TRIANGLE
        *
      * *
    * * *
  * * * *
* * * * *

6. PYRAMID
    *
   ***
  *****
 *******
*********

7. INVERTED PYRAMID
*********
 *******
  *****
   ***
    *

8. DIAMOND
    *
   ***
  *****
 *******
*********
 *******
  *****
   ***
    *

9. HOLLOW SQUARE
* * * * *
*       *
*       *
*       *
* * * * *

10. HOLLOW RECTANGLE
* * * * * * *
*           *
* * * * * * *

11. HOLLOW RIGHT-ANGLED TRIANGLE
*
* *
*   *
*     *
* * * * *

12. HOLLOW PYRAMID
    *
   * *
  *   *
 *     *
*********

13. HOLLOW DIAMOND
    *
   * *
  *   *
 *     *
*       *
 *     *
  *   *
   * *
    *

14. BUTTERFLY
*        *
**      **
***    ***
****  ****
**********
****  ****
***    ***
**      **
*        *

15. HOURGLASS
*********
 *******
  *****
   ***
    *
   ***
  *****
 *******
*********

16. X PATTERN
*   *
 * *
  *
 * *
*   *

17. PLUS PATTERN
    *
    *
* * * * *
    *
    *

18. ZIGZAG PATTERN
*   *   *   *
 * * * * * *
  *   *   *

19. FLOYD'S TRIANGLE
1
2 3
4 5 6
7 8 9 10
11 12 13 14 15

20. 0-1 TRIANGLE
1
0 1
1 0 1
0 1 0 1
1 0 1 0 1

==========================================================
*/