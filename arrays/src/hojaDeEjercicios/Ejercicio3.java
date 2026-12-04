package hojaDeEjercicios;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		/*
		 * Crea una agenda para almacenar nombres y direcciones de N personas. Después
			haz un programa que permita ir consultando el nombre y la dirección de las
			personas almacenadas.
		 */

		String[][] agenda = { {"Andres", "Calle Paris 17 4B, Toledo"},
							  {"Marta", "Plaza de Zocodover 16, Toledo"},
							  {"Luis", "Calle Europa 12 3A, Madrid"},
							  {"Carlos", "Calle Almagro 13 1C, Ciudad Real"},
							};
		
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("¿A quien buscas?: ");
		String nombre=teclado.nextLine();
		
		//buscar la dirección dentro de la agenda
		boolean encontrado = false;
		for (int i = 0; i < agenda.length; i++) {
			if (nombre.equalsIgnoreCase(agenda[i][0])) {
				encontrado = true;
				System.out.println("Su dirección es: " + agenda[i][1]);
			}
		}
		
		//si no hemos encontrado el nombre, nos disculpamos
		if(!encontrado) {
			System.out.println("Lo siento, nombre no encontrado");
		}
	}

}




