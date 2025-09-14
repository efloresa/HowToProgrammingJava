/**
 * 
 */
package cap19.colecciones;

import java.util.PriorityQueue;

/**
 * @author erik.flores
 *
 */
public class PruebaPriorityQueue {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PriorityQueue <Double> cola = new PriorityQueue <Double> ();
		
		cola.offer(3.2);
		cola.offer(9.8);
		cola.offer(5.4);
		
		System.out.print("Sondeando de cola: ");
		
		while(cola.size() > 0){
			System.out.printf("%.1f ", cola.peek());
			cola.poll();
		}
		
	}

}
