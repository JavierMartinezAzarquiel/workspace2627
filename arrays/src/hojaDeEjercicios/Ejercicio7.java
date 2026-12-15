package hojaDeEjercicios;

import java.util.Arrays;
import java.util.Iterator;

public class Ejercicio7 {

	public static void main(String[] args) {
		/*
		 * Dado un array de 3x3 elementos, calcular la suma de sus filas y sus columnas
			almacenándolas en dos array de 3 elementos.
		 */

		int[][] a = new int[3][3];
		int[] f = new int[3];
		int[] c = new int[3];
		
		//rellenamos el array
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				a[i][j] = (int)(Math.random()*20 + 1);
			}
		}
		
		//imprimimos el array en pantalla
		for (int i = 0; i < a.length; i++) {
			System.out.println(Arrays.toString(a[i]));
		}
		
		//hacer la suma de cada fila
		for (int i = 0; i < a.length; i++) {
			int suma =0;
			for (int j = 0; j < a[i].length; j++) {
				suma += a[i][j];
			}
			f[i] = suma;
		}
		
		//hacer la suma de cada columna
		for (int j = 0; j < a[0].length; j++){
			int suma =0;
			for (int i = 0; i < a.length; i++) {
				suma += a[i][j];
			}
			c[j] = suma;
		}
		
		System.out.println("Filas " + Arrays.toString(f));
		System.out.println("Columnas " + Arrays.toString(c));
	}

}
