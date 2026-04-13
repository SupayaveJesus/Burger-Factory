package burguerStrategy;

public class precioNormal implements Strategy {
    @Override
    public double total(double precioBase) {
        return precioBase;
    }
}
