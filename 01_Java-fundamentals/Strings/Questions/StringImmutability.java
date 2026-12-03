public class StringImmutability {

    public static void main(String[] args) {

        // Example 1: Concatenation
        String name = "Java";

        name.concat(" Programming");

        System.out.println("After concat without assignment: " + name);

        name = name.concat(" Programming");

        System.out.println("After concat with assignment: " + name);


        // Example 2: Replace
        String language = "Java";

        language.replace('J', 'K');

        System.out.println("After replace without assignment: " + language);

        language = language.replace('J', 'K');

        System.out.println("After replace with assignment: " + language);


        // Example 3: Original String remains unchanged
        String original = "Hello";

        String modified = original.toUpperCase();

        System.out.println("Original: " + original);
        System.out.println("Modified: " + modified);
    }
}

/*
Expected Output:

After concat without assignment: Java
After concat with assignment: Java Programming
After replace without assignment: Java
After replace with assignment: Kava
Original: Hello
Modified: HELLO
*/