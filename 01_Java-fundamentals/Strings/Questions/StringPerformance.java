public class StringPerformance {

    public static void main(String[] args) {

        // Example 1: String concatenation
        String result1 = "";

        for (int i = 1; i <= 5; i++) {
            result1 = result1 + i;
        }

        System.out.println("String Result: " + result1);


        // Example 2: StringBuilder
        StringBuilder result2 = new StringBuilder();

        for (int i = 1; i <= 5; i++) {
            result2.append(i);
        }

        System.out.println("StringBuilder Result: " + result2);


        // Example 3: StringBuilder with initial capacity
        StringBuilder result3 = new StringBuilder(50);

        result3.append("Java");
        result3.append(" Programming");

        System.out.println("Result: " + result3);
        System.out.println("Length: " + result3.length());
        System.out.println("Capacity: " + result3.capacity());


        // Example 4: Converting StringBuilder to String
        String finalResult = result3.toString();

        System.out.println("Final String: " + finalResult);
    }
}

/*
Expected Output:

String Result: 12345
StringBuilder Result: 12345
Result: Java Programming
Length: 16
Capacity: 50
Final String: Java Programming
*/