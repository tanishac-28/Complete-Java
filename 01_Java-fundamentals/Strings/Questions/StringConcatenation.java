public class StringConcatenation {

    public static void main(String[] args) {

        // Example 1: Using + operator
        String firstName = "Tanisha";
        String lastName = "Choyal";

        String fullName = firstName + " " + lastName;

        System.out.println("Full Name: " + fullName);


        // Example 2: Using concat()
        String first = "Java";
        String second = " Programming";

        String result = first.concat(second);

        System.out.println("Result: " + result);


        // Example 3: Using String.join()
        String language = String.join(" | ", "Java", "Python", "SQL");

        System.out.println("Languages: " + language);


        // Example 4: Concatenating different data types
        String message = "My age is " + 18;

        System.out.println(message);


        // Example 5: Concatenation inside a loop
        String numbers = "";

        for (int i = 1; i <= 5; i++) {
            numbers = numbers + i + " ";
        }

        System.out.println("Numbers: " + numbers);
    }
}

/*
Expected Output:

Full Name: Tanisha Choyal
Result: Java Programming
Languages: Java | Python | SQL
My age is 18
Numbers: 1 2 3 4 5
*/