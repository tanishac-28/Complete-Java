// Topic: ListIterator Index Operations

// Question:
// Create an ArrayList containing 10, 20, 30, 40.
// Use nextIndex() and previousIndex() to check
// the cursor position before and after traversal.

import java.util.*;

public class ListIteratorIndex {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        ListIterator<Integer> itr = numbers.listIterator();

        System.out.println("Initial nextIndex: " + itr.nextIndex());
        System.out.println("Initial previousIndex: " + itr.previousIndex());

        // Move cursor forward
        System.out.println("Next Element: " + itr.next());

        System.out.println("After next():");
        System.out.println("nextIndex: " + itr.nextIndex());
        System.out.println("previousIndex: " + itr.previousIndex());

        // Move cursor backward
        System.out.println("Previous Element: " + itr.previous());

        System.out.println("After previous():");
        System.out.println("nextIndex: " + itr.nextIndex());
        System.out.println("previousIndex: " + itr.previousIndex());
    }
}

/*
Output:

Initial nextIndex: 0
Initial previousIndex: -1
Next Element: 10
After next():
nextIndex: 1
previousIndex: 0
Previous Element: 10
After previous():
nextIndex: 0
previousIndex: -1

Explanation:

1. nextIndex() returns the index of the element
   that would be returned by next().
2. previousIndex() returns the index of the element
   that would be returned by previous().
3. Initially, cursor is before the first element.
4. After next(), cursor moves one position forward.
5. After previous(), cursor moves one position backward.

Time Complexity: O(1) per operation.
Space Complexity: O(1) auxiliary space.
*/