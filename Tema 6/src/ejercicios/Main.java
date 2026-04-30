package ejercicios;



public class Main {
	public static void main(String[] args) {
	
		FechaConTiempo fecha = new FechaConTiempo(12, 11, 1999, 2, 23, 15);
		FechaConTiempo fecha2 = new FechaConTiempo(12, 11, 1999, 2, 23, 15);
		
		System.out.println(fecha);
		
		//fecha.incrementarAnio();
		//fecha.incrementarMes();
		//fecha.incrementarDia();
		
		//fecha.incrementarHora();
		//fecha.incrementarMinuto();
		//fecha.incrementarSegundo();
		
		System.out.println(fecha);
		
		System.out.println(fecha.hashCode() == fecha2.hashCode());
	
				
				
	}

}
