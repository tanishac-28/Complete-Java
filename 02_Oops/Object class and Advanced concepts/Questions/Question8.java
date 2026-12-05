// Topic: Overriding equals() and hashCode() Together

public class Question8 {

    public static void main(String[] args) {

        Student s1 = new Student(101, "Rahul");
        Student s2 = new Student(101, "Rahul");
        Student s3 = new Student(102, "Aman");

        System.out.println("s1 equals s2: " + s1.equals(s2));
        System.out.println("s1 equals s3: " + s1.equals(s3));

        System.out.println("s1 Hash Code: " + s1.hashCode());
        System.out.println("s2 Hash Code: " + s2.hashCode());

    }
}

class Student {

    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Overriding equals() to compare student IDs and names.
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Student)) {
            return false;
        }

        Student other = (Student) obj;

        return this.id == other.id && this.name.equals(other.name);

    }

    // Overriding hashCode() using the same fields as equals().
    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, name);
    }

}

/*
Expected Output:

s1 equals s2: true
s1 equals s3: false
s1 Hash Code: 126847
s2 Hash Code: 126847
*/