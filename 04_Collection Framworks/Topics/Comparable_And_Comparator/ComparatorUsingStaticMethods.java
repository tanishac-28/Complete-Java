package Topics.Comparable_And_Comparator;

// Topic: Comparable and Comparator

// Question: Sort Student objects using Comparator static methods.

import java.util.ArrayList;
import java.util.Comparator;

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

public class ComparatorUsingStaticMethods {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Rahul", 75));
        students.add(new Student("Priya", 90));
        students.add(new Student("Aman", 75));
        students.add(new Student("Neha", 85));

        Comparator<Student> byMarks =
                Comparator.comparingInt(s -> s.marks);

        Comparator<Student> byName =
                Comparator.comparing(s -> s.name);

        students.sort(byMarks);

        System.out.println("Sorted by marks:");

        for (Student student : students) {
            System.out.println(student);
        }

        students.sort(byName);

        System.out.println("\nSorted by name:");

        for (Student student : students) {
            System.out.println(student);
        }
    }
}

/*
Expected Output:

Sorted by marks:
Rahul - 75
Aman - 75
Neha - 85
Priya - 90

Sorted by name:
Aman - 75
Neha - 85
Priya - 90
Rahul - 75

Important Notes:
1. Comparator.comparingInt() compares integer fields.
2. Comparator.comparing() compares fields using natural ordering.
3. Both methods return a Comparator.
4. The same list can be sorted using different Comparators.
5. Equal marks preserve no guaranteed relative order unless a tie-breaker is specified.

Time Complexity: O(n log n) per sorting operation.
Space Complexity: O(n) auxiliary space (sorting implementation dependent).
*/