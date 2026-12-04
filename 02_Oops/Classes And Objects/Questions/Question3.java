class Student {

    String name;
    int age;

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println();
    }
}

public class Question3 {

    public static void main(String[] args) {

        // Creating the first object.
        Student student1 = new Student();

        student1.name = "Tanisha";
        student1.age = 18;

        // Creating the second object.
        Student student2 = new Student();

        student2.name = "Rahul";
        student2.age = 20;

        // Creating the third object.
        Student student3 = new Student();

        student3.name = "Priya";
        student3.age = 19;

        // Displaying details of all objects.
        student1.displayDetails();
        student2.displayDetails();
        student3.displayDetails();
    }
}

/*
Expected Output:

Name: Tanisha
Age: 18

Name: Rahul
Age: 20

Name: Priya
Age: 19
*/