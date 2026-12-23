package Topics.Comparable_And_Comparator;

// Topic: Comparable and Comparator

// Question: Sort the same Student objects using both Comparable and Comparator.

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Collections;

class Student implements Comparable<Student> {

    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Student other) {

        return Integer.compare(this.marks, other.marks);
    }

    @Override
    public String toString() {
        return name + " - " + marks;
    }
}

public class ComparableVsComparatorSameClass {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Rahul", 75));
        students.add(new Student("Priya", 90));
        students.add(new Student("Aman", 60));
        students.add(new Student("Neha", 85));

        // Natural ordering using Comparable
        Collections.sort(students);

        System.out.println("Sorting using Comparable:");

        for (Student student : students) {
            System.out.println(student);
        }

        // Custom ordering using Comparator
        Comparator<Student> byName =
                Comparator.comparing(s -> s.name);

        students.sort(byName);

        System.out.println("\nSorting using Comparator:");

        for (Student student : students) {
            System.out.println(student);
        }
    }
}

/*
Expected Output:

Sorting using Comparable:
Aman - 60
Rahul - 75
Neha - 85
Priya - 90

Sorting using Comparator:
Aman - 60
Neha - 85
Priya - 90
Rahul - 75

Important Notes:
1. Student implements Comparable<Student>.
2. compareTo() defines natural ordering by marks.
3. Comparator defines custom ordering by name.
4. The same class can use both interfaces.
5. Comparator can override the natural ordering for a particular sorting operation.

Time Complexity: O(n log n) per sorting operation.
Space Complexity: O(n) auxiliary space (sorting implementation dependent).
*/