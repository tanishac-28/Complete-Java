class Student {

    String name;
    int age;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class Question1 {

    public static void main(String[] args) {

        // Creating an object of Student class.
        Student student1 = new Student();

        // Assigning values to instance variables.
        student1.name = "Tanisha";
        student1.age = 18;

        // Calling the instance method.
        student1.display();
    }
}

/*
Expected Output:

Name: Tanisha
Age: 18
*/