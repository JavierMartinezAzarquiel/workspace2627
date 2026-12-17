package hojaDeEjercicios;

import java.util.Arrays;
import java.util.Iterator;

public class Ejercicio10B {

	public static void main(String[] args) {
		
	        int[][] m = new int[5][5];
	       
	        for(int i = 0; i < m.length; i++) {
	        	for (int j = 0; j < m[i].length; j++) {
					if(i+j <= 4) {
						m[i][j] = i+j;
					}else {
						m[i][j] = 8 - (i+j);
					}
	        		
				}
	        }
	        
	        for (int i = 0; i < m.length; i++) {
				System.out.println(Arrays.toString(m[i]));
			}
	}

}
