package hojaDeEjercicios;

import java.util.Arrays;

public class Ejercicio10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	        int[][] m = new int[5][5];
	        int max = m.length - 1; // 4
	        int cont = 0, cont2=4;
	        int j=0;
	   
	        
	        for(int i = 0; i < m.length; i++) {
	        	cont=i;
	        	while(j<m.length) {
	        	
	        		if(cont<max) {
	        			m[i][j]=cont;
	        			cont++;
	        		}else {
	        			m[i][j]=cont2;
	        			cont2--;
	        		}
	        		j++;
	        	}
	        	j=0;
	        	cont2=4;
	        }
	        
	        for (int i = 0; i < m.length; i++) {
				System.out.println(Arrays.toString(m[i]));
			}
	}

}
