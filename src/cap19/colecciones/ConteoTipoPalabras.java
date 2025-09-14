package cap19.colecciones;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.TreeSet;

public class ConteoTipoPalabras {
	
	private Map <String, Integer> mapa;
	private Scanner scanner;
	
	public ConteoTipoPalabras() {
		// TODO Auto-generated constructor stub
		mapa = new HashMap <String, Integer> ();
		scanner = new Scanner (System.in);
		crearMap();
		mostrarMap();		
	}
	
	private void crearMap(){
		System.out.println( "Escriba una cadena:" );
		String entrada = scanner.nextLine();
		
		StringTokenizer tokenizer = new StringTokenizer(entrada);
		while(tokenizer.hasMoreTokens()){
			String palabra = tokenizer.nextToken().toLowerCase();
			if(mapa.containsKey(palabra)){
				int cuenta = mapa.get(palabra);
				mapa.put(palabra, cuenta + 1);
			}else
				mapa.put(palabra, 1);		
		}		
	}
	
	private void mostrarMap(){
		Set <String> claves = mapa.keySet();		
		TreeSet <String> clavesOrdenadas = new TreeSet <String> (claves);
		System.out.println("El mapa contiene:\nClave\t\tValor" );
		for(String clave : clavesOrdenadas)
			System.out.printf("%-10s%10s\n", clave, mapa.get( clave ) );
		
		System.out.printf("\nsize:%d\nisEmpty:%b\n", mapa.size(), mapa.isEmpty());
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new ConteoTipoPalabras();
	}

}
