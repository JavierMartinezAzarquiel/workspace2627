package hojaDeEjercicios;

public class Ejercicio11 {




	public static void main(String[] args) {
		int[][] m = {
				{1, 4, 6, 2, 9},
				{4, 8, 5, 5, 3},
				{6, 5, 4, 7, 2},
				{2, 5, 7, 9, 4},
				{9, 3, 2, 4, 3}
		};

		boolean simetrica = true;

		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				if (m[i][j] != m[j][i]) {
					simetrica = false;
				}
			}
		}

		System.out.println(simetrica);
	}
}
