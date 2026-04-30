package EjercicioFran;

public class Television extends Electrodomestico {
	private float tamanio;
	private boolean tieneSintonizador;

	public Television() {
		super();
		this.tamanio = 20;
		this.tieneSintonizador = true;
	}

	public Television(float precioBase, float peso) {
		super(precioBase, peso);
		this.tamanio = 5;
		this.tieneSintonizador = true;
	}

	public Television(float precioBase, String color, char consumoEnergetico, float peso, float tamanio,
			boolean tieneSintonizador) {
		super(precioBase, color, consumoEnergetico, peso);
		this.tamanio = tamanio;
		this.tieneSintonizador = tieneSintonizador;
	}

	public double precioFinal() {
		double precio = super.precioFinal();
		if (tamanio >= 40) {
			precio = precio * 1.3; 
		}
		if(tieneSintonizador == true) {
			precio = precio + 50;
		}
		return precio;
	}

	public float getTamanio() {
		return tamanio;
	}

	public void setTamanio(float tamanio) {
		this.tamanio = tamanio;
	}

	public boolean isTieneSintonizador() {
		return tieneSintonizador;
	}

	public void setTieneSintonizador(boolean tieneSintonizador) {
		this.tieneSintonizador = tieneSintonizador;
	}

	@Override
	public String toString() {
		return super.toString() + "\nTelevision Tamaño: " + tamanio + " Sintonizador: " + tieneSintonizador;
		
	}
	
	

}
