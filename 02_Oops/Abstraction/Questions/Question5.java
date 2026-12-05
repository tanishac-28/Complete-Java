package Abstraction.Questions;

// Topic: Abstraction Using an Abstract Shape Class

public class Question5 {

    public static void main(String[] args) {

        Shape circle = new Circle();
        Shape rectangle = new Rectangle();

        circle.calculateArea();

        rectangle.calculateArea();

    }
}

abstract class Shape {

    abstract void calculateArea();

}

class Circle extends Shape {

    @Override
    void calculateArea() {

        double radius = 5;

        double area = Math.PI * radius * radius;

        System.out.println("Area of Circle: " + area);
    }
}

class Rectangle extends Shape {

    @Override
    void calculateArea() {

        int length = 10;
        int width = 5;

        int area = length * width;

        System.out.println("Area of Rectangle: " + area);
    }
}

/*
Expected Output:

Area of Circle: 78.53981633974483
Area of Rectangle: 50
*/