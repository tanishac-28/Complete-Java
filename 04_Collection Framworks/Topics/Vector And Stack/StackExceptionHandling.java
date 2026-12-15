// Topic: Stack Exception Handling

// Question:
// Demonstrate EmptyStackException when pop() and peek()
// are called on an empty Stack.

import java.util.Stack;
import java.util.EmptyStackException;

public class StackExceptionHandling {

    public static void main(String[] args) {

        Stack<Integer> numbers = new Stack<>();

        // 1. Check empty Stack
        System.out.println("Is Stack Empty: " + numbers.empty());


        // 2. Safe pop operation
        try {
            System.out.println("Pop: " + numbers.pop());
        } 
        catch (EmptyStackException e) {
            System.out.println("Cannot pop: Stack is empty.");
        }


        // 3. Safe peek operation
        try {
            System.out.println("Peek: " + numbers.peek());
        } 
        catch (EmptyStackException e) {
            System.out.println("Cannot peek: Stack is empty.");
        }


        // 4. Add elements
        numbers.push(10);
        numbers.push(20);

        System.out.println("Stack: " + numbers);


        // 5. Check before pop
        if (!numbers.empty()) {
            System.out.println("Removed: " + numbers.pop());
        }

        
        // 6. Check before peek
        if (!numbers.empty()) {
            System.out.println("Top Element: " + numbers.peek());
        }
    }
}

/*
Output:

Is Stack Empty: true
Cannot pop: Stack is empty.
Cannot peek: Stack is empty.
Stack: [10, 20]
Removed: 20
Top Element: 10

Important:

1. EmptyStackException is an unchecked exception.
2. pop() on an empty Stack throws EmptyStackException.
3. peek() on an empty Stack also throws EmptyStackException.
4. Check empty() before accessing the top element
   when an empty Stack is possible.

Time Complexity:
pop(): O(1)
peek(): O(1)
empty(): O(1)

Space Complexity: O(n)
*/