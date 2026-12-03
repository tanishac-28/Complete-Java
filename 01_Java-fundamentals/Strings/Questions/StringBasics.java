public class StringBasics {

    public static void main(String[] args) {

        // 1. String literal
        String name = "Tanisha";

        // 2. Using new keyword
        String language = new String("Java");

        // 3. Empty String
        String empty = "";

        // 4. String concatenation
        String message = "Hello " + name;

        // 5. String length
        System.out.println("Name: " + name);
        System.out.println("Language: " + language);
        System.out.println("Empty String Length: " + empty.length());
        System.out.println("Message: " + message);

        // 6. Checking String properties
        System.out.println("Is Name Empty? " + name.isEmpty());
        System.out.println("Name Length: " + name.length());

        // 7. Null String reference
        String value = null;

        System.out.println("Null Reference: " + value);
    }
}

/*
Expected Output:

Name: Tanisha
Language: Java
Empty String Length: 0
Message: Hello Tanisha
Is Name Empty? false
Name Length: 7
Null Reference: null
*/