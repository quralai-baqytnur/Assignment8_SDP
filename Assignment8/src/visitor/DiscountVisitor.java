package visitor;

import cart.Clothing;
import cart.Electronics;

public class DiscountVisitor implements CartVisitor {

    private static final int ELECTRONICS_DISCOUNT_RATE = 10;
    private static final int CLOTHING_DISCOUNT_RATE = 20;

    private int totalDiscount = 0;

    @Override
    public void visitElectronics(Electronics electronics) {
        int discount = calculateDiscount(electronics.getPrice(), ELECTRONICS_DISCOUNT_RATE);
        totalDiscount += discount;

        String message = electronics.getName() + ": " + discount;
        electronics.setDiscount(discount);
        electronics.setMessage(message);
    }

    @Override
    public void visitClothing(Clothing clothing) {
        int discount = calculateDiscount(clothing.getPrice(), CLOTHING_DISCOUNT_RATE);
        totalDiscount += discount;

        String message = clothing.getName() + ": " + discount;
        clothing.setDiscount(discount);
        clothing.setMessage(message);
    }

    private int calculateDiscount(int price, int rate) {
        return price * rate / 100;
    }

    public int getTotalDiscount() {
        return totalDiscount;
    }
}
