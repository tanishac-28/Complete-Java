/*
 * Topic: PriorityQueue - Custom Objects
 *
 * Question:
 * Create a PriorityQueue of Student objects and arrange
 * students according to their marks in ascending order.
 *
 * Important Notes:
 * 1. Custom objects need a Comparator or Comparable.
 * 2. Comparator decides priority.
 * 3. Smallest marks will have highest priority here.
 */

import java.util.PriorityQueue;
import java.util.Comparator;

class Student {

    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return name + " - " + marks;
    }
}

public class PriorityQueueCustomObjects {

    public static void main(String[] args) {

        // 1. Creating custom PriorityQueue
        PriorityQueue<Student> students =
                new PriorityQueue<>(
                    Comparator.comparingInt(student -> student.marks)
                );

        // 2. Adding Student objects
        students.offer(new Student("Aman", 85));
        students.offer(new Student("Riya", 92));
        students.offer(new Student("Karan", 70));
        students.offer(new Student("Neha", 80));

        // 3. Displaying by priority
        System.out.println("Students by Marks:");

        while (!students.isEmpty()) {
            System.out.println(students.poll());
        }
    }
}

/*
 * Expected Output:

Students by Marks:
Karan - 70
Neha - 80
Aman - 85
Riya - 92

Time Complexity:
- offer(): O(log n)
- poll(): O(log n)
- peek(): O(1)

Space Complexity: O(n)
*/