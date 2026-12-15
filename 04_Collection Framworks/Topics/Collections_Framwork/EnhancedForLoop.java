package Topics.Collections_Framwork;

// Topic: Enhanced For Loop

// Question:
// Create an ArrayList and use an enhanced for loop
// to iterate through all its elements.

import java.util.*;

public class EnhancedForLoop {

    public static void main(String[] args) {

        ArrayList<String> languages = new ArrayList<>();

        languages.add("Java");
        languages.add("Python");
        languages.add("C++");
        languages.add("JavaScript");

        // Enhanced for loop
        for (String language : languages) {

            System.out.println(language);
        }
    }
}

/*
Output:

Java
Python
C++
JavaScript

Explanation:
1. Enhanced for loop visits each element.
2. It does not require an index.
3. It is useful for simple traversal.
4. Do not structurally modify an ArrayList
   directly while traversing it with this loop.
*/