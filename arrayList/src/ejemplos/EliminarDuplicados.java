package ejemplos;

import java.util.ArrayList;
import java.util.Scanner;

public class EliminarDuplicados {

	public static void main(String[] args) {
		// crear un conjunto de numeros enteros (Collection)

		ArrayList<Integer> conjunto = new ArrayList<Integer>();

		//Pedir numeros hasta que pongamos el 0 y los vamos añadiendo al conjunto
		Scanner teclado = new Scanner(System.in);
		int numero;
		do {
			System.out.print("Teclea un numero: ");
			numero = teclado.nextInt();
			conjunto.add(numero);
		} while (numero != 0);

		System.out.println("Conjunto: "+ conjunto);

		//eliminar los números duplicados en el conjunto
		ArrayList<Integer> temporal = new ArrayList<Integer>();
		for (Integer dato : conjunto) {
			if (!temporal.contains(dato)) {
				temporal.add(dato);
			}
		}
		
		System.out.println(temporal);
	}

}
