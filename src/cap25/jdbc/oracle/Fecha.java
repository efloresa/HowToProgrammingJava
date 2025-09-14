/**
 * 
 */
package cap25.jdbc.oracle;

import java.util.StringTokenizer;

/**
 * @author erik.flores
 *
 */
class Fecha {
	
	private int mes;
	private int dia;
	private int anio;
	private String strFecha;
	/**
	 * 
	 */
	public Fecha() {
		// TODO Auto-generated constructor stub
	}
	
	public Fecha(String fecha) {
		// TODO Auto-generated constructor stub
		strFecha = fecha;
	}
	
	/*
	 * Contructor de Fecha formato MES/DIA/ANIO 
	 */
	public Fecha(int elDia, int elMes, int elAnio){
		mes = comprobarMes(elMes);
		anio = elAnio;
		dia = comprobarDia(elDia);
	}
		
	private int comprobarMes(int mesPrueba){
		if(mesPrueba > 0 && mesPrueba <= 12)
			return mesPrueba;
		
		throw new RuntimeException ("Mes invalido (" + mesPrueba +")." );
	}
	
	
	private int comprobarDia(int diaPrueba){
		int[] diasPorMes = { 0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 }; 
		
		if(diaPrueba > 0 && diaPrueba <= diasPorMes[mes])
			return diaPrueba;
		
		if(mes == 2 && diaPrueba == 29 && (anio%400 == 0 || (anio%4 == 0 && anio%100 != 0)))
			return diaPrueba;
		
		throw new RuntimeException ("Dia invalido (" + diaPrueba + ")." );		
	}
	
	public void comprobarFecha(){
		StringTokenizer token;
		int diaC = 0, mesC = 0, anioC = 0;
		token = new StringTokenizer(strFecha, "/");
		while(token.hasMoreElements()){
			diaC = Integer.parseInt(token.nextToken());
			mesC = Integer.parseInt(token.nextToken());
			anioC = Integer.parseInt(token.nextToken());
		}
		mes = comprobarMes(mesC);
		dia = comprobarDia(diaC);
		anio = anioC;
	}
	
	public String toString(){
		return String.format("FECHA: [%02d/%02d/%02d]", dia, mes, anio);
	}
	
	/*public static void main(String arg[]){
		Fecha fecha = new Fecha("30/13/1945");		
		fecha.comprobarFecha();
		//Fecha fecha = new Fecha(27,12,1978);
		System.out.println(fecha.toString());
	}*/
	
}
