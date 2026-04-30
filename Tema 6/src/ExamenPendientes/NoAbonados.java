package ExamenPendientes;

public class NoAbonados extends Pasajero{
	
	private boolean codigoOferta;

	public NoAbonados(String nIF, int edad, int numeroAsiento, boolean codigoOferta) {
		super(nIF, edad, numeroAsiento);
		this.codigoOferta = codigoOferta;
	}

	@Override
	public double calcularPrecioBillete() {
		double precioNoAbonado = super.calcularPrecioBillete();
		if(codigoOferta == true) {
			precioNoAbonado = precioNoAbonado * 0.9;
		}
		return precioNoAbonado;
	}
@Override
	public String toString() {
	    return "  No Abonado:\n" +
	           super.toString() + "\n" +
	           "    oferta=" + codigoOferta + "\n" +
	           "    precio con descuento=" + calcularPrecioBillete();
	}



	
	
	
}
