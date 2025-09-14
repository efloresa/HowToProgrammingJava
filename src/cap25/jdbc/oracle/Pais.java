
package cap25.jdbc.oracle;

public class Pais {

	private int ID_PAIS; 
	private String NOMBRE_PAIS; 
	private String ABREVIATURA_PAIS; 
	private int REGION_ID; 
	private String ESTADO;
	
	public Pais() {
		// TODO Auto-generated constructor stub
	}
	
	public Pais(int ID, String nombre, String abreviatura, int idRegion, String estado){
		setID(ID);
		setNombrePais(nombre);
		setAbrPais(abreviatura);
	}
	
	public void setID(int idPais){
		ID_PAIS = idPais;
	}
	
	public int getID(){
		return ID_PAIS;
	}
	
	public void setNombrePais(String nombre){
		NOMBRE_PAIS = nombre;
	}
	
	public String getNombrePais(){
		return NOMBRE_PAIS;
	}
	
	public void setAbrPais(String abreviatura){
		ABREVIATURA_PAIS = abreviatura;
	}
	
	public String getAbrPais(){
		return ABREVIATURA_PAIS;
	}
	
	public void setIdRegion(int idRegion){
		REGION_ID = idRegion;
	}
	
	public int getIdRegion(){
		return REGION_ID;
	}
	
	public void setEstado(String estado){
		ESTADO = estado;
	}
	
	public String getEstado(){
		return ESTADO;
	}
	
	public String toString(){
		return String.format("PAIS[ID: %d, NOMBRE: %s, ABREVIATURA: %s, ID REGION: %d, ESTADO: %s]", getID(), getNombrePais(), getAbrPais(), getIdRegion(), getEstado());
	}
	
}
