package Topics.Comparable_And_Comparator;

// Topic: Comparable and Comparator
// Question: Handle null values during sorting using nullsFirst() and nullsLast().

import java.util.ArrayList;
import java.util.Comparator;

class Student {

    String name;

    Student(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return String.valueOf(name);
    }
}

public class ComparatorNullHandling {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Rahul"));
        students.add(new Student(null));
        students.add(new Student("Aman"));
        students.add(new Student("Priya"));
        students.add(new Student(null));

        Comparator<Student> byNameNullsFirst =
                Comparator.comparing(
                        (Student s) -> s.name,
                        Comparator.nullsFirst(Comparator.naturalOrder())
                );

        students.sort(byNameNullsFirst);

        System.out.println("Nulls First:");

        for (Student student : students) {
            System.out.println(student);
        }

        Comparator<Student> byNameNullsLast =
                Comparator.comparing(
                        (Student s) -> s.name,
                        Comparator.nullsLast(Comparator.naturalOrder())
                );

        students.sort(byNameNullsLast);

        System.out.println("\nNulls Last:");

        for (Student student : students) {
            System.out.println(student);
        }
    }
}

/*
Expected Output:

Nulls First:
null
null
Aman
Priya
Rahul

Nulls Last:
Aman
Priya
Rahul
null
null

Important Notes:
1. nullsFirst() places null values before non-null values.
2. nullsLast() places null values after non-null values.
3. naturalOrder() sorts Strings alphabetically.
4. Comparator handles null name fields without throwing NullPointerException.
5. The Student object itself is never null in this example.

Time Complexity: O(n log n)
Space Complexity: O(n) auxiliary space (sorting implementation dependent).
*/