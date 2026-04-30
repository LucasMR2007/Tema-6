package ExamenPendientes;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Autobus {
	private int capacidadMáxima;
	List<Pasajero> pasajeros;

	public Autobus(int capacidadMáxima) {
		super();
		this.capacidadMáxima = capacidadMáxima;
		pasajeros = new ArrayList<Pasajero>();
	}
	

	public int getCapacidadMáxima() {
		return capacidadMáxima;
	}


	public void setCapacidadMáxima(int capacidadMáxima) {
		this.capacidadMáxima = capacidadMáxima;
	}


	public List<Pasajero> getPasajeros() {
		return pasajeros;
	}


	public void setPasajeros(List<Pasajero> pasajeros) {
		this.pasajeros = pasajeros;
	}


	public boolean comprobarAutobusLleno() {
		if (pasajeros.size() < capacidadMáxima) {
			return false;
		}
		return true;
	}

	public boolean busVacio() {
		return pasajeros.isEmpty();
	}

	public boolean buscarNif(String NIF) {
		for (Pasajero p : pasajeros) {
			if (p.getDni().equalsIgnoreCase(NIF)) {
				return true;
			}
		}
		return false;
	}

	public int primerAsientoLibre() {
		for (int i = 1; i <= capacidadMáxima; i++) {
			if (asientoLibre(i)) {
				return i;
			}
		}
		return -1;
	}

	public boolean asientoLibre(int asiento) {
		for (Pasajero p : pasajeros) {
			if (p.getNumeroAsiento() == asiento) {
				return false;
			}
		}
		return true;
	}

	public void annadirPasajero(Pasajero p) {
		p.setNumeroAsiento(primerAsientoLibre());
		pasajeros.add(p);
	}

	public boolean bajarPasajero(String NIF) {
		for (Pasajero p : pasajeros) {
			if (p.getDni().equalsIgnoreCase(NIF)) {
				pasajeros.remove(p);
				return true;
			}
		}
		return false;

	}

	public void annadirPasajero(String nif, int edad, int numeroAsiento, double precioBillete) {
		pasajeros.add(new Pasajero(nif, edad, numeroAsiento));
	}
	public Pasajero BuscarPasajero(String nif) {
		for (Pasajero p : pasajeros) {
			if (p.getDni().equalsIgnoreCase(nif)) {
				return p;
			}
		}
		return null;
	}
	public void vaciarBus() {
		pasajeros.clear();
	}
	public void ordenarporDni() {
		Collections.sort(pasajeros);
	}

	@Override
	public String toString() {
		String resultado = "Autobus Capacidad: " + capacidadMáxima + ", Pasajeros:[\n";

		for (int i = 0; i < pasajeros.size(); i++) {
			resultado += pasajeros.get(i).toString();

			if (i < pasajeros.size() - 1) {
				resultado += ",\n";
			}
		}

		resultado += "]]";

		return resultado;
	}

}
