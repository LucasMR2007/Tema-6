package EjercicioFran;

public class Electrodomestico {
	private float precioBase;
	private String color;
	private char consumoEnergetico;
	private float peso;

	public Electrodomestico() {
		super();
		this.precioBase = 100;
		this.color = "Blanco";
		this.consumoEnergetico = 'F';
		this.peso = 5;
	}

	public Electrodomestico(float precioBase, float peso) {
		super();
		this.precioBase = precioBase;
		this.peso = peso;
	}

	public Electrodomestico(float precioBase, String color, char consumoEnergetico, float peso) {
		super();
		this.precioBase = precioBase;
		if (comprobarColor(color) == true) {
			this.color = color;
		} else {
			this.color = "Blanco";
		}

		if (comprobarConsumoEnergetico(consumoEnergetico) == true) {
			this.consumoEnergetico = consumoEnergetico;
		} else {
			this.consumoEnergetico = 'F';

		}
		this.peso = peso;
	}

	public float getPrecioBase() {
		return precioBase;
	}

	public void setPrecioBase(float precioBase) {
		this.precioBase = precioBase;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public char getConsumoEnergetico() {
		return consumoEnergetico;
	}

	public void setConsumoEnergetico(char consumoEnergetico) {
		this.consumoEnergetico = consumoEnergetico;
	}

	public float getPeso() {
		return peso;
	}

	public void setPeso(float peso) {
		this.peso = peso;
	}

	public boolean comprobarConsumoEnergetico(char letra) {
		if (letra <= 'A' && letra >= 'F') {
			return true;
		} else {
			return false;
		}
	}

	public boolean comprobarColor(String color) {
		String[] colores = { "Blanco", "Negro", "Rojo", "Azul", "Gris" };

		for (String colorValido : colores) {
			if (colorValido == color) {
				return true;
			}
		}
		return false;
	}

	public double precioFinal() {
		double precioFinal = precioBase;
		float pesoFinal = peso;
		if (consumoEnergetico == 'A') {
			precioFinal = precioFinal + 100;

		} else if (consumoEnergetico == 'B') {
			precioFinal = precioFinal + 80;
		} else if (consumoEnergetico == 'C') {
			precioFinal = precioFinal + 60;
		} else if (consumoEnergetico == 'D') {
			precioFinal = precioFinal + 50;
		} else if (consumoEnergetico == 'E') {
			precioFinal = precioFinal + 30;
		} else if (consumoEnergetico == 'F') {
			precioFinal = precioFinal + 10;
		}

		if (pesoFinal == 0 && pesoFinal <= 19) {
			precioFinal = precioFinal + 10;
		} else if (precioFinal > 19 && precioFinal <= 49) {
			precioFinal = precioFinal + 50;
		} else if (precioFinal > 50 && precioFinal <= 79) {
			precioFinal = precioFinal + 80;
		} else if (precioFinal > 80) {
			precioFinal = precioFinal + 100;
		}
		return precioFinal;
	}

	@Override
	public String toString() {
		return "Electrodomestico Precio Base: " + precioBase + " Color: " + color + " Consumo Energetico: "
				+ consumoEnergetico + " Peso: " + peso;
	}
	

}
