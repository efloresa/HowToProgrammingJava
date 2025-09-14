/**
 * 
 */
package cap19.colecciones;

/**
 * @author erik.flores
 *
 */

import java.util.Vector;
import java.util.NoSuchElementException;

public class PruebaVector {
	
	private static final String[] colores = {"rojo","blanco","azul"};
	/**
	 * 
	 */
	public PruebaVector() {
		// TODO Auto-generated constructor stub
		Vector <String> vector = new Vector <String> ();
		imprimirVector(vector);
		
		for(String color : colores)
			vector.add(color);
		
		imprimirVector(vector);
		
		try{
			System.out.printf("Primer elemento: %s\n", vector.firstElement());
			System.out.printf("Ultimo elemento: %s\n", vector.lastElement());
		}catch(NoSuchElementException e){
			e.printStackTrace();
		}
		
		if(vector.contains("rojo"))
			System.out.printf("se encontro \"rojo\" en el indice %d\n\n", vector.indexOf("rojo"));
		else 
			System.out.println("no se encontro \"rojo\"\n");
		
		vector.remove("rojo");
		System.out.println("se elimino \"rojo\"");
		imprimirVector(vector);
		
		if(vector.contains("rojo"))
			System.out.printf("se encontro \"rojo\" en el indice %d\n\n", vector.indexOf("rojo"));
		else 
			System.out.println("no se encontro \"rojo\"\n");
		
		System.out.printf("\nTamanio: %d\nCapacidad: %d\n", vector.size(), vector.capacity());
		
	}
	
	private void imprimirVector(Vector <String> vectorAImprimir){
		if(vectorAImprimir.isEmpty())
			System.out.println("El vector esta vacio");
		else{
			System.out.println("El vector contiene: ");
			for(String elemento : vectorAImprimir)
				System.out.printf("%s ", elemento);
		}
		System.out.println("\n");
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new PruebaVector();
	}

}
