package Topics.HashMap_Working;

// Topic: HashMap Internal Working
// Question: Demonstrate the problem caused by modifying a mutable key after insertion.

import java.util.HashMap;

class Employee {

    int id;

    Employee(int id) {
        this.id = id;
    }

    // Generates hash code using employee ID
    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    // Compares employees based on ID
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Employee)) {
            return false;
        }

        Employee other = (Employee) obj;

        return this.id == other.id;
    }
}

public class HashMapMutableKeyProblem {

    public static void main(String[] args) {

        HashMap<Employee, String> map = new HashMap<>();

        Employee employee = new Employee(101);

        // Inserting employee as key
        map.put(employee, "Java Developer");

        // Retrieving value before modification
        System.out.println("Before Modification: " + map.get(employee));

        // Modifying key after insertion
        employee.id = 202;

        // Retrieving value after modification
        System.out.println("After Modification: " + map.get(employee));

        System.out.println("Map Size: " + map.size());
    }
}

/*
Expected Output:

Before Modification: Java Developer
After Modification: null
Map Size: 1

Important Notes:
1. HashMap uses hashCode() to identify the bucket.
2. Changing key fields can change its hashCode().
3. The entry remains stored in its original bucket.
4. Lookup may fail after modifying the key.
5. Prefer immutable objects as HashMap keys.
6. Avoid modifying fields used in equals() and hashCode().

Time Complexity: Average O(1) for put() and get().
Space Complexity: O(n)
*/