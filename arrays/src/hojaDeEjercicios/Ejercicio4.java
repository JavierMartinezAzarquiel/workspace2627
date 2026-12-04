package hojaDeEjercicios;

import java.util.Iterator;

public class Ejercicio4 {

	public static void main(String[] args) {
		/*
		 * Programa que ordene los índices de un array de enteros. A partir del array
			original debe generar otro donde aparezcan ordenados los índices de mayor a
			menor.
			
					Array original
					0   1  2  3  4
					34 54 12 85 45
					Array resultado
					3 1 4 0 2
		 */
		
		int[] original = {34, 54, 12, 85, 45};
		int[] resultado = new int[original.length]; //el array resultado tiene el mismo tamaño que el original

		//Repetir esto tantas veces como longitud tenga el array
		for (int i = 0; i < resultado.length; i++) {
			//buscar dentro del array original el mayor de todos
			int lugarDelMayor = 0;
			for (int j = 1; j < original.length; j++) {
				if(original[j] > original[lugarDelMayor]) {
					lugarDelMayor = j;
				}
			}
			//anoto el lugar donde está
			resultado[i] = lugarDelMayor;
			//lo elimino del array
			original[lugarDelMayor] = Integer.MIN_VALUE; 
		}
		
		//mostramos resultado
		for (int i = 0; i < resultado.length; i++) {
			System.out.print( resultado[i] + " ");
		}
				
	}

}
