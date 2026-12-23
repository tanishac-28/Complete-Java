package Topics.Comparable_And_Comparator;

// Topic: Comparable and Comparator

// Question: Sort Student objects using reversed() and thenComparing().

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

public class ComparatorReversedAndThenComparing {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Rahul", 75));
        students.add(new Student("Priya", 90));
        students.add(new Student("Aman", 75));
        students.add(new Student("Neha", 85));
        students.add(new Student("Rohit", 90));

        Comparator<Student> byMarksAndName =
                Comparator.comparingInt((Student s) -> s.marks)
                          .reversed()
                          .thenComparing(s -> s.name);

        students.sort(byMarksAndName);

        System.out.println("Students sorted by marks descending and name ascending:");

        for (Student student : students) {
            System.out.println(student);
        }
    }
}

/*
Expected Output:

Students sorted by marks descending and name ascending:
Priya - 90
Rohit - 90
Neha - 85
Aman - 75
Rahul - 75

Important Notes:
1. comparingInt() compares marks.
2. reversed() reverses the marks sorting order.
3. thenComparing() compares names when marks are equal.
4. Marks are sorted descending, but names remain ascending.

Time Complexity: O(n log n)
Space Complexity: O(n) auxiliary space (sorting implementation dependent).
*/
