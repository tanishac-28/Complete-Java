// Topic: Comparing Objects Using the Comparator Interface

import java.util.Comparator;

class Student {

    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

// Comparator for comparing students by their names.
class NameComparator implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        return s1.name.compareTo(s2.name);
    }
}

public class Question15 {

    public static void main(String[] args) {

        Student s1 = new Student(101, "Rahul");
        Student s2 = new Student(102, "Aman");

        NameComparator comparator = new NameComparator();

        int result = comparator.compare(s1, s2);

        if (result < 0) {
            System.out.println(s1.name + " comes before " + s2.name);
        } else if (result > 0) {
            System.out.println(s1.name + " comes after " + s2.name);
        } else {
            System.out.println("Both students have the same name");
        }

    }
}

/*
Expected Output:

Rahul comes after Aman
*/