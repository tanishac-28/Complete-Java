package Topics.TreeSet;

/*
 * Topic: TreeSet - Custom Objects Sorting
 *
 * Question:
 * Create a Student class with id and name.
 * Store Student objects in a TreeSet and sort them by marks.
 *
 * Important Notes:
 * - TreeSet needs Comparable or Comparator for custom objects.
 * - Comparator decides the sorting order.
 * - If Comparator returns 0, TreeSet treats objects as duplicates.
 */

import java.util.Comparator;
import java.util.TreeSet;

class Student {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return id + " " + name + " " + marks;
    }
}

public class TreeSetCustomObjects {

    public static void main(String[] args) {

        // 1. Creating TreeSet
        TreeSet<Student> students = new TreeSet<>(
                Comparator.comparingInt((Student s) -> s.marks)
                          .thenComparingInt(s -> s.id)
        );

        // 2. Adding students
        students.add(new Student(103, "Aman", 85));
        students.add(new Student(101, "Riya", 92));
        students.add(new Student(102, "Karan", 85));
        students.add(new Student(104, "Neha", 78));

        // 3. Displaying students
        System.out.println("Students sorted by marks:");

        for (Student student : students) {
            System.out.println(student);
        }
    }
}

/*
 * Expected Output:
 *
 * Students sorted by marks:
 * 104 Neha 78
 * 102 Karan 85
 * 103 Aman 85
 * 101 Riya 92
 *
 * Time Complexity:
 * add() - O(log n)
 *
 * Space Complexity:
 * O(n)
 */