package ejercicios;


public class Fecha {

	private int dia;
	private int mes;
	private int annio;

	public Fecha() {
		super();
		this.dia = dia;
		this.mes = mes;
		this.annio = annio;
	}

	public int getDia() {
		return dia;
	}

	public void setDia(int dia) {
		this.dia = dia;
	}

	public int getMes() {
		return mes;
	}

	public void setMes(int mes) {
		this.mes = mes;
	}

	public int getAnnio() {
		return annio;
	}

	public void setAnnio(int annio) {
		this.annio = annio;
	}

	public void comprobarnumeroDiaMes(int dia, int mes, int annio) {
		switch (mes) {
		case 1, 3, 5, 7, 8, 10, 12:
			if(dia>31 || dia<1) {
				System.out.println("El dia no es correcto");
			} else {
				System.out.println("El dia es correcto");
			}
			break;
		case 4, 6, 9, 11:
			if(dia>30 || dia<1) {
				System.out.println("El dia no es correcto");
			} else {
				System.out.println("El dia es correcto");
			}

			break;
		case 2:
			if(annio % 4 == 0) {
				
				if(dia>29 || dia < 1) {
					System.out.println("El dia no es correcto");
				} else {
					System.out.println("El dia es correcto");
				}
			} else {
				
				if(dia > 28 || dia < 1) {
					System.out.println("El dia no es correcto");
				} else {
					System.out.println("El dia es correcto");
				}
			}
			

			break;

		default:
			break;
		}
	}
	
	public void incrementarAnnio (int annio) {
		annio +=annio;
	}
	
	public void imprimirFecha() {
		
	}

	@Override
	public String toString() {
		return "Fecha: Dia: " + dia + ", Mes: " + mes + ", Annio: " + annio;
	}

}
