package burguerObserve;

public class CocinaObserver implements Observe {
	@Override
	public void actualizar(String mensajePedido) {
		System.out.println("Pedido nuevo: " + mensajePedido);
	}
}
