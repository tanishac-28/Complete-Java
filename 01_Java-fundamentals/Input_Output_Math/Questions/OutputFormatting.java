public class OutputFormatting {

    public static void main(String[] args) {

        String name = "Tanisha";
        int age = 18;
        double marks = 87.5678;


        // %s prints String
        System.out.printf("Name: %s%n", name);


        // %d prints integer
        System.out.printf("Age: %d%n", age);


        // %.2f prints decimal up to 2 places
        System.out.printf("Marks: %.2f%n", marks);


        // Print multiple values together
        System.out.printf(
            "Student: %s | Age: %d | Marks: %.2f%n",
            name, age, marks
        );

        
        // %% prints percentage symbol
        System.out.printf("Attendance: 95%%%n");
    }
}

/*
Expected Output:

Name: Tanisha
Age: 18
Marks: 87.57
Student: Tanisha | Age: 18 | Marks: 87.57
Attendance: 95%
*/