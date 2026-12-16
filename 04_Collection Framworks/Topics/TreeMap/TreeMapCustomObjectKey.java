package Topics.TreeMap;

import java.util.TreeMap;
import java.util.Comparator;

class Student {

    int rollNo;
    String name;
    int marks;

    Student(int rollNo, String name, int marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return rollNo + " - " + name + " - " + marks;
    }
}

public class TreeMapCustomObjectKey {

    // Topic: TreeMap - Custom Object as Key
    // Question: Store Student objects as keys and sort them by marks.
    // Important Notes:
    // 1. Custom keys need Comparable or Comparator.
    // 2. Comparator defines the sorting logic.
    // 3. If comparator returns 0, TreeMap treats keys as equal.
    // 4. Use a tie-breaker to preserve students with equal marks.

    public static void main(String[] args) {

        // 1. Custom Comparator
        TreeMap<Student, String> students =
                new TreeMap<>(
                    Comparator.comparingInt((Student s) -> s.marks)
                              .thenComparingInt(s -> s.rollNo)
                );

        // 2. Insert Students
        students.put(new Student(103, "Aman", 85), "BCA");
        students.put(new Student(101, "Riya", 95), "BCA");
        students.put(new Student(104, "Neha", 75), "BCA");
        students.put(new Student(102, "Rahul", 85), "BCA");

        // 3. Display Sorted Students
        System.out.println("Students Sorted by Marks:");

        for (Student student : students.keySet()) {
            System.out.println(student + " | " + students.get(student));
        }

        // 4. Search Student
        Student searchStudent = new Student(101, "Riya", 95);

        System.out.println(
                "Student Exists: " + students.containsKey(searchStudent)
        );
    }
}

/*
Expected Output:

Students Sorted by Marks:
104 - Neha - 75 | BCA
102 - Rahul - 85 | BCA
103 - Aman - 85 | BCA
101 - Riya - 95 | BCA
Student Exists: true

Time Complexity:
put()          - O(log n)
containsKey()  - O(log n)
Traversal      - O(n)

Space Complexity: O(n)
*/