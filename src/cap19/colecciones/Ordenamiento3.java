/**
 * 
 */
package cap19.colecciones;

/**
 * @author erik.flores
 *
 */

import cap08.clasesyobjetos.Tiempo2;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class Ordenamiento3 {

	/**
	 * @param args
	 */
	
	public void imprimirElementos(){
		List <Tiempo2> lista = new ArrayList <Tiempo2> ();
		lista.add( new Tiempo2(6,24,34) );
		lista.add( new Tiempo2(18,14,58) );
		lista.add( new Tiempo2(6,05,34) );
		lista.add( new Tiempo2(12,14,58) );
		lista.add( new Tiempo2(6,24,22) );
		
		System.out.printf("Elementos del arreglo desordenados:\n%s\n", lista);
		
		Collections.sort(lista, new ComparadorTiempo());
		
		System.out.printf("Elementos de la lista ordenados:\n%s\n", lista);		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Ordenamiento3 ordenamiento3 = new Ordenamiento3();
		ordenamiento3.imprimirElementos();
	}

}
