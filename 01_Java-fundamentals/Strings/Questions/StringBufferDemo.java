public class StringBufferDemo {

    public static void main(String[] args) {

        // Example 1: Creating StringBuffer
        StringBuffer sb = new StringBuffer("Java");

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
        StringBuffer word = new StringBuffer("Hello");

        word.reverse();

        System.out.println("Reverse: " + word);


        // Example 6: Length and Capacity
        StringBuffer data = new StringBuffer("Java");

        System.out.println("Length: " + data.length());
        System.out.println("Capacity: " + data.capacity());


        // Example 7: Convert to String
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
String Result: Java
*/