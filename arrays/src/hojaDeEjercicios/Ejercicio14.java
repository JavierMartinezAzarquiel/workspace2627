package hojaDeEjercicios;

import java.util.Arrays;

public class Ejercicio14 {

	public static void main(String[] args) {
		
		int[][] tablero = new int[5][5];
		
		//rellenamos el tablero
		int contador =0;
		
		while(contador<10) {
			int fila = (int)(Math.random()*5);
			int columna = (int)(Math.random()*5);
			if (tablero[fila][columna] == 0) {
				tablero[fila][columna] = 1;
				contador++;
			}
		}
		
		for (int i = 0; i < tablero.length; i++) {
			System.out.println(Arrays.toString(tablero[i]));
		}

	}

}
