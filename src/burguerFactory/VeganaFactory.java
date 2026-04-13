package burguerFactory;

import builderBurger.builderBurger;
import model.Burguer;

public class VeganaFactory implements Factory{
    @Override
    public Burguer crear() {
        return new builderBurger()
                .setPan("Integral")
                .setCarne("tofu")
                .addIngrediente("Lechuga")
                .addIngrediente("Tomate")
                .addIngrediente("cebolla")
                .setSalsa("Mostaza")
                .setPrecio(12.50)
                .build();

    }
}
