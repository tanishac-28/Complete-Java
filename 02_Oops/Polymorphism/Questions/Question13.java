package Polymorphism.Questions;

// Topic: Polymorphism Using a Shape Class

public class Question13 {

    public static void main(String[] args) {

        Shape[] shapes = {
            new Circle(),
            new Rectangle(),
            new Triangle()
        };

        // Same method call produces different results
        for (Shape shape : shapes) {
            shape.calculateArea();
        }
    }
}

class Shape {

    void calculateArea() {
        System.out.println("Calculating area of shape.");
    }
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

class Triangle extends Shape {

    @Override
    void calculateArea() {
        double base = 8;
        double height = 6;

        double area = 0.5 * base * height;

        System.out.println("Area of Triangle: " + area);
    }
}

/*
Expected Output:

Area of Circle: 78.53981633974483
Area of Rectangle: 50
Area of Triangle: 24.0
*/