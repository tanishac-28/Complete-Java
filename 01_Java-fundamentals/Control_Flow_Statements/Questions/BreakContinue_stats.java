public class BreakContinue_stats {
    public static void main(String[] args) {

        // 1. Break Statement
        System.out.println("Break Example:");

        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                break;
            }
            System.out.println(i);
        }

        // 2. Continue Statement
        System.out.println("Continue Example:");

        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                continue;
            }
            System.out.println(i);
        }

        // 3. Labeled Break
        System.out.println("Labeled Break:");

        outer:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    break outer;
                }
                System.out.println(i + " " + j);
            }
        }

        // 4. Labeled Continue
        System.out.println("Labeled Continue:");

        outer:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 2; j++) {
                if (j == 2) {
                    continue outer;
                }
                System.out.println(i + " " + j);
            }
        }
    }
}

/*
Expected Output:

Break Example:
1
2
Continue Example:
1
2
4
5
Labeled Break:
1 1
1 2
1 3
2 1
Labeled Continue:
1 1
2 1
3 1
*/