public class JaggedArray {

    public static void main(String[] args) {

        // Creating a jagged array
        int[][] numbers = {
            {10, 20},
            {30, 40, 50},
            {60, 70, 80, 90}
        };

        System.out.println("Jagged Array Elements:");

        // Traversing the jagged array
        for (int i = 0; i < numbers.length; i++) {

            for (int j = 0; j < numbers[i].length; j++) {
                System.out.print(numbers[i][j] + " ");
            }

            System.out.println();
        }
    }
}

/*
Expected Output:

Jagged Array Elements:
10 20
30 40 50
60 70 80 90
*/