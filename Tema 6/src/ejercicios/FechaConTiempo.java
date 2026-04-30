package ejercicios;

import java.util.Objects;

public class FechaConTiempo extends Fecha {

	private int hora;
	private int minuto;
	private int segundo;

	public FechaConTiempo(int dia, int mes, int anio, int hora, int minuto, int segundo) {
		super(dia, mes, anio);
		if (validarHora(hora) && validarMinuto(minuto) && validarSegundo(segundo)) {

			this.hora = hora;
			this.minuto = minuto;
			this.segundo = segundo;
		} else {
			System.out.println("Hora no válida");
		}
	}

	private boolean validarHora(int hora) {
		return hora > 0 && hora < 24;
	}

	private boolean validarMinuto(int minuto) {
		return minuto > 0 && minuto < 60;
	}

	private boolean validarSegundo(int segundo) {
		return segundo > 0 && segundo < 60;
	}

	public void incrementarHora() {
		hora++;
		if (hora >= 24) {
			this.hora = 0;
			incrementarDia();
		}
	}

	public void incrementarMinuto() {
		minuto++;
		if (minuto >= 60) {
			this.minuto = 0;
			incrementarHora();
		}
	}

	public void incrementarSegundo() {
		segundo++;
		if (segundo >= 60) {
			this.segundo = 0;
			incrementarMinuto();
		}
	}

	public int getHora() {
		return hora;
	}

	public void setHora(int hora) {
		if (validarHora(hora)) {
			this.hora = hora;
		} else {
			System.out.println("Hora no válida");
		}

	}

	public int getMinuto() {
		return minuto;
	}

	public void setMinuto(int minuto) {
		if (validarMinuto(minuto)) {
			this.minuto = minuto;
		} else {
			System.out.println("Minuto no válida");
		}
	}

	public int getSegundo() {
		return segundo;
	}

	public void setSegundo(int segundo) {
		if (validarSegundo(segundo)) {
			this.segundo = segundo;
		} else {
			System.out.println("Segundo no válido");
		}

	}

	@Override
	public int hashCode() {
		return Objects.hash(segundo, minuto, hora);
	}

	@Override
	public String toString() {
		return super.toString() + ":" + hora + ":" +  minuto + ":" + segundo;
	}

}
