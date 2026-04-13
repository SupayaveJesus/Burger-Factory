package burguerDecorator;

public class TocinoDecorator extends ExtraDecorator {
    public TocinoDecorator(BurgerComponent burger) {
        super(burger);
    }

    @Override
    public String description() {
        return super.description() + ", Tocino";
    }

    @Override
    public double precio() {
        return super.precio() + 5.0;
    }
}
