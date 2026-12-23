package Topics.Comparable_And_Comparator;

// Topic: Comparable and Comparator

// Question: Demonstrate Comparator consistency with equals().

import java.util.Comparator;
import java.util.TreeSet;

class Student {

    int rollNo;
    String name;

    Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Student)) {
            return false;
        }

        Student other = (Student) obj;

        return rollNo == other.rollNo;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(rollNo);
    }

    @Override
    public String toString() {
        return rollNo + " - " + name;
    }
}

public class ComparatorConsistencyWithEquals {

    public static void main(String[] args) {

        Student s1 = new Student(101, "Rahul");
        Student s2 = new Student(101, "Rahul Sharma");

        System.out.println("equals(): " + s1.equals(s2));

        Comparator<Student> byName =
                Comparator.comparing(s -> s.name);

        System.out.println(
                "Comparator result: " + byName.compare(s1, s2)
        );

        TreeSet<Student> students = new TreeSet<>(byName);

        students.add(s1);
        students.add(s2);

        System.out.println("\nTreeSet Elements:");

        for (Student student : students) {
            System.out.println(student);
        }

        System.out.println("\nTreeSet Size: " + students.size());
    }
}

/*
Expected Output:

equals(): true
Comparator result: -10

TreeSet Elements:
101 - Rahul
101 - Rahul Sharma

TreeSet Size: 2

Important Notes:
1. equals() compares students using rollNo.
2. Comparator compares students using name.
3. equals() returns true because both roll numbers are 101.
4. Comparator returns a non-zero result because names differ.
5. TreeSet treats objects as duplicates only when Comparator returns 0.
6. Ideally, Comparator ordering should be consistent with equals().

Time Complexity:
- equals(): O(1)
- compare(): O(name length)
- TreeSet insertion: O(log n)

Space Complexity: O(n).
*/