package Encapsulation.Questions;

// Topic: Encapsulation Using Multiple Objects

public class Question12 {

    public static void main(String[] args) {

        Student student1 = new Student();
        Student student2 = new Student();

        // Setting values for the first student
        student1.setName("Tanisha");
        student1.setAge(18);
        student1.setCourse("BCA");

        // Setting values for the second student
        student2.setName("Rahul");
        student2.setAge(20);
        student2.setCourse("BTech");

        // Displaying first student's details
        System.out.println("Student 1 Details:");
        System.out.println("Name: " + student1.getName());
        System.out.println("Age: " + student1.getAge());
        System.out.println("Course: " + student1.getCourse());

        // Displaying second student's details
        System.out.println("\nStudent 2 Details:");
        System.out.println("Name: " + student2.getName());
        System.out.println("Age: " + student2.getAge());
        System.out.println("Course: " + student2.getCourse());
    }
}

class Student {

    private String name;
    private int age;
    private String course;

    // Setter: Used to set or modify the student name
    public void setName(String name) {
        this.name = name;
    }

    // Getter: Used to retrieve the student name
    public String getName() {
        return name;
    }

    // Setter: Used to set or modify the student age
    public void setAge(int age) {
        this.age = age;
    }

    // Getter: Used to retrieve the student age
    public int getAge() {
        return age;
    }

    // Setter: Used to set or modify the student course
    public void setCourse(String course) {
        this.course = course;
    }

    // Getter: Used to retrieve the student course
    public String getCourse() {
        return course;
    }
}

/*
Expected Output:

Student 1 Details:
Name: Tanisha
Age: 18
Course: BCA

Student 2 Details:
Name: Rahul
Age: 20
Course: BTech
*/