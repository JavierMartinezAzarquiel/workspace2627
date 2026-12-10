package hojaDeEjercicios;

public class Ejercicio5 {

	public static void main(String[] args) {
		/*
		 * Dado un array de 50 números entre 1 y 100, Escribir una lista ordenada con los
		   valores que no aparecen en el array.
		 */

		int[] array = new int[50];
		
		System.out.println("Contenido del Array");
		for (int i = 0; i < array.length; i++) {
			array[i] = (int)(Math.random()*100+1);
			System.out.print(array[i]+" ");
		}
		
		System.out.println("\nLista de valores que faltan:");
		//bucle para ir probando todos los números del 1 al 100
		for (int valor = 1;  valor <= 100 ; valor++) {
			//comprobar si el valor está en el array
			boolean encontrado = false;
//			for (int i = 0; i < array.length; i++) {
//				if(array[i] == valor) {
//					encontrado = true;
//					break;
//				}
//			}
			int i = 0;
			while(!encontrado && i < array.length) { 
				if(array[i] == valor) {
					encontrado = true;
				}
				i++;
			}
			//si no está, lo imprimo en pantalla
			if ( !encontrado ) {
				System.out.print(valor + " ");
			}
		}
		
		
	}

}
