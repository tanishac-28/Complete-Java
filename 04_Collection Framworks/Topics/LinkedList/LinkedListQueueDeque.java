package Topics.LinkedList;


// Topic: LinkedList as Queue and Deque

// Question:
// Demonstrate offer(), poll(), peek(), addFirst(),
// addLast(), removeFirst(), removeLast(), push() and pop().

import java.util.LinkedList;

public class LinkedListQueueDeque {

    public static void main(String[] args) {

        LinkedList<Integer> numbers = new LinkedList<>();

        // 1. Queue operations (FIFO)
        numbers.offer(10);
        numbers.offer(20);
        numbers.offer(30);

        System.out.println("Queue: " + numbers);

        System.out.println("Peek: " + numbers.peek());

        System.out.println("Poll: " + numbers.poll());

        System.out.println("Queue after poll: " + numbers);


        // 2. Deque operations
        numbers.addFirst(5);
        numbers.addLast(40);

        System.out.println("After adding at both ends: " + numbers);

        System.out.println("First: " + numbers.getFirst());
        System.out.println("Last: " + numbers.getLast());

        numbers.removeFirst();
        numbers.removeLast();

        System.out.println("After removing both ends: " + numbers);

        
        // 3. Stack operations (LIFO)
        numbers.push(100);
        numbers.push(200);
        numbers.push(300);

        System.out.println("Stack: " + numbers);

        System.out.println("Pop: " + numbers.pop());

        System.out.println("Stack after pop: " + numbers);

        System.out.println("Peek: " + numbers.peek());
    }
}

/*
Output:

Queue: [10, 20, 30]
Peek: 10
Poll: 10
Queue after poll: [20, 30]
After adding at both ends: [5, 20, 30, 40]
First: 5
Last: 40
After removing both ends: [20, 30]
Stack: [300, 200, 100, 20, 30]
Pop: 300
Stack after pop: [200, 100, 20, 30]
Peek: 200

Important:

Queue (FIFO):
offer() -> Inserts at the end.
poll()  -> Removes from the beginning.
peek()  -> Retrieves the first element.

Deque:
addFirst() / addLast()
removeFirst() / removeLast()

Stack (LIFO):
push() -> Inserts at the beginning.
pop()  -> Removes from the beginning.

Time Complexity:
Queue offer/poll/peek: O(1)
Deque insertion/removal at ends: O(1)
Stack push/pop/peek: O(1)

Space Complexity: O(n)
*/