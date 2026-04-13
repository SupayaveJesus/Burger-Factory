package burguerObserve;

import java.util.ArrayList;
import java.util.List;

public class PedidoObservable {
	private final List<Observe> observers = new ArrayList<>();

	public void registrarObserver(Observe observer) {
		observers.add(observer);
	}

	public void eliminarObserver(Observe observer) {
		observers.remove(observer);
	}

	public void notificarObservers(String mensajePedido) {
		for (Observe observer : observers) {
			observer.actualizar(mensajePedido);
		}
	}

	public void nuevoPedido(String detallePedido) {
		notificarObservers(detallePedido);
	}
}
