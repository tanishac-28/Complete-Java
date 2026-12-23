package Topics.Comparable_And_Comparator;

// Topic: Comparable and Comparator
// Question: Demonstrate Comparable and Comparator with TreeSet.

import java.util.Comparator;
import java.util.TreeSet;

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

public class TreeSetComparableAndComparator {

    public static void main(String[] args) {

        TreeSet<Student> naturalOrder = new TreeSet<>();

        naturalOrder.add(new Student("Rahul", 75));
        naturalOrder.add(new Student("Priya", 90));
        naturalOrder.add(new Student("Aman", 60));
        naturalOrder.add(new Student("Neha", 85));

        System.out.println("TreeSet using Comparable:");

        for (Student student : naturalOrder) {
            System.out.println(student);
        }

        Comparator<Student> byName =
                Comparator.comparing(s -> s.name);

        TreeSet<Student> customOrder = new TreeSet<>(byName);

        customOrder.add(new Student("Rahul", 75));
        customOrder.add(new Student("Priya", 90));
        customOrder.add(new Student("Aman", 60));
        customOrder.add(new Student("Neha", 85));

        System.out.println("\nTreeSet using Comparator:");

        for (Student student : customOrder) {
            System.out.println(student);
        }
    }
}

/*
Expected Output:

TreeSet using Comparable:
Aman - 60
Rahul - 75
Neha - 85
Priya - 90

TreeSet using Comparator:
Aman - 60
Neha - 85
Priya - 90
Rahul - 75

Important Notes:
1. Comparable defines natural ordering through compareTo().
2. Comparator defines custom ordering through compare().
3. TreeSet automatically maintains sorted order.
4. TreeSet treats comparison result 0 as duplicate.
5. Custom Comparator takes priority over Comparable.

Time Complexity: O(n log n) for n insertions.
Space Complexity: O(n).
*/