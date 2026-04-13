package burguerFactory;

import builderBurger.builderBurger;
import model.Burguer;

public class ClasicaFactory implements Factory {
    @Override
    public Burguer crear() {
        return new builderBurger()
                .setPan("Brioche")
                .setCarne("Res")
                .addIngrediente("Queso")
                .addIngrediente("Lechuga")
                .setSalsa("Mayonesa")
                .setPrecio(8.99)
                .build();
    }
}
