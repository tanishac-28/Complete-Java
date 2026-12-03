public class StringPool {

    public static void main(String[] args) {

        // Example 1: Same String literals
        String first = "Java";
        String second = "Java";

        System.out.println(first == second);


        // Example 2: Using new keyword
        String third = new String("Java");

        System.out.println(first == third);


        // Example 3: Comparing contents
        System.out.println(first.equals(third));


        // Example 4: Using intern()
        String fourth = third.intern();

        System.out.println(first == fourth);


        // Example 5: Different String values
        String a = "Python";
        String b = "Java";

        System.out.println(a == b);
    }
}

/*
Expected Output:

true
false
true
true
false
*/