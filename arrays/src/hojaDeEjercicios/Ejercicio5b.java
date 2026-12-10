package hojaDeEjercicios;

import java.util.ArrayList;

public class Ejercicio5b {

	public static void main(String[] args) {
		/*
		 * Dado un array de 50 números entre 1 y 100, Escribir una lista ordenada con los
		   valores que no aparecen en el array.
		 */

		ArrayList<Integer> lista = new ArrayList<Integer>(50);
		
		System.out.println("Contenido del Array");
		for (int i = 0; i < 50; i++) {
			lista.add( (int)(Math.random()*100+1) );
		}
		System.out.println(lista);
		
		System.out.println("\nLista de valores que faltan:");
		//bucle para ir probando todos los números del 1 al 100
		for (int valor = 1;  valor <= 100 ; valor++) {
			//comprobar si el valor está en el array
			//si no está, lo imprimo en pantalla
			if ( ! lista.contains(valor)) {
				System.out.print(valor+" ");
			}
		}	
	}

}
