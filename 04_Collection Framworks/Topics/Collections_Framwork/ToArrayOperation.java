package Topics.Collections_Framwork;

// Topic: toArray()

// Question:
// Create an ArrayList and convert it into an array
// using both forms of toArray().

import java.util.*;

public class ToArrayOperation {

    public static void main(String[] args) {

        ArrayList<String> languages = new ArrayList<>();

        languages.add("Java");
        languages.add("Python");
        languages.add("C++");

        // toArray() - returns Object[]
        Object[] array1 = languages.toArray();

        System.out.println("Object Array:");

        for (Object language : array1) {
            System.out.println(language);
        }

        // toArray(T[] a) - returns String[]
        String[] array2 = languages.toArray(new String[0]);

        System.out.println("String Array:");

        for (String language : array2) {
            System.out.println(language);
        }
    }
}

/*
Output:

Object Array:
Java
Python
C++

String Array:
Java
Python
C++

Explanation:
1. toArray() converts a Collection into Object[].
2. toArray(new String[0]) returns a String[].
3. The original ArrayList remains unchanged.

Time Complexity: O(n)
Space Complexity: O(n)
*/