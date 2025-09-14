/**
 * 
 */
package cap19.colecciones;

/**
 * @author erik.flores
 *
 */

import java.util.LinkedList;
import java.util.Arrays;

public class UsoToArray {
	
	/**
	 * 
	 */
	public UsoToArray() {
		// TODO Auto-generated constructor stub
		String[] colores = {"negro","azul","amarillo"};
		
		LinkedList <String> enlaces = new LinkedList <String> (Arrays.asList(colores));
		enlaces.addLast("rojo");
		enlaces.add("rosa");
		enlaces.add(3, "verde");
		enlaces.addFirst("cyan");
		
		colores = enlaces.toArray(new String[enlaces.size()]);
		
		System.out.println("colores: ");
		
		for(String color : colores)
			System.out.println(color);
		
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new UsoToArray();
	}

}
