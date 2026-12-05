package Abstraction.Questions;

// Topic: Abstraction and Runtime Polymorphism

public class Question15 {

    public static void main(String[] args) {

        FoodOrder order;

        order = new OnlineOrder();
        order.placeOrder();
        order.calculateBill(500);

        System.out.println();

        order = new RestaurantOrder();
        order.placeOrder();
        order.calculateBill(500);

    }
}

abstract class FoodOrder {

    // Abstract methods
    abstract void placeOrder();

    abstract void calculateBill(double amount);

}

class OnlineOrder extends FoodOrder {

    @Override
    void placeOrder() {
        System.out.println("Online food order placed.");
    }

    @Override
    void calculateBill(double amount) {
        double total = amount + 50;
        System.out.println("Online Order Bill: " + total);
    }
}

class RestaurantOrder extends FoodOrder {

    @Override
    void placeOrder() {
        System.out.println("Restaurant order placed.");
    }

    @Override
    void calculateBill(double amount) {
        double total = amount + 100;
        System.out.println("Restaurant Order Bill: " + total);
    }
}

/*
Expected Output:

Online food order placed.
Online Order Bill: 550.0

Restaurant order placed.
Restaurant Order Bill: 600.0
*/