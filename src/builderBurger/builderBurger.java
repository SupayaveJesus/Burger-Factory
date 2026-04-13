package builderBurger;

import model.Burguer;

public class builderBurger  implements 	Builder {

	private final Burguer burguer;

	public builderBurger() {
		this.burguer = new Burguer();
	}

	@Override
	public Builder setPan(String pan) {
		burguer.setPan(pan);
		return this;
	}

	@Override
	public Builder setCarne(String carne) {
		burguer.setCarne(carne);
		return this;
	}

	@Override
	public Builder addIngrediente(String ingrediente) {
		burguer.getIngredientes().add(ingrediente);
		return this;
	}

	@Override
	public Builder setSalsa(String salsa) {
		burguer.setSalsa(salsa);
		return this;
	}

	@Override
	public Builder setPrecio(double precio) {
		burguer.setPrecio(precio);
		return this;
	}

	@Override
	public Burguer build() {
		return burguer;
	}
}


