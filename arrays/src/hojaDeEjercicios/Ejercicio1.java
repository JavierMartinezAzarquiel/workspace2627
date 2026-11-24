package hojaDeEjercicios;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		/*
		 * En un array de 20 elementos hay almacenados números enteros. Haz un
			programa que pida un número y diga cuantas veces aparece el número dentro del
			array.
		 */

		int[] numeros = new int[20];
		
		//Rellenamos el array con números aleatorios
		for (int i = 0; i < numeros.length; i++) {
			numeros[i] = (int)(Math.random()*50);
			System.out.print(numeros[i]+" ");
		}
		
		Scanner teclado = new Scanner(System.in);
		System.out.print("\nTeclea un número: ");
		int valor = teclado.nextInt();
		int contador = 0;
		
		for (int i = 0; i < numeros.length; i++) {
			if(numeros[i] == valor) {
				contador++;
			}
		}
		
		System.out.println("El valor "+ valor+ " aparece " + contador + " veces");
	}

}
