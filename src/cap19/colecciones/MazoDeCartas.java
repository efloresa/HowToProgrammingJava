/**
 * 
 */
package cap19.colecciones;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * @author erik.flores
 *
 */
public class MazoDeCartas {

	/**
	 * 
	 */
	
	private List <Carta> lista;
	
	public MazoDeCartas() {
		// TODO Auto-generated constructor stub
		Carta[] mazo = new Carta[52];
		int cuenta = 0;
		
		for(Carta.Palo palo : Carta.Palo.values()){
			for(Carta.Cara cara : Carta.Cara.values()){
				mazo[cuenta] = new Carta(cara, palo);
				cuenta++;
			}
		}
		
		lista = Arrays.asList(mazo);
		Collections.shuffle(lista);		
	}
	
	public void imprimirCartas(){
		for(int i = 0; i < lista.size(); i++)
			System.out.printf("%-20s%s", lista.get(i), (( i + 1 ) % 2 == 0)? "\n" : "\t");		
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MazoDeCartas cartas = new MazoDeCartas();
		cartas.imprimirCartas();
	}

}
