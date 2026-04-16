package ejercicios;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Fecha fecha = new Fecha();
		Scanner teclado = new Scanner(System.in);
		System.out.print("Introduce el dia: ");
		int dia = teclado.nextInt();
		System.out.print("Introduce el mes: ");
		int mes = teclado.nextInt();
		System.out.print("Introduce el año: ");
		int annio = teclado.nextInt();
		
		fecha.comprobarnumeroDiaMes(dia, mes, annio);
		
				
				
	}

}
