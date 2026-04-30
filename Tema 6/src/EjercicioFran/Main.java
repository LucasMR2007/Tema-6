package EjercicioFran;

import java.util.ArrayList;
import java.util.List;


public class Main {

	public static void main(String[] args) {
		List<Electrodomestico> lista = new ArrayList<>();
		lista.add(new Television(50, "Blanco", 'D', 60, 40, true));
		lista.add(new Television(50, "Gris", 'F', 30, 20, false));
		lista.add(new Television(50, "Azul", 'A', 60, 50, true));
		lista.add(new Television(50, "Rojo", 'E', 70, 50, false));
		
		lista.add(new Lavadora(50, "Blanco", 'F', 40, 40));
		lista.add(new Lavadora(50, "Negro", 'A', 70, 50));
		lista.add(new Lavadora(50, "Gris", 'C', 80, 20));
		lista.add(new Lavadora(50, "Azul", 'D', 100, 60));
		
		double totalLavadoras = 0;
		double totalTelevisiones = 0;
		double totalGeneral = 0;
 
		for (Electrodomestico e : lista) {
			System.out.println(e);
 
			double precio = e.precioFinal();
			totalGeneral += precio;
 
			if (e instanceof Lavadora) {
				totalLavadoras += precio;
			} else if (e instanceof Television) {
				totalTelevisiones += precio;
			}
		}
		
		System.out.println("Total de precio en lavadoras: " + totalLavadoras);
		System.out.println("Total de precio en televisiones: " + totalTelevisiones);
		System.out.println("Total de precio en electrodomesticos: " + totalGeneral);
 
}
}
