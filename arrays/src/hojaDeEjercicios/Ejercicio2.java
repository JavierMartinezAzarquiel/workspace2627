package hojaDeEjercicios;

public class Ejercicio2 {

	public static void main(String[] args) {
		// Dado un array de números enteros, realiza un programa que diga si está
		// ordenado o no.

		int[] numeros = {2, 15, 17, 31, 33, 47, 56, 71, 98};
		boolean ordenado = true;
		
		for (int i = 0; i < numeros.length -1 ; i++) { //paramos una posición antes para evitar error
			if (numeros[i] > numeros[i+1]) {
				ordenado = false;
				break;
			}
		}
		
		if (ordenado) {
			System.out.println("Está ordenado");
		} else {
			System.out.println("No está ordenado");
		}
		
	}

}
