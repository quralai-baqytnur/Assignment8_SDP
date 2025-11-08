package visitor;

import cart.Clothing;
import cart.Electronics;

public interface CartVisitor {
    void visitElectronics(Electronics electronics);
    void visitClothing(Clothing clothing);
}
