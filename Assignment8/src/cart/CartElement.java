package cart;

import visitor.CartVisitor;

public interface CartElement {
    void accept(CartVisitor visitor);
}
