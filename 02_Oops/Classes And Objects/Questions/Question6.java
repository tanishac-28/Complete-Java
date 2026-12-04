class Student {

    // Instance variables: Each object gets its own copy.
    String name;
    int age;

    // Instance method: Called using an object.
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println();
    }
}

public class Question6 {

    public static void main(String[] args) {

        // Creating the first object.
        Student student1 = new Student();

        student1.name = "Tanisha";
        student1.age = 18;

        // Creating the second object.
        Student student2 = new Student();

        student2.name = "Rahul";
        student2.age = 20;

        // Calling instance methods using objects.
        student1.displayDetails();
        student2.displayDetails();
    }
}

/*
Expected Output:

Name: Tanisha
Age: 18

Name: Rahul
Age: 20
*/