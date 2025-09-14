/**
 * 
 */
package cap19.colecciones;

import java.util.EmptyStackException;
import java.util.Stack;

/**
 * @author erik.flores
 *
 */
public class PruebaStack {

	/**
	 * 
	 */
	public PruebaStack() {
		// TODO Auto-generated constructor stub
		Stack <Number> pila = new Stack <Number> ();
		Long numeroLong = 12L;
		Integer numeroInt = 34567;
		Float numeroFloat = 1.0F;
		Double numeroDouble = 1234.5678;
		
		pila.push(numeroLong);
		imprimirPila(pila);
		pila.push(numeroInt);
		imprimirPila(pila);
		pila.push(numeroFloat);
		imprimirPila(pila);
		pila.push(numeroDouble);
		imprimirPila(pila);
		
		try{
			Number objetoEliminado = null;
			
			while(true){
				objetoEliminado = pila.pop();
				System.out.printf("%s se saco\n", objetoEliminado);
				imprimirPila(pila);
			}
		}catch(EmptyStackException e){
			e.printStackTrace();
		}		
	}
	
	private void imprimirPila(Stack <Number> pila){
		if (pila.isEmpty())
			System.out.println("la pila esta vacia\n");
		else{
			System.out.print("la pila contiene: ");
			for(Number numero : pila)
				System.out.printf("%s ", numero);
			
			System.out.print("(superior) \n\n");
		}
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new PruebaStack();
	}

}
