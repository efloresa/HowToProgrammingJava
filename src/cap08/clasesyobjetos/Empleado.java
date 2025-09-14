/**
 * 
 */
package cap08.clasesyobjetos;


/**
 * @author erik.flores
 *
 */
public class Empleado {

	/**
	 * 
	 */
	
	private String primerNombre;
	private String apellidoPaterno;
	private Fecha fechaNacimiento;
	private Fecha fechaContratacion;
	
	public Empleado() {
		// TODO Auto-generated constructor stub
	}
	
	public Empleado(String nombre, String apellido, Fecha fechaDeNacimiento, Fecha fechaDeContratacion){
		primerNombre = nombre;
		apellidoPaterno = apellido;
		fechaNacimiento = fechaDeNacimiento;
		fechaContratacion = fechaDeContratacion;
	}
	
	public String toString(){
		return String.format("%s, %s, Contratado: %s, Cumpleanios: %s", primerNombre, apellidoPaterno, fechaContratacion, fechaNacimiento);
	}
	
}
