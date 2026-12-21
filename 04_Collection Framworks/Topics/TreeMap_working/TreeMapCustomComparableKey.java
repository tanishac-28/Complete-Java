package Topics.TreeMap_working;

import java.util.TreeMap;

// Topic: TreeMap - Custom Comparable Key
// Question: Create a TreeMap using a custom Student class
// that implements Comparable and sorts students by roll number.

// Important Notes:
// 1. Comparable defines natural ordering using compareTo().
// 2. TreeMap uses compareTo() when no Comparator is provided.
// 3. If compareTo() returns 0, TreeMap treats keys as equal.

class Student implements Comparable<Student> {

    int rollNo;
    String name;

    Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    // 1. Define natural ordering by roll number
    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.rollNo, other.rollNo);
    }

    @Override
    public String toString() {
        return rollNo + " - " + name;
    }
}

public class TreeMapCustomComparableKey {

    public static void main(String[] args) {

        // 2. Create TreeMap
        TreeMap<Student, String> students = new TreeMap<>();

        // 3. Insert student objects
        students.put(new Student(103, "Aman"), "Java");
        students.put(new Student(101, "Riya"), "Python");
        students.put(new Student(102, "Rahul"), "SQL");

        // 4. Display sorted entries
        System.out.println("Students sorted by Roll Number:");

        for (Student student : students.keySet()) {
            System.out.println(student + " -> " + students.get(student));
        }
    }
}

/*
Expected Output:

Students sorted by Roll Number:
101 - Riya -> Python
102 - Rahul -> SQL
103 - Aman -> Java

Time Complexity:
put()  - O(log n)
get()  - O(log n)

Space Complexity:
O(n)
*/