package Constructors.Questions;

// Topic: Multiple Constructors with Different Parameter Lists

class Product {

    int productId;
    String productName;
    double price;

    // Constructor with no parameters
    Product() {
        productId = 0;
        productName = "Unknown";
        price = 0.0;
    }

    // Constructor with one parameter
    Product(String name) {
        productId = 101;
        productName = name;
        price = 0.0;
    }

    // Constructor with two parameters
    Product(String name, double productPrice) {
        productId = 102;
        productName = name;
        price = productPrice;
    }

    // Constructor with three parameters
    Product(int id, String name, double productPrice) {
        productId = id;
        productName = name;
        price = productPrice;
    }

    // Method to display product details
    void displayDetails() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println();
    }
}

public class Question7 {

    public static void main(String[] args) {

        Product product1 = new Product();

        Product product2 = new Product("Laptop");

        Product product3 = new Product("Keyboard", 1500.0);

        Product product4 = new Product(104, "Mouse", 800.0);

        product1.displayDetails();
        product2.displayDetails();
        product3.displayDetails();
        product4.displayDetails();
    }
}

/*
Expected Output:

Product ID: 0
Product Name: Unknown
Price: 0.0

Product ID: 101
Product Name: Laptop
Price: 0.0

Product ID: 102
Product Name: Keyboard
Price: 1500.0

Product ID: 104
Product Name: Mouse
Price: 800.0
*/