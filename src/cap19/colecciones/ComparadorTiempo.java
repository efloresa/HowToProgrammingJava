/**
 * 
 */
package cap19.colecciones;

/**
 * @author erik.flores
 *
 */

import java.util.Comparator;

import cap08.clasesyobjetos.Tiempo2;

public class ComparadorTiempo implements Comparator <Tiempo2> {
	public int compare(Tiempo2 tiempo1, Tiempo2 tiempo2){
		int compararHora = tiempo1.getHora() - tiempo2.getHora();
		if(compararHora != 0)
			return compararHora;
		
		int compararMinuto = tiempo1.getMinuto() - tiempo2.getMinuto();
		if(compararMinuto != 0)
			return compararMinuto;
		
		int compararSegundo = tiempo1.getSegundo() - tiempo2.getSegundo();
		return compararSegundo;			
	}
	
}
