/**
 * 
 */
package cap19.colecciones;

/**
 * @author erik.flores
 *
 */

import java.util.List;
import java.util.Arrays;
import java.util.Collections;

public class Ordenamiento1 {
	
	private static final String[] palos = {"Corazones","Diamantes","Bastos","Espadas"};
	
	public void imprimirElementos(){
		List <String> lista = Arrays.asList(palos);
		System.out.printf("Elementos del arreglo desordenados:\n%s\n", lista);
		
		Collections.sort(lista);
		System.out.printf("Elementos del arreglo ordenados:\n%s\n", lista);
	}
	
	/**
	 * 
	 */
	public Ordenamiento1() {
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Ordenamiento1 orden1 = new Ordenamiento1();
		orden1.imprimirElementos();
	}

}
