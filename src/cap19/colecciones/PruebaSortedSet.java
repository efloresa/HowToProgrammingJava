package cap19.colecciones;

import java.util.Arrays;
import java.util.SortedSet;
import java.util.TreeSet;

public class PruebaSortedSet {
	
	private static final String[] nombres = {"amarillo", "verde", "negro", "carne", "gris", "blanco", "naranja", "rojo", "verde"};
	
	public PruebaSortedSet() {
		// TODO Auto-generated constructor stub
		SortedSet <String> arbol = new TreeSet <String> (Arrays.asList(nombres));
		System.out.println("Conjunto ordenado: ");
		imprimirConjunto(arbol);
		
		System.out.print("\nheadSet (\"naranja\"): ");
		imprimirConjunto(arbol.headSet("naranja"));
		
		System.out.print("tailSet (\"naranja\"): " );
		imprimirConjunto(arbol.tailSet("nranja"));
		
		System.out.printf("primero: %s\n", arbol.first());
		System.out.printf("ultimo : %s\n", arbol.last());		
	}
	
	private void imprimirConjunto(SortedSet <String> conjunto){
		for(String s : conjunto)
			System.out.printf("%s ", s);
		
		System.out.println();
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new PruebaSortedSet();
	}

}
