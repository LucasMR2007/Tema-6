package EjercicioFran;

public class Lavadora extends Electrodomestico {
	private int carga;

	public Lavadora() {
		super();
		this.carga = 5;
	}

	public Lavadora(float peso, float precio) {
		super(precio, peso);
		this.carga = 5;
	}

	public Lavadora(float precioBase, String color, char consumoEnergetico, float peso, int carga) {
		super(precioBase, color, consumoEnergetico, peso);
		this.carga = carga;
	}

	public double precioFinal() {
		double precio = super.precioFinal();
		if (carga > 30) {
			precio = precio + 50;

		}
		return precio;

	}

	public int getCarga() {
		return carga;
	}

	public void setCarga(int carga) {
		this.carga = carga;
	}

	
	@Override
	public String toString() {
		return super.toString() + "Lavadora carga " + carga;
	}
	
	

}
