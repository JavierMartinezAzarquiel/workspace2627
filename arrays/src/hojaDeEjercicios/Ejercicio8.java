package hojaDeEjercicios;

public class Ejercicio8 {

	public static void main(String[] args) {
		/*
		 * Comprobar si un array de 5x5 es un cuadro mágico. Se considera un cuadro
				mágico aquel en el que las filas, las columnas y las diagonales suman igual.
				
				15 8 1 24 17
				16 14 7 5 23
				22 20 13 6 4
				3 21 19 12 10
				9 2 25 18 11
		 */

		int[][] a= {{15, 8, 1,24,17},
					{16,14, 7, 5,23},
					{22,20,13, 6, 4},
					{ 4,21,19,12,10},
					{ 9, 2,25,18,11}};
		boolean magico = true; //de momento pienso que el array es cuadro mágico
		
		int diagonal = 0;
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				if(i==j) {
					diagonal += a[i][j];
				}
			}
		}
		System.out.println("Primera diagonal: " + diagonal);
		
		int diagonal2 = 0;
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				if( i+j==4 ) {
					diagonal2 += a[i][j];
				}
			}
		}
		System.out.println("Segunda diagonal: " + diagonal2);
		if(diagonal != diagonal2) {
			magico= false;
		}else {
			//compruebo las filas
			for (int i = 0; i < a.length && magico; i++) {
				int suma = 0;
				for (int j = 0; j < a[i].length; j++) {
					suma += a[i][j];
				}
				System.out.println("Fila " + i + ": " + suma);
				if(suma != diagonal) {
					magico = false;
				}
			}	
			
			//comprobar las columnas
			for (int j = 0; j < a[0].length && magico; j++){
				int suma =0;
				for (int i = 0; i < a.length; i++) {
					suma += a[i][j];
				}
				System.out.println("Columna " + j + ": " + suma);
				if(suma != diagonal) {
					magico = false;
				}
			}
		}
		
		//Muestro el resultado
		if(magico) {
			System.out.println("Es cuadro mágico");
		}else {
			System.out.println("NO es cuadro mágico");
		}
		
	}

}
