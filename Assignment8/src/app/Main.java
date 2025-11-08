package app;

import cart.Clothing;
import cart.Electronics;
import visitor.DiscountVisitor;

public class Main {

    public static void main(String[] args) {

        Electronics laptop = new Electronics("Laptop", 500_000);
        Clothing hoodie = new Clothing("Hoodie", 20_000);

        DiscountVisitor discountVisitor = new DiscountVisitor();

        laptop.accept(discountVisitor);
        hoodie.accept(discountVisitor);

        System.out.println(laptop.getMessage());
        System.out.println(hoodie.getMessage());
        System.out.println("Total discount: " + discountVisitor.getTotalDiscount());
    }
}
