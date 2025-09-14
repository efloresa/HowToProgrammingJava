package cap25.jdbc;

public class Persona {
	
	private int idDireccion;
	private String primerNombre;
	private String apellidoPaterno;
	private String email;
	private String numeroTelefonico;
	
	public Persona() {
		// TODO Auto-generated constructor stub
	}
	
	public Persona(int id, String nombre, String apellido, String dirEmail, String telefono){
		setIdDireccion(id);
		setPrimerNombre(nombre);
		setApellidoPaterno(apellido);
		setEmail(dirEmail);
		setNumeroTelefonico(telefono);
	}
	
	public void setIdDireccion(int id){
		idDireccion = id;
	}
	
	public int getIdDireccion(){
		return idDireccion;
	}
	
	public void setPrimerNombre(String nombre){
		primerNombre = nombre;
	}
	
	public String getPrimerNombre(){
		return primerNombre;
	}
	
	public void setApellidoPaterno(String apellido){
		apellidoPaterno = apellido;
	}
	
	public String getApellidoPaterno(){
		return apellidoPaterno;
	}
	
	public void setEmail(String dirEmail){
		email = dirEmail;
	}
	
	public String getEmail(){
		return email;
	}
	
	public void setNumeroTelefonico(String telefono){
		numeroTelefonico = telefono;
	}
	
	public String getNumeroTelefonico(){
		return numeroTelefonico;
	}
	
}
