public class TwoDimensionalArray {

    public static void main(String[] args) {

        // Creating a 2D array with 2 rows and 3 columns
        int[][] matrix = {
            {10, 20, 30},
            {40, 50, 60}
        };

        // Traversing the 2D array
        
        System.out.println("Matrix Elements:");

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }

            System.out.println();
        }
    }
}

/*
Expected Output:

Matrix Elements:
10 20 30
40 50 60
*/