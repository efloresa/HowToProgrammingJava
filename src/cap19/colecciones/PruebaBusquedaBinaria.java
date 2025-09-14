/**
 * 
 */
package cap19.colecciones;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * @author erik.flores
 *
 */
public class PruebaBusquedaBinaria {

	/**
	 * 
	 */
	
	private static final String[] colores = {"rojo", "blanco", "azul", "negro", "amarillo", "morado", "carne", "rosa"};
	private List <String> lista;
	
	public PruebaBusquedaBinaria() {
		// TODO Auto-generated constructor stub
		lista = new ArrayList <String> (Arrays.asList(colores));
		Collections.sort(lista);
		System.out.printf("ArrayList ordenado: %s\n", lista );
	}
	
	private void buscar(){
		imprimirResultadosBusqueda(colores[3]);
		imprimirResultadosBusqueda(colores[0]);
		imprimirResultadosBusqueda(colores[7]);
		imprimirResultadosBusqueda("aqua");
		imprimirResultadosBusqueda("gris");
		imprimirResultadosBusqueda("verdeazulado");
	}
	
	private void imprimirResultadosBusqueda(String clave){
		int resultado = 0;
		System.out.printf("\nBuscando: %s\n", clave );
		resultado = Collections.binarySearch(lista, clave);
		
		if(resultado >= 0)
			System.out.printf("Se encontro en el indice %d\n", resultado );
		else
			System.out.printf("No se encontro (%s)\n", clave );
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PruebaBusquedaBinaria pruebaBusquedaBinaria = new PruebaBusquedaBinaria();
		pruebaBusquedaBinaria.buscar();
	}

}
