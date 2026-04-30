package ExamenPendientes;

import java.util.Comparator;

public class OrdenarPorPrecioFinal implements Comparator<Pasajero>{

	@Override
	public int compare(Pasajero o1, Pasajero o2) {
		return Double.compare(o1.calcularPrecioBillete() , o2.calcularPrecioBillete());
	}

}
