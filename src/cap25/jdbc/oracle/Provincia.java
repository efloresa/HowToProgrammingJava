package cap25.jdbc.oracle;

public class Provincia {

	private int ID_PROVINCIA; 
	private String NOMBRE_PROVINCIA; 
	private String ABREVIATURA_PROVINCIA; 
	private int ID_PAIS; 
	private String ESTADO;	
	
	public Provincia() {
		// TODO Auto-generated constructor stub
	}
	
	public Provincia(int ID, String nombre, String abreviatura, int idPais, String estado){
		setID(ID);
		setNombreProvincia(nombre);
		setAbrProv(abreviatura);
		setIdPais(idPais);
		setEstado(estado);
	}
	
	public void setID(int idProvincia){
		ID_PROVINCIA = idProvincia;
	}
	
	public int getID(){
		return ID_PROVINCIA;
	}
	
	public void setNombreProvincia(String nombre){
		NOMBRE_PROVINCIA = nombre;
	}
	
	public String getNombreProvincia(){
		return NOMBRE_PROVINCIA;
	}
	
	public void setAbrProv(String abreviatura){
		ABREVIATURA_PROVINCIA = abreviatura;
	}
	
	public String getAbrProv(){
		return ABREVIATURA_PROVINCIA;
	}
	
	public void setIdPais(int idPais){
		ID_PAIS = idPais;
	}
	
	public int getIdPais(){
		return ID_PAIS;
	}
	
	public void setEstado(String estado){
		ESTADO = estado;
	}
	
	public String getEstado(){
		return ESTADO;
	}
	
	public String toString(){
		return String.format("PROVINCIA[ID: %d, NOMBRE: %s, ABREVIATURA: %s, ID PAIS: %d, ESTADO: %s]", getID(), getNombreProvincia(), getAbrProv(), getIdPais(), getEstado());
	}
	
}
