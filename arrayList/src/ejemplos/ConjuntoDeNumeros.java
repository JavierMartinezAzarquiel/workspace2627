package ejemplos;

import java.util.ArrayList;
import java.util.Scanner;

public class ConjuntoDeNumeros {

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
		
		//Quitar del conjunto los números mayores de 10
//		for (Integer dato : conjunto) {
//			if (dato > 10 ) {
//				conjunto.remove(dato);
//			}
//		}
		
		//vamos a hacer un ArrayList auxiliar para ir guardando los datos que me interesan
		ArrayList<Integer> temporal = new ArrayList<Integer>();
		for (Integer dato : conjunto) {
			if (dato <=10) {
				temporal.add(dato);
			}
		}
		conjunto = temporal; //descarto el conjunto antiguo y me quedo con el nuevo
		
		System.out.println("Conjunto: "+ conjunto);
	
		
		//Eliminar todos los números en una sola línea, con notación Lambda
		conjunto.removeIf( (Integer dato) -> dato>10);
		
		System.out.println("Conjunto: "+ conjunto);
	}

}






