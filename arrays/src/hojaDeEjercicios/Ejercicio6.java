package hojaDeEjercicios;

public class Ejercicio6 {

	public static void main(String[] args) {
		/*
		 * Programa que rellene un array de 4x4 de la siguiente manera:
		 *  1 0 0 0
			0 1 0 0
			0 0 1 0
			0 0 0 1
		 */


		int[][] array= new int[4][4];
		
		for (int i = 0; i < array.length; i++) {
			for (int j = 0; j < array.length; j++) {
				if(i==j) {
					array[i][j]=1;
				}else {
					array[i][j]=0;
				}
				System.out.print("["+array[i][j]+"]");
			}System.out.println();
		}

	}

}
