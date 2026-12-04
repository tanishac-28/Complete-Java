// Topic: Multiple References Pointing to the Same Object

class Student {

    String name;
    int age;

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class Question9 {

    public static void main(String[] args) {

        // Creating an object.
        Student student1 = new Student();

        student1.name = "Tanisha";
        student1.age = 18;

        // Both references point to the same object.
        Student student2 = student1;

        System.out.println("Before Modification:");

        student1.displayDetails();

        // Modifying the object using the second reference.
        student2.name = "Rahul";
        student2.age = 20;

        System.out.println();

        System.out.println("After Modification:");

        // Changes are visible through both references.
        student1.displayDetails();

        System.out.println();

        student2.displayDetails();
    }
}

/*
Expected Output:

Before Modification:
Name: Tanisha
Age: 18

After Modification:
Name: Rahul
Age: 20

Name: Rahul
Age: 20
*/