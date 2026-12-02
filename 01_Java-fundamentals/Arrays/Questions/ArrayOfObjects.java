class Student {

    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

public class ArrayOfObjects {

    public static void main(String[] args) {

        // Creating an array of Student references
        Student[] students = new Student[3];

        // Creating objects and storing them
        students[0] = new Student("Tanisha", 18);
        students[1] = new Student("Rahul", 20);
        students[2] = new Student("Priya", 19);

        // Accessing objects using enhanced for loop
        System.out.println("Student Details:");

        for (Student student : students) {
            System.out.println("Name: " + student.name);
            System.out.println("Age: " + student.age);
            System.out.println();
        }
    }
}

/*
Expected Output:

Student Details:
Name: Tanisha
Age: 18

Name: Rahul
Age: 20

Name: Priya
Age: 19
*/