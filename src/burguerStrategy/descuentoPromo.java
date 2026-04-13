package burguerStrategy;

public class descuentoPromo implements Strategy {
    @Override
    public double total(double precioBase) {
        return precioBase * 0.50;
    }
}
