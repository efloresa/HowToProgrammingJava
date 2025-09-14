/**
 * 
 */
package cap08.clasesyobjetos;


/**
 * @author erik.flores
 *
 */
public class PruebaTiempo1 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Tiempo1 tiempo = new Tiempo1();
		
		System.out.print("La hora universal inicial es: ");
		System.out.println(tiempo.aStringUniversal());
		
		System.out.print("La hora estandar inicial es: ");
		System.out.println(tiempo.toString());
		System.out.println();
		
		tiempo.setTiempo(12, 40, 26);
		System.out.print("La hora universal inicial despues de establecerTiempo es: ");
		System.out.println(tiempo.aStringUniversal());
		
		System.out.print("La hora estandar inicial despues de establecerTiempo es: ");
		System.out.println(tiempo.toString());
		System.out.println();
		
		tiempo.setTiempo(99, 99, 99);
		System.out.println("Despues de intentar ajustes invalidos: ");		
		System.out.print("Hora universal: ");
		System.out.println(tiempo.aStringUniversal());
		
		System.out.print("Hora estandar: ");
		System.out.println(tiempo.toString());
		System.out.println();		
		
	}

}
