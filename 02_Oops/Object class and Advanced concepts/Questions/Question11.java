// Topic: Demonstrating Deep Copying of Objects

class Address {

    String city;

    Address(String city) {
        this.city = city;
    }
}

class Student {

    int id;
    String name;
    Address address;

    Student(int id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    // Creating a deep copy with a separate Address object.
    public Student deepCopy() {

        Address copiedAddress = new Address(this.address.city);

        return new Student(this.id, this.name, copiedAddress);
    }
}

public class Question11 {

    public static void main(String[] args) {

        Address address = new Address("Indore");

        Student s1 = new Student(101, "Rahul", address);

        // Creating a deep copy.
        Student s2 = s1.deepCopy();

        System.out.println("Before Modification:");

        System.out.println("Original Student City: " + s1.address.city);
        System.out.println("Copied Student City: " + s2.address.city);

        // Modifying the copied object's Address.
        s2.address.city = "Bhopal";

        System.out.println("\nAfter Modification:");

        System.out.println("Original Student City: " + s1.address.city);
        System.out.println("Copied Student City: " + s2.address.city);

        System.out.println("\nAre Student objects same? " + (s1 == s2));
        System.out.println("Are Address objects same? " + (s1.address == s2.address));

    }
}

/*
Expected Output:

Before Modification:
Original Student City: Indore
Copied Student City: Indore

After Modification:
Original Student City: Indore
Copied Student City: Bhopal

Are Student objects same? false
Are Address objects same? false
*/