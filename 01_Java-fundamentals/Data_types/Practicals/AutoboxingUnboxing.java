public class AutoboxingUnboxing {
    public static void main(String[] args) {

        // Example 1: Autoboxing
        // Primitive int automatically converts into Integer.
        int number = 100;
        Integer obj = number;

        System.out.println("Autoboxing: " + obj);

        // Example 2: Unboxing
        // Integer automatically converts into primitive int.
        Integer value = 200;
        int result = value;

        System.out.println("Unboxing: " + result);

        // Example 3: Autoboxing with Double
        double price = 99.50;
        Double priceObject = price;

        System.out.println("Double Autoboxing: " + priceObject);

        // Example 4: Unboxing with Double
        Double salaryObject = 45000.75;
        double salary = salaryObject;

        System.out.println("Double Unboxing: " + salary);
    }
}

/*
Expected Output:

Autoboxing: 100
Unboxing: 200
Double Autoboxing: 99.5
Double Unboxing: 45000.75
*/