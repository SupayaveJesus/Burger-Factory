package burguerDecorator;

import model.Burguer;

public class BurgerBase implements BurgerComponent {
    private final Burguer burguer;

    public BurgerBase(Burguer burguer) {
        this.burguer = burguer;
    }

    @Override
    public String description() {
        return burguer.descripcion();
    }

    @Override
    public double precio() {
        return burguer.getPrecio();
    }
}
