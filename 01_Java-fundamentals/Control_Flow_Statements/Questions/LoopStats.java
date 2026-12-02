public class LoopStats {

    public static void main(String[] args) {

        // 1. For Loop
        System.out.println("For Loop:");

        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        // 2. While Loop
        System.out.println("While Loop:");

        int i = 1;

        while (i <= 5) {
            System.out.println(i);
            i++;
        }

        // 3. Do-While Loop
        System.out.println("Do-While Loop:");

        int j = 1;

        do {
            System.out.println(j);
            j++;
        } while (j <= 5);

        // 4. Enhanced For Loop
        System.out.println("Enhanced For Loop:");

        int[] nums = {10, 20, 30, 40, 50};

        for (int num : nums) {
            System.out.println(num);
        }
    }
}

/*
Expected Output:

For Loop:
1
2
3
4
5
While Loop:
1
2
3
4
5
Do-While Loop:
1
2
3
4
5
Enhanced For Loop:
10
20
30
40
50
*/