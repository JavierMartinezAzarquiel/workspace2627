package ejemplos;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class PruebaArrayList {

	public static void main(String[] args) {
		// Pruebas con ArrayList

		//declaración de un ArrayList
		ArrayList a = new ArrayList(); //ArrayList vacío
		
		//añado datos a la lista
		a.add("Hola");
		a.add(42);
		a.add(16.39);
		a.add(true);
		
		
		System.out.println(a.size());
		
		//sacar un valor de la lista
		double valor = (Double) a.get(2);
		System.out.println(valor);
		
		//ArrayList tipados (parametrizados)
		ArrayList<String> lista = new ArrayList<String>();
		lista.add("Juan");
		lista.add("María");
		lista.add("Carlos");
		lista.add("Pedro");
		
		System.out.println(lista);
		
		lista.add(1,"Sandra");
		
		System.out.println(lista);
		
		lista.remove("Carlos");
		
		System.out.println(lista);
		
		//bucle para recorrer el ArrayList
		for (int i = 0; i < lista.size() ; i++) {
			System.out.println(lista.get(i));
		}
		
		//bucle mas moderno foreach
		for (String nombre : lista) {
			System.out.println(nombre);
		}
		
		//bucle con un iterador
		for (Iterator<String> iterator = lista.iterator(); iterator.hasNext();) {
			System.out.println( iterator.next() );
		}
		
		//como convertir un array antiguo en ArrayList
		String[] antiguo = {"Hola","Adios","Hasta luego"};
		ArrayList<String> nuevo = new ArrayList<String>( Arrays.asList(antiguo) );
		
		
	}

}




