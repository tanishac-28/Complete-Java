public class VariableScope {

    // Instance variable
    int age = 18;

    // Static variable
    static String college = "Acropolis";

    public void display() {

        // Local variable
        int marks = 90;

        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
        System.out.println("College: " + college);
    }

    public static void main(String[] args) {

        // First object
        VariableScope student1 = new VariableScope();
        student1.display();

        // Second object
        VariableScope student2 = new VariableScope();
        student2.age = 20;

        System.out.println("Student 2 Age: " + student2.age);

        // Accessing static variable using class name
        System.out.println("College: " + VariableScope.college);
    }
}

/*
Expected Output:

Age: 18
Marks: 90
College: Acropolis
Student 2 Age: 20
College: Acropolis
*/