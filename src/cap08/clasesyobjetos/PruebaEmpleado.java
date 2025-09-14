/**
 * 
 */
package cap08.clasesyobjetos;


/**
 * @author erik.flores
 *
 */
public class PruebaEmpleado {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Fecha nacimiento = new Fecha(9, 11, 1950);
		Fecha contratacion = new Fecha(8, 25, 1978);
		Empleado empleado = new Empleado("Henry", "Flores", nacimiento, contratacion);
		System.out.println(empleado);
	}
	
}
