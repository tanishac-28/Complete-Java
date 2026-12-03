public class StringComplexity {

    public static void main(String[] args) {

        String str = "Java";

        // Accessing a character by index takes constant time.
        System.out.println("Character at index 1: " + str.charAt(1));

        // Traversing a string takes linear time.
        for (int i = 0; i < str.length(); i++) {
            System.out.println(str.charAt(i));
        }
    }
}

/*
Expected Output:

Character at index 1: a
J
a
v
a

String Character Access Time Complexity: O(1)
String Traversal Time Complexity: O(n)
Space Complexity: O(1)
*/