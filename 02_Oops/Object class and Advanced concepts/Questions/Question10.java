// Topic: Demonstrating Shallow Copying of Objects

class Address {

    String city;

    Address(String city) {
        this.city = city;
    }
}

class Student implements Cloneable {

    int id;
    String name;
    Address address;

    Student(int id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    // Creating a shallow copy using clone().
    @Override
    public Student clone() throws CloneNotSupportedException {
        return (Student) super.clone();
    }
}

public class Question10 {

    public static void main(String[] args) throws CloneNotSupportedException {

        Address address = new Address("Indore");

        Student s1 = new Student(101, "Rahul", address);

        // Creating a shallow copy.
        Student s2 = s1.clone();

        System.out.println("Before Modification:");

        System.out.println("Original Student City: " + s1.address.city);
        System.out.println("Cloned Student City: " + s2.address.city);

        // Modifying the shared Address object.
        s2.address.city = "Bhopal";

        System.out.println("\nAfter Modification:");

        System.out.println("Original Student City: " + s1.address.city);
        System.out.println("Cloned Student City: " + s2.address.city);

        System.out.println("\nAre Student objects same? " + (s1 == s2));
        System.out.println("Are Address objects same? " + (s1.address == s2.address));

    }
}

/*
Expected Output:

Before Modification:
Original Student City: Indore
Cloned Student City: Indore

After Modification:
Original Student City: Bhopal
Cloned Student City: Bhopal

Are Student objects same? false
Are Address objects same? true
*/