package burguerStrategy;

public class descuentosSpecial implements Strategy{
    @Override
    public double total(double precioBase) {
        return precioBase * 0.70;
    }
}
