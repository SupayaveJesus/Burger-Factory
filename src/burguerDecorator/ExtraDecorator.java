package burguerDecorator;

public abstract class ExtraDecorator implements BurgerComponent {
    protected BurgerComponent burger;

    public ExtraDecorator(BurgerComponent burger) {
        this.burger = burger;
    }


    @Override
    public String description() {
        return burger.description();
    }

    @Override
    public double precio() {
        return burger.precio();
    }
}
