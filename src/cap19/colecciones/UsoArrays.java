/**
 * 
 */
package cap19.colecciones;

/**
 * @author erik.flores
 *
 */

import java.util.Arrays;

public class UsoArrays {

	/**
	 * 
	 */
	private int arregloInt[] = { 1,2,3,4,5,6 };
	private double arregloDouble[] = { 8.4, 9.3, 0.2, 7.9, 3.4 };
	private int arregloIntLleno[], copiaArregloInt[];
	
	public UsoArrays() {
		// TODO Auto-generated constructor stub
		arregloIntLleno = new int[10];
		copiaArregloInt = new int[arregloInt.length];
		
		Arrays.fill(arregloIntLleno, 7);
		Arrays.sort(arregloDouble);
		
		System.arraycopy(this.arregloInt, 0, this.copiaArregloInt, 0, arregloInt.length);	
	}
	
	public void imprimirArreglos(){
		System.out.print("arregloDouble: ");
		for(double valorDouble: arregloDouble)
			System.out.printf("%.1f", valorDouble);
		
		System.out.print("\narregloInt: ");
		for(int valorInt: arregloInt)
			System.out.printf("%d", valorInt);
		
		System.out.print("\narregloIntLleno: ");
		for(int valorInt: arregloIntLleno)
			System.out.printf("%d", valorInt);
		
		System.out.print("\ncopiaArregloInt: ");
		for(int valorInt: copiaArregloInt)
			System.out.printf("%d", valorInt);
		
		System.out.print("\n");		
		
	}
	
	public int buscarUnInt(int valor){
		return Arrays.binarySearch(arregloInt, valor);
	}
	
	public void imprimirIgualdad(){
		boolean b = Arrays.equals(arregloInt, copiaArregloInt);
		System.out.printf("arregloInt %s copiaArregloInt\n", (b ? "==" : "!=") );
		
		b = Arrays.equals(arregloInt, arregloIntLleno);
		System.out.printf("arregloInt %s ArregloIntLleno\n", (b ? "==" : "!=") );
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		UsoArrays usoArreglos = new UsoArrays();
		
		usoArreglos.imprimirArreglos();
		usoArreglos.imprimirIgualdad();
		
		int ubicacion = usoArreglos.buscarUnInt(5);
		if ( ubicacion >=0 )
			System.out.printf("Se encontro el 5 en el elemento %d de arregloInt\n", ubicacion);
		else
			System.out.println("No se encontro el 5 en arregloInt");
		
		ubicacion = usoArreglos.buscarUnInt(8763);
		if ( ubicacion >=0 )
			System.out.printf("Se encontro el 8763 en el elemento %d de arregloInt\n", ubicacion);
		else
			System.out.println("No se encontro el 8763 en arregloInt");
			
	}
	
}
