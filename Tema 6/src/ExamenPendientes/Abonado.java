package ExamenPendientes;

public class Abonado extends Pasajero{

	private String tipoAbono;

	public Abonado(String nIF, int edad, int numeroAsiento, String tipoAbono) {
		super(nIF, edad, numeroAsiento);
		this.tipoAbono = tipoAbono;
	}

	@Override
	public double calcularPrecioBillete() {
		double precioAbonado = super.calcularPrecioBillete();
		if(tipoAbono == "Gold") {
			precioAbonado = precioAbonado * 0.5;
		} else {
			
			precioAbonado = precioAbonado * 0.75;		
		}
		return precioAbonado;
	}

	@Override
	public String toString() {
	    return "  Abonado:\n" +
	           super.toString() + "\n" +
	           "    Tipo de abono: " + tipoAbono + "\n" +
	           "    Precio con descuento: " + calcularPrecioBillete();
	}
	
	
	
	
	
	
}
