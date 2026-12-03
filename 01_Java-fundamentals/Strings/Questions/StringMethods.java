public class StringMethods {

    public static void main(String[] args) {

        String text = "Java Programming";

        // 1. length()
        System.out.println("Length: " + text.length());


        // 2. charAt()
        System.out.println("Character at index 2: " + text.charAt(2));


        // 3. substring()
        System.out.println("Substring: " + text.substring(5));


        // 4. contains()
        System.out.println("Contains Java: " + text.contains("Java"));


        // 5. startsWith() and endsWith()
        System.out.println("Starts with Java: " + text.startsWith("Java"));
        System.out.println("Ends with Programming: " + text.endsWith("Programming"));

        
        // 6. indexOf() and lastIndexOf()
        String word = "programming";
        System.out.println("First index of m: " + word.indexOf('m'));
        System.out.println("Last index of m: " + word.lastIndexOf('m'));


        // 7. replace()
        System.out.println("Replace: " + text.replace("Java", "Python"));


        // 8. toUpperCase() and toLowerCase()
        System.out.println("Uppercase: " + text.toUpperCase());
        System.out.println("Lowercase: " + text.toLowerCase());


        // 9. trim() and strip()
        String spaces = "   Hello Java   ";
        System.out.println("Trim: [" + spaces.trim() + "]");
        System.out.println("Strip: [" + spaces.strip() + "]");


        // 10. isEmpty() and isBlank()
        String empty = "";
        String blank = "   ";

        
        System.out.println("Is empty: " + empty.isEmpty());
        System.out.println("Is blank: " + blank.isBlank());
    }
}

/*
Expected Output:

Length: 16
Character at index 2: v
Substring: Programming
Contains Java: true
Starts with Java: true
Ends with Programming: true
First index of m: 6
Last index of m: 9
Replace: Python Programming
Uppercase: JAVA PROGRAMMING
Lowercase: java programming
Trim: [Hello Java]
Strip: [Hello Java]
Is empty: true
Is blank: true
*/