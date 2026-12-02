import java.util.Scanner;

public class ArrayInput {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Creating an array of size 5
        int[] numbers = new int[5];

        // Taking input from the user
        System.out.println("Enter 5 numbers:");

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = sc.nextInt();
        }

        // Displaying array elements
        System.out.println("Array Elements:");

        for (int number : numbers) {
            System.out.println(number);
        }

        sc.close();
    }
}

/*
Expected Input:

10 20 30 40 50

Expected Output:

Enter 5 numbers:
Array Elements:
10
20
30
40
50
*/