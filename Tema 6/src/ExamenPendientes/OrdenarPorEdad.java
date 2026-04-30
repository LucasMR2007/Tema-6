package ExamenPendientes;

import java.util.Comparator;

public class OrdenarPorEdad implements Comparator<Pasajero> {

	@Override
	public int compare(Pasajero o1, Pasajero o2) {
		return o1.getEdad() - o2.getEdad();
	}

}
