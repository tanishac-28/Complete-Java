// Topic: Demonstrating the clone() Method

public class Question9 {

    public static void main(String[] args) throws CloneNotSupportedException {

        Student s1 = new Student(101, "Rahul");

        // Creating a copy of the original object.
        Student s2 = s1.clone();

        System.out.println("Original Student: " + s1.id + " " + s1.name);

        System.out.println("Cloned Student: " + s2.id + " " + s2.name);

        System.out.println("Are both references same? " + (s1 == s2));

    }
}

class Student implements Cloneable {

    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Overriding clone() to make it publicly accessible.
    @Override
    public Student clone() throws CloneNotSupportedException {
        return (Student) super.clone();
    }

}

/*
Expected Output:

Original Student: 101 Rahul
Cloned Student: 101 Rahul
Are both references same? false
*/