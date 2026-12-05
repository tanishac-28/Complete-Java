package Encapsulation.Questions;

// Topic: Encapsulation Using Private Variables, Getters, and Setters

class Student {

    private String name;
    private int age;
    private String course;

    // Setter: Used to set or modify the name
    public void setName(String name) {
        this.name = name;
    }

    // Setter: Used to set or modify the age
    public void setAge(int age) {
        this.age = age;
    }

    // Setter: Used to set or modify the course
    public void setCourse(String course) {
        this.course = course;
    }

    // Getter: Used to retrieve the name
    public String getName() {
        return name;
    }

    // Getter: Used to retrieve the age
    public int getAge() {
        return age;
    }

    // Getter: Used to retrieve the course
    public String getCourse() {
        return course;
    }
}

public class Question1 {

    public static void main(String[] args) {

        Student student = new Student();

        // Calling setter methods
        student.setName("Tanisha");
        student.setAge(18);
        student.setCourse("BCA");

        // Calling getter methods
        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());
        System.out.println("Course: " + student.getCourse());
    }
}

/*
Expected Output:

Name: Tanisha
Age: 18
Course: BCA
*/