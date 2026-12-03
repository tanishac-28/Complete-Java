import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class BufferedReaderInput {

    public static void main(String[] args) throws IOException {

        // Create BufferedReader object for user input
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        
        // Take name as input
        System.out.print("Enter your name: ");
        String name = br.readLine();


        // Convert String input into int
        System.out.print("Enter your age: ");
        int age = Integer.parseInt(br.readLine());


        // Convert String input into double
        System.out.print("Enter your marks: ");
        double marks = Double.parseDouble(br.readLine());


        // Display student details
        System.out.println("\n----- Student Details -----");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
    }
}

/*
Expected Output:

Enter your name: Tanisha
Enter your age: 18
Enter your marks: 87.5

----- Student Details -----
Name: Tanisha
Age: 18
Marks: 87.5
*/