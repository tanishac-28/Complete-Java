package Topics.HashMap;

// Topic: HashMap - Collision Handling and Custom Hash Codes
// Question: Demonstrate hash collisions using custom objects.
// Important Notes: Same hashCode does not mean objects are equal.

import java.util.HashMap;

class Employee {

    // 1. Declare fields
    private final int id;
    private final String name;

    // 2. Create constructor
    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // 3. Force hash collision
    @Override
    public int hashCode() {
        return 100;
    }

    // 4. Compare objects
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

    // 5. Display object
    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "'}";
    }
}

public class HashMapCollisionHandling {
    public static void main(String[] args) {

        // 6. Create HashMap
        HashMap<Employee, Integer> employees = new HashMap<>();

        // 7. Create objects
        Employee e1 = new Employee(101, "Aman");
        Employee e2 = new Employee(102, "Riya");
        Employee e3 = new Employee(101, "Aman");

        // 8. Insert entries
        employees.put(e1, 50000);
        employees.put(e2, 60000);
        employees.put(e3, 55000);

        // 9. Check hash codes
        System.out.println("E1 HashCode: " + e1.hashCode());
        System.out.println("E2 HashCode: " + e2.hashCode());

        // 10. Check equality
        System.out.println("E1 equals E2: " + e1.equals(e2));
        System.out.println("E1 equals E3: " + e1.equals(e3));

        // 11. Display map
        System.out.println("Employee Map: " + employees);

        // 12. Check size
        System.out.println("Map Size: " + employees.size());

        // 13. Retrieve value
        System.out.println("Employee 101 Salary: " +
                employees.get(new Employee(101, "Aman")));
    }
}

/*
Expected Output (map order may vary):

E1 HashCode: 100
E2 HashCode: 100
E1 equals E2: false
E1 equals E3: true
Employee Map: {
Employee{id=101, name='Aman'}=55000,
Employee{id=102, name='Riya'}=60000
}
Map Size: 2
Employee 101 Salary: 55000

Time Complexity:
put() = O(1) average
get() = O(1) average
Worst-case collision handling depends on bucket structure.

Space Complexity: O(n)
*/