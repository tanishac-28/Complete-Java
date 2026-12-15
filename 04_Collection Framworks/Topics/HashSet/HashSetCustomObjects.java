package Topics.HashSet;

/*
 * Topic: HashSet - Custom Objects
 *
 * Question:
 * Create custom Student objects and demonstrate duplicate
 * handling using equals() and hashCode().
 *
 * Important Notes:
 * 1. HashSet uses hashCode() to identify the bucket.
 * 2. equals() checks whether objects are logically equal.
 * 3. Equal objects must have equal hash codes.
 * 4. Overriding only equals() is not sufficient.
 */

import java.util.HashSet;
import java.util.Set;

class Student {

    private int id;
    private String name;

    // 1. Constructor
    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // 2. Overriding equals()
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Student)) {
            return false;
        }

        Student other = (Student) obj;

        return this.id == other.id;
    }

    // 3. Overriding hashCode()
    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    // 4. Displaying Object
    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "'}";
    }
}

public class HashSetCustomObjects {

    public static void main(String[] args) {

        Set<Student> students = new HashSet<>();

        // 1. Creating Objects
        Student s1 = new Student(101, "Aman");
        Student s2 = new Student(102, "Riya");
        Student s3 = new Student(101, "Aman Sharma");

        // 2. Adding Objects
        students.add(s1);
        students.add(s2);
        students.add(s3);

        System.out.println("Students: " + students);

        // 3. Checking Size
        System.out.println("Set Size: " + students.size());

        // 4. Checking Duplicate
        System.out.println("s1 Equals s3: " + s1.equals(s3));

        // 5. Checking Hash Codes
        System.out.println("s1 HashCode: " + s1.hashCode());
        System.out.println("s3 HashCode: " + s3.hashCode());

        // 6. Checking Contains
        System.out.println(
            "Contains Student 101: " +
            students.contains(new Student(101, "Another Name"))
        );
    }
}

/*
 * Possible Output:
 *
 * Students: [
 *   Student{id=101, name='Aman'},
 *   Student{id=102, name='Riya'}
 * ]
 * Set Size: 2
 * s1 Equals s3: true
 * s1 HashCode: 101
 * s3 HashCode: 101
 * Contains Student 101: true
 *
 * Note:
 * HashSet iteration order is not guaranteed.
 *
 * Important Contract:
 * 1. If a.equals(b) is true, then hashCode() must be equal.
 * 2. If hash codes are equal, objects may still be unequal.
 * 3. Fields used in equals() and hashCode() should not be
 *    modified while the object is stored in HashSet.
 *
 * Time Complexity:
 * add(), contains(): O(1) average.
 *
 * Space Complexity:
 * O(n).
 */