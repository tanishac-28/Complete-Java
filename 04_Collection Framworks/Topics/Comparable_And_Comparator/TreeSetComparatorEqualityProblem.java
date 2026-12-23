package Topics.Comparable_And_Comparator;

// Topic: Comparable and Comparator
// Question: Demonstrate the duplicate problem in TreeSet when Comparator returns 0.

import java.util.Comparator;
import java.util.TreeSet;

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

public class TreeSetComparatorEqualityProblem {

    public static void main(String[] args) {

        Comparator<Student> byMarks =
                Comparator.comparingInt(s -> s.marks);

        TreeSet<Student> students = new TreeSet<>(byMarks);

        students.add(new Student("Rahul", 90));
        students.add(new Student("Priya", 90));
        students.add(new Student("Aman", 75));

        System.out.println("TreeSet Elements:");

        for (Student student : students) {
            System.out.println(student);
        }

        System.out.println("\nTreeSet Size: " + students.size());

        System.out.println(
                "\nPriya added: " +
                students.add(new Student("Priya", 90))
        );
    }
}

/*
Expected Output:

TreeSet Elements:
Aman - 75
Rahul - 90

TreeSet Size: 2

Priya added: false

Important Notes:
1. Comparator compares students only by marks.
2. Rahul and Priya both have 90 marks.
3. Comparator returns 0 for both students.
4. TreeSet treats comparison result 0 as duplicate.
5. The second student is not inserted.
6. Add thenComparing() to distinguish students with equal marks.

Time Complexity: O(log n) per insertion.
Space Complexity: O(n).
*/