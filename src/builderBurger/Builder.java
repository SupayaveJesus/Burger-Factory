package builderBurger;

import model.Burguer;

public interface Builder {
    Builder setPan(String pan);
    Builder setCarne(String carne);
    Builder addIngrediente(String ingrediente);
    Builder setSalsa(String salsa);
    Builder setPrecio(double precio);
    Burguer build();
}


