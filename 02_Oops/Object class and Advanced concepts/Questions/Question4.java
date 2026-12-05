// Topic: Demonstrating the equals() Method

public class Question4 {

    public static void main(String[] args) {

        Student s1 = new Student(101);
        Student s2 = new Student(101);

        System.out.println("Are both students equal? " + s1.equals(s2));

    }
}

class Student {

    int id;

    Student(int id) {
        this.id = id;
    }

    // Overriding equals() to compare student IDs.
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Student)) {
            return false;
        }

        Student other = (Student) obj;

        return this.id == other.id;

    }

}

/*
Expected Output:

Are both students equal? true
*/