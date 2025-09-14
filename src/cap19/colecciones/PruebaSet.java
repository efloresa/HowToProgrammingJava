package cap19.colecciones;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PruebaSet {
	
	private static final String[] colores = {"rojo", "blanco", "azul", "verde", "gris", "naranja", "carne", "blanco", "cyan", "durazno", "gris", "naranja"};
		
	public PruebaSet() {
		// TODO Auto-generated constructor stub
		List <String> lista = Arrays.asList(colores);
		System.out.printf("ArrayList: %s\n", lista);
		imprimirSinDuplicados(lista);
	}
	
	private void imprimirSinDuplicados(Collection <String> coleccion){
		Set <String> conjunto = new HashSet <String> (coleccion); 
		System.out.println("\nLos valores sin duplicados son: ");
		
		for(String s : conjunto)
			System.out.printf("%s ", s);
		
		System.out.println();
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new PruebaSet();
	}

}
