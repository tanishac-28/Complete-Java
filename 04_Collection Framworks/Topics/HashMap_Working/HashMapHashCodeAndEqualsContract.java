package Topics.HashMap_Working;

// Topic: HashMap Internal Working
// Question: Demonstrate the hashCode() and equals() contract using custom objects as keys.

import java.util.HashMap;
import java.util.Objects;

class Student {

    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Generates hash code using student ID
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // Compares students based on ID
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
}

public class HashMapHashCodeAndEqualsContract {

    public static void main(String[] args) {

        HashMap<Student, String> map = new HashMap<>();

        // Creating two different objects with the same ID
        Student s1 = new Student(101, "Tanisha");
        Student s2 = new Student(101, "Rahul");

        // Inserting both objects as keys
        map.put(s1, "Java");
        map.put(s2, "Python");

        // Displaying results
        System.out.println("Map Size: " + map.size());
        System.out.println("Value using s1: " + map.get(s1));
        System.out.println("Value using s2: " + map.get(s2));
    }
}

/*
Expected Output:

Map Size: 1
Value using s1: Python
Value using s2: Python

Important Notes:
1. hashCode() generates the hash code of an object.
2. equals() checks logical equality between objects.
3. If two objects are equal, their hash codes must be equal.
4. Same hash codes do not guarantee that objects are equal.
5. HashMap uses hashCode() and equals() to identify duplicate keys.
6. When equal keys are inserted, the previous value gets replaced.

Time Complexity: Average O(1) for put() and get().
Space Complexity: O(n)
*/