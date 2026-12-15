// Topic: Choosing the Right Collection

// Question:
// Choose suitable collections for different requirements:
// 1. Frequent indexed access.
// 2. Frequent insertion and removal at both ends.
// 3. Unique elements.
// 4. Key-value storage.
// 5. FIFO processing.
// 6. LIFO processing.

import java.util.*;

public class ChoosingRightCollections {

    public static void main(String[] args) {

        // 1. Frequent indexed access -> ArrayList
        List<Integer> marks = new ArrayList<>();

        marks.add(85);
        marks.add(90);
        marks.add(95);

        System.out.println("ArrayList: " + marks);
        System.out.println("Second Mark: " + marks.get(1));

        
        // 2. Insertion and removal at both ends -> LinkedList
        LinkedList<Integer> tasks = new LinkedList<>();

        tasks.addFirst(10);
        tasks.addLast(20);
        tasks.addFirst(5);

        System.out.println("LinkedList: " + tasks);

        tasks.removeFirst();
        tasks.removeLast();

        System.out.println("After Removal: " + tasks);


        // 3. Unique elements -> HashSet
        Set<Integer> uniqueNumbers = new HashSet<>();

        uniqueNumbers.add(10);
        uniqueNumbers.add(20);
        uniqueNumbers.add(10);
        uniqueNumbers.add(30);

        System.out.println("HashSet: " + uniqueNumbers);


        // 4. Key-value storage -> HashMap
        Map<Integer, String> students = new HashMap<>();

        students.put(1, "Aman");
        students.put(2, "Riya");
        students.put(3, "Rahul");

        System.out.println("HashMap: " + students);


        // 5. FIFO processing -> ArrayDeque as Queue
        Queue<Integer> queue = new ArrayDeque<>();

        queue.offer(100);
        queue.offer(200);
        queue.offer(300);

        System.out.println("Queue: " + queue);
        System.out.println("Processed: " + queue.poll());

        
        // 6. LIFO processing -> ArrayDeque as Stack
        Deque<Integer> stack = new ArrayDeque<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Stack: " + stack);
        System.out.println("Removed: " + stack.pop());
    }
}

/*
Output:

ArrayList: [85, 90, 95]
Second Mark: 90
LinkedList: [5, 10, 20]
After Removal: [10]
HashSet: [10, 20, 30]
HashMap: {1=Aman, 2=Riya, 3=Rahul}
Queue: [100, 200, 300]
Processed: 100
Stack: [30, 20, 10]
Removed: 30

Note:
HashSet and HashMap iteration order is not guaranteed.
Their displayed order above is only illustrative.

Collection Selection:

ArrayList -> Indexed access
LinkedList -> Operations at both ends
HashSet -> Unique elements
HashMap -> Key-value pairs
ArrayDeque -> Queue and Stack operations

Time Complexity:
ArrayList get(): O(1)
LinkedList addFirst/removeFirst(): O(1)
HashSet add/contains(): Average O(1)
HashMap put/get(): Average O(1)
ArrayDeque offer/poll/push/pop(): O(1)

Space Complexity: O(n)
*/