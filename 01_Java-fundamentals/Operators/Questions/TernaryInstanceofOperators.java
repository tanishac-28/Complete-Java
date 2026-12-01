class Animal {
}

class Dog extends Animal {
}

public class TernaryInstanceofOperators {

    public static void main(String[] args) {

        // 1. Basic Ternary Operator
        int age = 20;
        String result = (age >= 18) ? "Adult" : "Minor";
        System.out.println("Age Category: " + result);

        // 2. Ternary with Numbers
        int a = 10;
        int b = 20;
        int maximum = (a > b) ? a : b;
        System.out.println("Maximum: " + maximum);

        // 3. Nested Ternary Operator
        int marks = 85;
        String grade = (marks >= 90) ? "A" :
                       (marks >= 75) ? "B" : "C";
        System.out.println("Grade: " + grade);

        // 4. instanceof with an Object
        Dog dog = new Dog();
        System.out.println("Is Dog: " + (dog instanceof Dog));

        // 5. instanceof with Parent Class
        System.out.println("Is Animal: " + (dog instanceof Animal));

        // 6. instanceof with Unrelated Class
        System.out.println("Is String: " + ((Object) dog instanceof String));

        // 7. instanceof with null
        Dog anotherDog = null;
        System.out.println("Null Check: " + (anotherDog instanceof Dog));
    }
}

/*
Expected Output:

Age Category: Adult
Maximum: 20
Grade: B
Is Dog: true
Is Animal: true
Is String: false
Null Check: false
*/