// Topic: Creating a Class with Attributes and Methods

class Book {

    // Instance variables.
    String title;
    String author;
    double price;

    // Method to display book information.
    void displayBookDetails() {
        System.out.println("Book Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }
}

public class Question12 {

    public static void main(String[] args) {

        // Creating a Book object.
        Book book1 = new Book();

        // Assigning values to instance variables.
        book1.title = "Clean Code";
        book1.author = "Robert C. Martin";
        book1.price = 599.0;

        // Calling the display method.
        book1.displayBookDetails();
    }
}

/*
Expected Output:

Book Title: Clean Code
Author: Robert C. Martin
Price: 599.0
*/