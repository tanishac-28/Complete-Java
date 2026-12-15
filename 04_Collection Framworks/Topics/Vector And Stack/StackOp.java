// Topic: Stack

// Question:
// Demonstrate Stack operations using Java Stack class.

import java.util.Stack;

public class StackOp {

    public static void main(String[] args) {

        Stack<Integer> numbers = new Stack<>();

        // 1. Push elements
        numbers.push(10);
        numbers.push(20);
        numbers.push(30);
        numbers.push(40);

        System.out.println("Original Stack: " + numbers);


        // 2. Peek
        System.out.println("Top Element: " + numbers.peek());


        // 3. Pop
        System.out.println("Removed Element: " + numbers.pop());

        System.out.println("After Pop: " + numbers);


        // 4. Search
        System.out.println("Search 20: " + numbers.search(20));
        System.out.println("Search 10: " + numbers.search(10));
        System.out.println("Search 100: " + numbers.search(100));


        // 5. Check Empty
        System.out.println("Is Empty: " + numbers.empty());


        // 6. Size
        System.out.println("Stack Size: " + numbers.size());


        // 7. Push another element
        numbers.push(50);

        System.out.println("After Push: " + numbers);

        
        // 8. Remove all elements
        while (!numbers.empty()) {
            System.out.println("Popped: " + numbers.pop());
        }

        System.out.println("Final Stack: " + numbers);
        System.out.println("Is Empty: " + numbers.empty());
    }
}

/*
Output:

Original Stack: [10, 20, 30, 40]
Top Element: 40
Removed Element: 40
After Pop: [10, 20, 30]
Search 20: 2
Search 10: 3
Search 100: -1
Is Empty: false
Stack Size: 3
After Push: [10, 20, 30, 50]
Popped: 50
Popped: 30
Popped: 20
Popped: 10
Final Stack: []
Is Empty: true

Important:

push()   -> Adds element at the top.
pop()    -> Removes and returns top element.
peek()   -> Returns top element without removing it.
search() -> Returns 1-based position from the top.
empty()  -> Checks whether Stack is empty.

If element is not found, search() returns -1.

Time Complexity:
push(): O(1)
pop(): O(1)
peek(): O(1)
search(): O(n)
empty(): O(1)

Space Complexity: O(n)
*/