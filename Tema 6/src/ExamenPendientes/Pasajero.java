package ExamenPendientes;

public class Pasajero implements Comparable<Pasajero>{
	private String dni;
	private int edad;
	private int numeroAsiento;
	private double precioBillete;
 
	public Pasajero(String dni, int edad, int numeroAsiento) {
		this.dni = dni;
		this.edad = edad;
		this.numeroAsiento = numeroAsiento;
		this.precioBillete = 65.55;
	}
 
	public String getDni() {
		return dni;
	}
 
	public int getEdad() {
		return edad;
	}
 
	public int getNumeroAsiento() {
		return numeroAsiento;
	}
 
	public void setNumeroAsiento(int numeroAsiento) {
		this.numeroAsiento = numeroAsiento;
	}
 
	public double getPrecioBillete() {
		return precioBillete;
	}
 
	public double calcularPrecioBillete() {
		double precio = precioBillete;
 
		if (edad < 12 || edad > 65) {
			precio *= 0.5;
		} else if (edad >= 12 && edad <= 18) {
			precio *= 0.75;
		}
 
		return precio;
	}
	@Override
	public int compareTo(Pasajero otro) {
		return this.dni.compareToIgnoreCase(otro.dni);
	}
 
	@Override
	public String toString() {
		return "    Dni: " + dni + "\n" + "    Edad=: " + edad + "\n" + "    Numero Asiento: " + numeroAsiento + "\n"
				+ "    Precio sin descuento: " + precioBillete;
	}
	 
}
