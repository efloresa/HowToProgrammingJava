/**
 * 
 */
package cap19.colecciones;

/**
 * @author erik.flores
 *
 */

class Carta {

	/**
	 * 
	 */
	
	public static enum Cara {As, Dos, Tres, Cuatro, Cinco, Seis, Siete, Ocho, Nueve, Diez, Jota, Q, K};
	public static enum Palo {Bastos, Diamantes, Corazones, Espadas};
	
	private final Cara cara;
	private final Palo palo;
	
	public Carta(Cara caraCarta, Palo paloCarta) {
		// TODO Auto-generated constructor stub
		cara = caraCarta;
		palo = paloCarta;
	}
	
	public Cara getCara(){
		return cara;
	}
	
	public Palo getPalo(){
		return palo;
	}
	
	public String toString(){
		return String.format("%s de %s", cara, palo);
	}
	
}
