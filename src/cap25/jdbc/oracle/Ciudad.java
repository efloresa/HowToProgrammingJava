package cap25.jdbc.oracle;

public class Ciudad {

	private int ID_CIUDAD; 
	private String NOMBRE_CIUDAD; 
	private String ABREVIATURA_CIUDAD; 
	private int ID_PROVINCIA;
	private String ESTADO;
	
	public Ciudad() {
		// TODO Auto-generated constructor stub
		setID(0);
		setNombreCiudad("");
		setAbrCiudad("");
		setIdProvincia(0);
		setEstado("");
	}
	
	public Ciudad(int ID, String nombre, String abreviatura, int idProvincia, String estado){
		setID(ID);
		setNombreCiudad(nombre);
		setAbrCiudad(abreviatura);
		setIdProvincia(idProvincia);
		setEstado(estado);
	}
	
	public Ciudad(int ID, String nombre){
		setID(ID);
		setNombreCiudad(nombre);
		setAbrCiudad("");
		setIdProvincia(0);
		setEstado("");
	}
	
	public void setID(int idCiudad){
		ID_CIUDAD = idCiudad;
	}
	
	public int getID(){
		return ID_CIUDAD;
	}
	
	public void setNombreCiudad(String nombre){
		NOMBRE_CIUDAD = nombre;
	}
	
	public String getNombreCiudad(){
		return NOMBRE_CIUDAD;
	}
	
	public void setAbrCiudad(String abreviatura){
		ABREVIATURA_CIUDAD = abreviatura;
	}
	
	public String getAbrCiudad(){
		return ABREVIATURA_CIUDAD;
	}
	
	public void setIdProvincia(int idProvincia){
		ID_PROVINCIA = idProvincia;
	}
	
	public int getIdProvincia(){
		return ID_PROVINCIA;
	}
	
	public void setEstado(String estado){
		ESTADO = estado;
	}
	
	public String getEstado(){
		return ESTADO;
	}
	
	public String toString(){
		return String.format("CIUDAD[ID: %d, NOMBRE: %s, ABREVIATURA: %s, ID PROVINCIA: %d, ESTADO: %s]", getID(), getNombreCiudad(), getAbrCiudad(), getIdProvincia(), getEstado());
	}
	
}
