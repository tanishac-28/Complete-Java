public class TypeCasting {
    public static void main(String[] args) {
        
        // Widening Casting
        int num = 100;
        double widenedValue = num;

        System.out.println("Widening: " + widenedValue);

        // Narrowing Casting
        double price = 99.99;
        int narrowedValue = (int)price;

        // Narrowing Casting means:- Converting a larger data type into a smaller data type.
        
        System.out.println("Narrowing: " + narrowedValue);  // decimal part is removed, result becomes = 99.
    }
}
