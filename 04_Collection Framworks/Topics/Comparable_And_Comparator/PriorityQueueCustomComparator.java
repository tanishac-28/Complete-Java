package Topics.Comparable_And_Comparator;

// Topic: Comparable and Comparator
// Question: Sort Student objects in a PriorityQueue by marks in descending order.

import java.util.Comparator;
import java.util.PriorityQueue;

class Student {

    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + " - " + marks;
    }
}

public class PriorityQueueCustomComparator {

    public static void main(String[] args) {

        Comparator<Student> byMarksDescending =
                (s1, s2) -> Integer.compare(s2.marks, s1.marks);

        PriorityQueue<Student> students =
                new PriorityQueue<>(byMarksDescending);

        students.add(new Student("Rahul", 75));
        students.add(new Student("Priya", 90));
        students.add(new Student("Aman", 60));
        students.add(new Student("Neha", 85));

        System.out.println("Students by marks in descending order:");

        while (!students.isEmpty()) {

            System.out.println(students.poll());
        }
    }
}

/*
Expected Output:

Students by marks in descending order:
Priya - 90
Neha - 85
Rahul - 75
Aman - 60

Important Notes:
1. PriorityQueue uses Comparator to determine priority.
2. Higher marks receive higher priority in this example.
3. poll() removes and returns the highest-priority element.
4. PriorityQueue does not guarantee sorted iteration.
5. Repeated poll() operations retrieve elements according to priority.

Time Complexity:
- add(): O(log n)
- poll(): O(log n)
- peek(): O(1)

Space Complexity: O(n).
*/