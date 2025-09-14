/**
 * 
 */
package cap19.colecciones;

/**
 * @author erik.flores
 *
 */

import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class PruebaCollection {
	
	private static final String[] colores = {"MAGENTA","ROJO","BLANCO","AZUL","CYAN"};
	private static final String[] eliminarColores = {"ROJO","BLANCO","AZUL"};
	
	/**
	 * 
	 */
	public PruebaCollection() {
		// TODO Auto-generated constructor stub
		List <String> lista = new ArrayList <String>();
		List <String> eliminarLista = new ArrayList <String>();
		
		for(String color : colores)
			lista.add(color);
		
		for(String color : eliminarColores)
			eliminarLista.add(color);
		
		System.out.println("ArrayList: ");
		for(int cuenta = 0; cuenta < lista.size(); cuenta++)
			System.out.printf("%s ", lista.get(cuenta));
		
		eliminarColores(lista, eliminarLista);
		
		System.out.println("\n\nArrayList despues de llamar a eliminar colores: ");
		
		for(String color : lista)
			System.out.printf("%s ", color);		
	}
	
	private void eliminarColores(Collection <String> coleccion1, Collection <String> coleccion2){
		Iterator <String> iterador = coleccion1.iterator();
		
		while(iterador.hasNext())
			if (coleccion2.contains(iterador.next()))
				iterador.remove();
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new PruebaCollection();
	}

}
