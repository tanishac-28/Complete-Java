public class StringComparison {

    public static void main(String[] args) {

        // Example 1: Comparing String references
        String first = "Java";
        String second = "Java";

        System.out.println(first == second);


        // Example 2: Comparing String contents
        String third = new String("Java");

        System.out.println(first.equals(third));


        // Example 3: Case-insensitive comparison
        String language1 = "JAVA";
        String language2 = "java";

        System.out.println(language1.equalsIgnoreCase(language2));


        // Example 4: Using compareTo()
        String a = "Apple";
        String b = "Banana";

        System.out.println(a.compareTo(b));


        // Example 5: Comparing equal Strings
        String x = "Hello";
        String y = "Hello";

        System.out.println(x.compareTo(y));


        // Example 6: Comparing in reverse order
        System.out.println(b.compareTo(a));
    }
}

/*
Expected Output:

true
true
true
-1
0
1
*/