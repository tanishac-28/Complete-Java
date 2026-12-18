package Topics.HashMap;

// Topic: HashMap - Custom Objects as Keys
// Question: Use Student objects as keys and demonstrate equals() and hashCode().
// Important Notes: Equal objects must have the same hashCode().

import java.util.HashMap;
import java.util.Objects;

class Student {

    // 1. Declare fields
    private final int id;
    private final String name;

    
    // 2. Create constructor
    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // 3. Override hashCode
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // 4. Override equals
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

    // 5. Override toString
    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "'}";
    }
}

public class HashMapCustomObjectsAsKeys {
    public static void main(String[] args) {

        // 6. Create HashMap
        HashMap<Student, Integer> marks = new HashMap<>();

        // 7. Create objects
        Student s1 = new Student(101, "Aman");
        Student s2 = new Student(102, "Riya");
        Student s3 = new Student(101, "Aman");

        // 8. Insert entries
        marks.put(s1, 85);
        marks.put(s2, 90);

        // 9. Insert equal object
        marks.put(s3, 95);

        // 10. Display map
        System.out.println("HashMap: " + marks);

        // 11. Check equality
        System.out.println("s1 equals s3: " + s1.equals(s3));

        // 12. Check hash codes
        System.out.println("Same HashCode: " +
                (s1.hashCode() == s3.hashCode()));

        // 13. Retrieve using another object
        System.out.println("Marks of Student 101: " +
                marks.get(new Student(101, "Aman")));

        // 14. Display size
        System.out.println("Size: " + marks.size());
    }
}

/*
Expected Output (map order may vary):

HashMap: {
Student{id=101, name='Aman'}=95,
Student{id=102, name='Riya'}=90
}
s1 equals s3: true
Same HashCode: true
Marks of Student 101: 95
Size: 2

Time Complexity:
put() = O(1) average
get() = O(1) average
equals() = O(1)
hashCode() = O(1)

Space Complexity: O(n)
*/