package Topics.Comparable_And_Comparator;

// Topic: Comparable and Comparator

// Question: Sort TreeMap keys using a custom Comparator based on Student name.

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

class Student {

    int rollNo;
    String name;

    Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    @Override
    public String toString() {
        return rollNo + " - " + name;
    }
}

public class TreeMapCustomComparator {

    public static void main(String[] args) {

        Comparator<Student> byName =
                Comparator.comparing(s -> s.name);

        TreeMap<Student, Integer> students = new TreeMap<>(byName);

        students.put(new Student(103, "Rahul"), 75);
        students.put(new Student(101, "Aman"), 90);
        students.put(new Student(104, "Priya"), 85);
        students.put(new Student(102, "Neha"), 80);

        System.out.println("Students sorted by name:");

        for (Map.Entry<Student, Integer> entry : students.entrySet()) {

            System.out.println(
                    entry.getKey() + " - Marks: " + entry.getValue()
            );
        }
    }
}

/*
Expected Output:

Students sorted by name:
101 - Aman - Marks: 90
102 - Neha - Marks: 80
104 - Priya - Marks: 85
103 - Rahul - Marks: 75

Important Notes:
1. TreeMap sorts keys, not values.
2. Custom Comparator defines key ordering.
3. Student does not need to implement Comparable.
4. Comparator returning 0 treats keys as equivalent.
5. Different students with the same name would be treated as the same key.
6. thenComparingInt() can be used with rollNo as a tie-breaker.

Time Complexity: O(log n) per put() operation.
Space Complexity: O(n).
*/