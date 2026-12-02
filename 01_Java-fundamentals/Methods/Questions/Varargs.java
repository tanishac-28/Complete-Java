public class Varargs {

    // Method accepting variable number of integers
    static void printNumbers(int... numbers) {

        for (int number : numbers) {
            System.out.println(number);
        }
    }

    // Method calculating sum using varargs
    static int calculateSum(int... numbers) {

        int sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        return sum;
    }

    // Varargs with a normal parameter
    static void display(String name, int... marks) {

        System.out.println("Name: " + name);

        for (int mark : marks) {
            System.out.println("Mark: " + mark);
        }
    }

    public static void main(String[] args) {

        printNumbers(10, 20, 30);

        System.out.println("Sum: " + calculateSum(10, 20, 30));

        System.out.println("Sum: " + calculateSum(5, 10));

        display("Tanisha", 85, 90, 95);
    }
}

/*
Expected Output:

10
20
30
Sum: 60
Sum: 15
Name: Tanisha
Mark: 85
Mark: 90
Mark: 95
*/