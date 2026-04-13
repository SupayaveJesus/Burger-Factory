package burguerFactory;

import builderBurger.builderBurger;
import model.Burguer;

public class DobleQuesoFactory implements Factory{
    @Override
    public Burguer crear() {
        return new builderBurger()
                .setPan("Pan de hamburguesa")
                .setCarne("Carne de res")
                .addIngrediente("Queso cheddar")
                .addIngrediente("Queso mozzarella")
                .addIngrediente("Lechuga")
                .addIngrediente("Tomate")
                .addIngrediente("Cebolla")
                .setSalsa("Salsa especial")
                .setPrecio(15.00)
                .build();
    }
}
