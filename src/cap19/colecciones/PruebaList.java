/**
 * 
 */
package cap19.colecciones;

/**
 * @author erik.flores
 *
 */

import java.util.List;
import java.util.LinkedList;
import java.util.ListIterator;

public class PruebaList {
	private static final String[] colores = {"negro","amarillo","verde","azul","violeta","plateado"};
	private static final String[] colores2 = {"dorado","blanco","cafe","azul","gris","plateado"};
	/**
	 * 
	 */
	public PruebaList() {
		// TODO Auto-generated constructor stub
		List <String> lista1 = new LinkedList <String> ();
		List <String> lista2 = new LinkedList <String> ();
		
		for(String color : colores)
			lista1.add(color);
		
		for(String color : colores2)
			lista2.add(color);
		
		lista1.addAll(lista2);
		lista2 = null;
		
		imprimirLista(lista1);
		
		convertirCadenasAMayusculas(lista1);
		imprimirLista(lista1);
		
		System.out.print("\nEliminando elementos 4 a 6...");
		eliminarElementos(lista1, 4, 7);
		imprimirLista(lista1);
		imprimirListaInversa(lista1);
		
	}
	
	public void imprimirLista(List <String> lista){
		System.out.println("\nlista: ");
		for(String color : lista)
			System.out.printf("%s ", color);
		System.out.println();
	}
	
	private void convertirCadenasAMayusculas(List <String> lista){
		ListIterator <String> iterador = lista.listIterator();
		
		while(iterador.hasNext()){
			String color = iterador.next();
			iterador.set(color.toUpperCase());
		}		
	}
	
	private void eliminarElementos(List <String> lista, int inicio, int fin){
		lista.subList(inicio, fin).clear();
	}
	
	private void imprimirListaInversa(List <String> lista){
		ListIterator <String> iterador = lista.listIterator(lista.size());
		System.out.println("\nLista inversa: ");
		
		while(iterador.hasPrevious())
			System.out.printf("%s ", iterador.previous());
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new PruebaList();
	}

}
