package Topics.Comparable_And_Comparator;

// Topic: Comparable and Comparator

// Question: Sort Student objects using Comparator and Lambda Expression.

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

public class ComparatorUsingLambdaExpression {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Rahul", 75));
        students.add(new Student("Priya", 90));
        students.add(new Student("Aman", 60));
        students.add(new Student("Neha", 85));

        Comparator<Student> byMarks =
                (s1, s2) -> Integer.compare(s1.marks, s2.marks);

        students.sort(byMarks);

        System.out.println("Students sorted by marks:");

        for (Student student : students) {
            System.out.println(student);
        }
    }
}

/*
Expected Output:

Students sorted by marks:
Aman - 60
Rahul - 75
Neha - 85
Priya - 90

Important Notes:
1. Comparator is a functional interface.
2. Lambda expression provides implementation of compare().
3. s1 and s2 represent two Student objects.
4. Lambda reduces the need for an anonymous inner class.
5. Sorting logic remains outside the Student class.

Time Complexity: O(n log n)
Space Complexity: O(n) auxiliary space (sorting implementation dependent).
*/