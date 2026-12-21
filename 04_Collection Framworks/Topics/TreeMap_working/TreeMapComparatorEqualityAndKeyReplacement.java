package Topics.TreeMap_working;

import java.util.TreeMap;
import java.util.Comparator;

// Topic: TreeMap - Comparator Equality and Key Replacement
// Question: Demonstrate how TreeMap handles different keys
// when a Comparator returns 0 for both keys.

// Important Notes:
// 1. Comparator returning 0 means both keys are equal for TreeMap.
// 2. The new value replaces the existing value.
// 3. The existing key object generally remains in the TreeMap.

class Employee {

    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}

public class TreeMapComparatorEqualityAndKeyReplacement {

    public static void main(String[] args) {

        // 1. Compare employees only by ID
        Comparator<Employee> comparator = (e1, e2) ->
                Integer.compare(e1.id, e2.id);

        // 2. Create TreeMap using custom Comparator
        TreeMap<Employee, String> employees = new TreeMap<>(comparator);

        // 3. Insert first employee
        Employee emp1 = new Employee(101, "Aman");
        employees.put(emp1, "Developer");

        // 4. Insert another employee with the same ID
        Employee emp2 = new Employee(101, "Rahul");
        employees.put(emp2, "Tester");

        // 5. Display TreeMap
        System.out.println("TreeMap Entries:");

        for (Employee employee : employees.keySet()) {
            System.out.println(employee + " -> " + employees.get(employee));
        }

        // 6. Check size
        System.out.println("Size: " + employees.size());
    }
}

/*
Expected Output:

TreeMap Entries:
101 - Aman -> Tester
Size: 1

Time Complexity:
put()  - O(log n)
get()  - O(log n)

Space Complexity:
O(n)
*/
