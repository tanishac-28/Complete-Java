package Topics;

// Topic: Try-with-resources

// Question 7:
// Write a Java program to read data from a text file using
// the try-with-resources statement.
//
// Requirements:
// 1. Create a text file named data.txt.
// 2. Write some text inside the file.
// 3. Use BufferedReader to read the file.
// 4. Use try-with-resources to automatically close the resource.
// 5. Handle IOException using a catch block.
// 6. Print the file contents.
// 7. Display a message after reading the file.

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Question07 {

    public static void main(String[] args) {

        try (BufferedReader reader =
                 new BufferedReader(new FileReader("data.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            System.out.println("File reading completed.");

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}

/*
Expected Output:

Assume data.txt contains:

Hello Java
Exception Handling
Try-with-resources

Program Output:

Hello Java
Exception Handling
Try-with-resources
File reading completed.

Note:
Keep data.txt in the working directory from which
the program is executed.
*/