package ejemplos;

public class TresDimensiones {

	public static void main(String[] args) {
		/*
		 * Organizar los datos de numero de alumnos de una Universidad
		 * Filas: Grados que se imparten
		 * Columnas: Cursos 1º a 4º
		 * Profundidad: Sexo de los alumnos(Mujer, Hombre)
		 */

		int[][][] datos = { { {23,20}, {21,18}, {18,16}, {15,14} },
							{ {25,28}, {16,15}, {19,15}, {16,13} },
							{ {28,22}, {20,17}, {18,16}, {15,19} },
							{ {25,23}, {24,19}, {17,19}, {17,18} },
							{ {21,27}, {20,18}, {18,12}, {19,17} },
						  };
		
		String[] grados = {"Matemáticas", "Derecho", "Informática", "Física", "Medicina"};
		String[] cursos = {"Primero", "Segundo", "Tercero", "Cuarto"};
		String[] sexo = {"Mujer", "Hombre"};
		
		
		/*Listado de cuantos alumnos hay
		 * por cada uno de los grados
		 * Matemáticas: 180 alumnos
		 * Derecho: 143 alumnos
		 */
		for (int i = 0; i < datos.length; i++) {
			int suma = 0; //una suma para cada grado
			for (int j = 0; j < datos[i].length; j++) {
				for (int k = 0; k < datos[i][j].length; k++) {
					suma += datos[i][j][k];
				}
			}
			System.out.println(grados[i]+": " + suma +" alumnos");
		}
		
		/*
		 * Listado de cuantos alumnos hay en cada curso
		 * Primero: 200 alumnos
		 * Segundo: 183 alumnos
		 * 
		 */
		
		for (int j = 0; j < datos[0].length; j++) {
			int suma = 0; //una suma por cada curso(columna)
			for (int i = 0; i < datos.length; i++){
				for (int k = 0; k < datos[i][j].length; k++) {
					suma += datos[i][j][k];
				}
			}
			System.out.println(cursos[j]+": " + suma +" alumnos");
		}
		
		/*
		 * Listado de alumnos por sexo
		 * Mujer: 482
		 * Hombre: 471
		 */
		
		for (int k = 0; k < datos[0][0].length; k++) {
			int suma = 0; //una suma por cada sexo
			for (int i = 0; i < datos.length; i++){
				for (int j = 0; j < datos[i].length; j++){
					suma += datos[i][j][k];
				}
			}
			System.out.println(sexo[k]+": " + suma);
		}
		
		/*
		 * Lista de alumnos por grado y curso
		 * Matemáticas: Primero: 43 Segundo: 41 Tercero:38 Cuarto:36
		 * ......
		 * Medicina: Primero: 43 Segundo: 41 Tercero:38 Cuarto:36
		 */
		for (int i = 0; i < datos.length; i++) {
			System.out.print(grados[i] + ": "); 
			for (int j = 0; j < datos[i].length; j++) {
				int suma = 0;
				for (int k = 0; k < datos[i][j].length; k++) {
					suma += datos[i][j][k];
				}
				System.out.print(cursos[j] +": " + suma+" ");
			}
			System.out.println();
		}
		
		/*
		 * Listado de alumnos y alumnas por grado
		 * Matemáticas: Mujer: 200 Hombre: 200
		 * .....
		 * Medicina: Mujer: 220 Hombre: 180
		 */
		for (int i = 0; i < datos.length; i++) {
			System.out.print(grados[i] + ": "); 
			for (int k = 0; k < datos[i][0].length; k++) {
				int suma = 0;
				for (int j = 0; j < datos[i].length; j++) {
					suma += datos[i][j][k];
				}
				System.out.print(sexo[k] +": " + suma+" ");
			}
			System.out.println();
		}
		
		/*
		 * Averiguar que curso tiene menos paridad
		 * El grupo con menos parida es: Segundo de Informática
		 */
		int maximaDiferencia=0, grado=0, curso=0;  //valores iniciales
		for (int i = 0; i < datos.length; i++) {
			for (int j = 0; j < datos[i].length; j++) {
				if(Math.abs(datos[i][j][0] - datos[i][j][1]) > maximaDiferencia) { 
					maximaDiferencia = Math.abs(datos[i][j][0] - datos[i][j][1]);
					grado = i;
					curso = j;
				}
			}
		}
		System.out.println("El grupo con menos paridad es: " + cursos[curso] + " de " + grados[grado]);
		
		
	}

}
