package ExamenPendientes;

import java.util.Collections;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Autobus autobus = new Autobus(8);
		Scanner teclado = new Scanner(System.in);
		int opcion;
		String NIF;
		int edad;
		char abonado;
		String tipoAbono;
		int asiento = autobus.primerAsientoLibre();
		boolean cod;

		do {
			System.out.println("0) Salir del programa");
			System.out.println("1) Subir pasajero");
			System.out.println("2) Bajar pasajero");
			System.out.println("3) Imprimir autobus");
			System.out.println("4) Cambiar de asiento");
			System.out.println("5) Calcular edad media de pasajeros");
			System.out.println("6) Vaciar autobus");
			System.out.println("7) Ordenar por edad");
			System.out.println("8) Ordenar por NIF");
			System.out.println("9) Ordenar por precio final");
			opcion = teclado.nextInt();

			switch (opcion) {
			case 0 :
				System.out.println("Hasta pronto!!");
				break;
			case 1:
				if (autobus.comprobarAutobusLleno() == true) {
					System.out.println("Esta lleno");
				} else {
					System.out.println("Introduce el NIF: ");
					NIF = teclado.next();
					if (autobus.buscarNif(NIF) == true) {
						System.out.println("El pasajero ya existe");
					} else {
						System.out.println("Introduce la edad: ");
						edad = teclado.nextInt();
						if (edad < 0) {
							System.out.println("Edad no valida");
						} else {
							System.out.println("Eres abonado? s/n");
							abonado = teclado.next().charAt(0);
							if (abonado == 's') {
								System.out.println("Que tipo de abono tienes?");
								tipoAbono = teclado.next();
								autobus.annadirPasajero(new Abonado(NIF, edad, asiento, tipoAbono));
							} else {
								System.out.println("Indica si tienes o no codigo");
								cod = teclado.nextBoolean();
								autobus.annadirPasajero(new NoAbonados(NIF, edad, asiento, cod));
							}

						}

					}
				}

				break;
			case 2:
				if (autobus.comprobarAutobusLleno() == true) {
					System.out.println("Autobus lleno");
				} else {
					System.out.println("Indica el nif del pasajero que deseas bajar: ");
					NIF = teclado.next();
					if (autobus.buscarNif(NIF) == false) {
						System.out.println("Pasajero no encontrado");
					} else {
						System.out.println("Pasajero eliminado");
						autobus.bajarPasajero(NIF);
					}

				}
				break;
			case 3:
				System.out.println(autobus);
				break;
			case 4:
				if (autobus.busVacio()) {
					System.out.println("Autobús vacío");

				}

				System.out.print("DNI: ");
				String dniCambio = teclado.nextLine();

				Pasajero p = autobus.BuscarPasajero(dniCambio);

				if (p == null) {
					System.out.println("Pasajero no encontrado");

				}

				System.out.print("Nuevo asiento: ");
				int nuevo = teclado.nextInt();
				teclado.nextLine();

				if (nuevo < 1 || nuevo > 8 || !autobus.asientoLibre(nuevo)) {
					System.out.println("Asiento no válido");

				}

				p.setNumeroAsiento(nuevo);
				System.out.println("Cambio realizado");
				break;
			case 5:
				if (autobus.busVacio()) {
					System.out.println("Autobús vacío");
					break;
				}

				int suma = 0, total = 0;
				int sumaA = 0, contA = 0;
				int sumaN = 0, contN = 0;

				for (Pasajero pa : autobus.getPasajeros()) {

					suma += pa.getEdad();
					total++;

					if (pa instanceof Abonado) {
						sumaA += pa.getEdad();
						contA++;
					} else {
						sumaN += pa.getEdad();
						contN++;
					}
				}

				System.out.println("Media total: " + (double) suma / total);
				System.out.println("Media abonados: " + (contA == 0 ? 0 : (double) sumaA / contA));
				System.out.println("Media no abonados: " + (contN == 0 ? 0 : (double) sumaN / contN));
				break;

			case 6:
				if (autobus.busVacio()) {
					System.out.println("El autobus no tiene pasajeros");
				} else {
					System.out.println("Se ha vaciado el autobus");
					autobus.vaciarBus();
				}
				break;

			default:
				break;
			case 7:
				Collections.sort(autobus.getPasajeros(), new OrdenarPorEdad());
				System.out.println("--- Ordenado por edad ---");
 
				for (int i = 0; i < autobus.getPasajeros().size(); i++) {
					System.out.println(autobus.getPasajeros().get(i));
				}
				break;
 
			case 8:
				Collections.sort(autobus.getPasajeros(), new OrdenarPorNIF());
				System.out.println("--- Ordenado por NIF ---");
				for (int i = 0; i < autobus.getPasajeros().size(); i++) {
					System.out.println(autobus.getPasajeros().get(i));
				}
				break;
 
			case 9:
				Collections.sort(autobus.getPasajeros(), new OrdenarPorPrecioFinal());
				System.out.println("--- Ordenado por precio ---");
				for (int i = 0; i < autobus.getPasajeros().size(); i++) {
					System.out.println(autobus.getPasajeros().get(i));
				}
				break;
 
			
 
			}
		} while (opcion != 0);
		

	}

}
