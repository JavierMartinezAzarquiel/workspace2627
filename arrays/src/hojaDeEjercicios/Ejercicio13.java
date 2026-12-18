package hojaDeEjercicios;

import java.util.ArrayList;

public class Ejercicio13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[][] numeros = {{0, 0, 0, 0, 0, 0},
				{0, 0, 0, 0, 5, 0},
				{0, 8, 0, 0, 0, 9},
				{0, 0, 0, 0, 0, 0},
				{0, 0, 0, 7, 0, 0},
				{0, 0, 3, 0, 0, 0}};

		ArrayList<Integer> resultado = new ArrayList<Integer>();
		
		for (int i = 0; i < numeros.length; i++) {
			for (int j = 0; j < numeros[i].length; j++) {
				if (numeros[i][j] != 0) {
					resultado.add(numeros[i][j]);
					resultado.add(i);
					resultado.add(j);
				}
			}
		}
		System.out.println(resultado);
	}

}
