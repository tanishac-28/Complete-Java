class Student{

}

public class GarbageCollection {
    public static void main(String[] args) {
        
        Student first = new Student();
        Student second = new Student();


        first = null;

        System.out.println(second);
        System.out.println(first);

        System.out.println("Reference removed");
    }    
}
