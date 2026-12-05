// Topic: Comparing Objects Using == and equals()

public class Question5 {

    public static void main(String[] args) {

        Student s1 = new Student(101);
        Student s2 = new Student(101);
        Student s3 = s1;

        System.out.println("s1 == s2: " + (s1 == s2));
        System.out.println("s1.equals(s2): " + s1.equals(s2));

        System.out.println("s1 == s3: " + (s1 == s3));
        System.out.println("s1.equals(s3): " + s1.equals(s3));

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

s1 == s2: false
s1.equals(s2): true
s1 == s3: true
s1.equals(s3): true
*/