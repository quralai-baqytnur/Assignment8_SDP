package cart;

import visitor.CartVisitor;

public class Electronics implements CartElement {

    private final String name;
    private final int price;
    private int discount;
    private String message;

    public Electronics(String name, int price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public void accept(CartVisitor visitor) {
        visitor.visitElectronics(this);
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getDiscount() {
        return discount;
    }

    public void setDiscount(int discount) {
        this.discount = discount;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
