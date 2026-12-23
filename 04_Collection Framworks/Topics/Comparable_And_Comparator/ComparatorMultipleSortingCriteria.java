package Topics.Comparable_And_Comparator;

// Topic: Comparable and Comparator

// Question: Sort Student objects using multiple sorting criteria:
// 1. Marks in ascending order.
// 2. Name in alphabetical order when marks are equal.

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

public class ComparatorMultipleSortingCriteria {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Rahul", 75));
        students.add(new Student("Priya", 90));
        students.add(new Student("Aman", 75));
        students.add(new Student("Neha", 85));
        students.add(new Student("Rohit", 75));

        Comparator<Student> byMarksAndName =
                Comparator.comparingInt((Student s) -> s.marks)
                          .thenComparing(s -> s.name);

        students.sort(byMarksAndName);

        System.out.println("Students sorted by marks and name:");

        for (Student student : students) {
            System.out.println(student);
        }
    }
}

/*
Expected Output:

Students sorted by marks and name:
Aman - 75
Rahul - 75
Rohit - 75
Neha - 85
Priya - 90

Important Notes:
1. comparingInt() compares marks.
2. thenComparing() checks the second condition.
3. Name is compared only when marks are equal.
4. Multiple sorting conditions can be chained.

Time Complexity: O(n log n)
Space Complexity: O(n) auxiliary space (sorting implementation dependent).
*/