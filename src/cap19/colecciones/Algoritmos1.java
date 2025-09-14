/**
 * 
 */
package cap19.colecciones;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * @author erik.flores
 *
 */
public class Algoritmos1 {

	/**
	 * 
	 */
	
	private Character[] letras = {'P','C','M'};
	private Character[] copiaLetras;
	private List <Character> lista;
	private List <Character> copiaLista;
	
	public Algoritmos1() {
		// TODO Auto-generated constructor stub
		lista = Arrays.asList(letras);
		copiaLetras = new Character[3];
		copiaLista = Arrays.asList(copiaLetras);
		
		System.out.println("Lista inicial: ");
		imprimir(lista);
		
		Collections.reverse(lista);
		System.out.println("\nDespues de llamar a reverse: ");
		imprimir(lista);
		
		Collections.copy(copiaLista, lista);
		System.out.println("\nDespues de copy: ");
		imprimir(lista);
		
		Collections.fill(lista, 'R');
		System.out.println("\nDespues de llamar a fill: ");
		imprimir(lista);		
		
	}
	
	private void imprimir(List <Character> refLista){
		System.out.print("La lista es: ");
		for(Character elemento : refLista)
			System.out.printf("%s ", elemento);
		
		System.out.printf("\nMax: %s ", Collections.max(refLista));
		System.out.printf("  Min: %s\n", Collections.min(refLista));
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Algoritmos1();
	}

}
