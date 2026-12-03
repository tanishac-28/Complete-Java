public class StringBuilderDemo {

    public static void main(String[] args) {

        // Example 1: Creating StringBuilder
        StringBuilder sb = new StringBuilder("Java");

        sb.append(" Programming");

        System.out.println("Append: " + sb);


        // Example 2: Insert
        sb.insert(5, "Language ");

        System.out.println("Insert: " + sb);


        // Example 3: Replace
        sb.replace(0, 4, "Python");

        System.out.println("Replace: " + sb);


        // Example 4: Delete
        sb.delete(0, 7);

        System.out.println("Delete: " + sb);


        // Example 5: Reverse
        StringBuilder word = new StringBuilder("Hello");

        word.reverse();

        System.out.println("Reverse: " + word);


        // Example 6: Length and Capacity
        StringBuilder data = new StringBuilder("Java");

        System.out.println("Length: " + data.length());
        System.out.println("Capacity: " + data.capacity());


        // Example 7: Updating a character
        data.setCharAt(0, 'K');

        System.out.println("Updated: " + data);


        // Example 8: Converting StringBuilder to String
        String result = data.toString();

        System.out.println("String Result: " + result);
    }
}

/*
Expected Output:

Append: Java Programming
Insert: Java Language Programming
Replace: Python Language Programming
Delete: Language Programming
Reverse: olleH
Length: 4
Capacity: 20
Updated: Kava
String Result: Kava
*/