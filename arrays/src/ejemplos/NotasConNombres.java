package ejemplos;

import java.util.Iterator;

public class NotasConNombres {

	public static void main(String[] args) {
		/*
		 * Array de notas donde cada fila es un alumno y cada columna un módulo
		 */

		//declarar un array para todas las notas
		//int[][] notas = new int[3][7];
		
		int[][] notas = {  {8, 5, 3, 5, 2, 9, 7},
						   {7, 6, 10,6, 5, 5, 1},
						   {5, 9, 8, 6, 8, 3, 1} };

		String[] alumnos = {"Lucas", "Ana", "Ricardo"};
		String[] modulos = {"Entornos", "Programación", "BBDD", "IPE", "Lenguaje Marcas", "Sistemas", "Inglés"};

		/*Listado con los aprobados que tiene cada alumno
		 * Lucas: 5
		 * Ana: 6
		 * Ricardo: 5
		 */
		
		for (int i = 0; i < notas.length; i++) {
			int contador=0;
			for (int j = 0; j < notas[i].length; j++) {
				if(notas[i][j]>=5) {
					contador++;
				}
			}
			System.out.println(alumnos[i] +" tiene " + contador + " aprobados");
		}
		
		/*
		 * Listado con los módulos aprobados por cada alumno
		 * Lucas: Entornos Programación IPE Sistemas Inglés
		 * ...
		 */
		
		for (int i = 0; i < notas.length; i++) {
			System.out.print(alumnos[i]+": ");
			for (int j = 0; j < notas[i].length; j++) {
				if(notas[i][j]>=5) {
					System.out.print(modulos[j] +" ");
				}
			}
			System.out.println();
		}
		
		/*
		 * Listado de alumnos que han aprobado cada módulo
		 * Entornos: Lucas Ana Ricardo
		 * Programación: Lucas Ana Ricardo
		 * BBDD: Ana Ricardo
		 * ....
		 * Inglés: Lucas
		 */
		for (int j = 0; j < notas[0].length; j++) {
			System.out.print(modulos[j] + ": ");
			for (int i = 0; i < notas.length; i++) {
				if(notas[i][j]>=5) {
					System.out.print(alumnos[i] +" ");
				}
			}
			System.out.println();
		}
		
		/*
		 * Nota media de cada alumno
		 * Lucas: 7.4
		 * Ana: 8.3
		 * Ricardo: 6.1
		 */
		for (int i = 0; i < notas.length; i++) {
			int suma =0;
			for (int j = 0; j < notas[i].length; j++) {
				suma += notas[i][j];
			}
			double media = (double)suma / notas[i].length;
			System.out.println(alumnos[i] + ": " + media);
			System.out.printf("%s: %.2f\n",alumnos[i],media);
		}
	}

}








