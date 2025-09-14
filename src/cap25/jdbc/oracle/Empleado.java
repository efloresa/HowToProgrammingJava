
package cap25.jdbc.oracle;

public class Empleado {	
	
	private int idDireccion;
	private String primerNombre;
	private String apellidoPaterno;
	private String email;
	private String numeroTelefonico;

	private int ID_EMPLEADO;
	private String TX_IDENTIFICACION;
	private String TX_NOMBRES;
	private String TX_APELLIDOS;
	private String TX_DIRECCION;
	private String TX_REFDIR;
	private String TX_TELEFONO;
	private String TX_TELEFONO2;
	private String TX_EMAIL;
	private String TX_SEX;
	private String FEC_NACIMIENTO;
	private int ID_CIUDAD_NACIO;
	private int ID_ESTADO_CIVIL;
	private String TX_OBSERVACION;
	private String TX_OBSERVACION2;
	private String ESTADO;
	private String FEC_REGISTRO;
	private String FEC_MODIFICACION;
	private String USUARIO_REGISTRO;
	private String USUARIO_MODIFICA;
	private String ID_USUARIO;
	
	public Empleado() {
		// TODO Auto-generated constructor stub
		setId(0);
		setIdentificacion("");
		setNombres("");
		setApellidos("");
		setDireccion("");
		setRefDireccion("");
		setTelefono("");
		setTelefono2("");
		setEmail("");
		setGenero("");
		setFecNac("");
		setIDCiuNac(0);
		setIDEstCivil(0);
		setObservacion("");
		setObservacion2("");
		setEstado("");
		setFecReg("");
		setFecMod("");
		setUsrReg("");
		setUsrMod("");
		setIDUsuario("");
	}
	
	public Empleado(int id, String nombre, String apellido, String dirEmail, String telefono){
		setIdDireccion(id);
		setPrimerNombre(nombre);
		setApellidoPaterno(apellido);
		setDirEmail(dirEmail);
		setNumeroTelefonico(telefono);
	}
	
	public Empleado(int id, int idCiudadNacio, int idEstadoCivil, String... params ){
		setId(id);
		setIdentificacion(params[0]);
		setNombres(params[1]);
		setApellidos(params[2]);
		setDireccion(params[3]);
		setRefDireccion(params[4]);
		setTelefono(params[5]);
		setTelefono2(params[6]);
		setEmail(params[7]);
		setGenero(params[8]);
		setFecNac(params[9]);
		setIDCiuNac(idCiudadNacio);
		setIDEstCivil(idEstadoCivil);
		setObservacion(params[10]);
		setObservacion2(params[11]);
		setEstado(params[12]);
		setFecReg(params[13]);
		setFecMod(params[14]);
		setUsrReg(params[15]);
		setUsrMod(params[16]);
		setIDUsuario(params[17]);
	}
	
	public Empleado(int id, String identificacion, String nombres, String apellidos, String direccion, String refDireccion, String telefono, String telefono2, String email, String genero, String fecNac, int idCiudadNacio, int idEstadoCivil, String observacion, String observacion2, String estado, String fecReg, String fecMod, String usrReg, String usrMod, String idUsr ){
		setId(id);
		setIdentificacion(identificacion);
		setNombres(nombres);
		setApellidos(apellidos);
		setDireccion(direccion);
		setRefDireccion(refDireccion);
		setTelefono(telefono);
		setTelefono2(telefono2);
		setEmail(email);
		setGenero(genero);
		setFecNac(fecNac);
		setIDCiuNac(idCiudadNacio);
		setIDEstCivil(idEstadoCivil);
		setObservacion(observacion);
		setObservacion2(observacion2);
		setEstado(estado);
		setFecReg(fecReg);
		setFecMod(fecMod);
		setUsrReg(usrReg);
		setUsrMod(usrMod);
		setIDUsuario(idUsr);
	}

	/*******************************************************************/	
	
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
	
	public void setDirEmail(String dirEmail){
		email = dirEmail;
	}
	
	public String getDirEmail(){
		return email;
	}
	
	public void setNumeroTelefonico(String telefono){
		numeroTelefonico = telefono;
	}
	
	public String getNumeroTelefonico(){
		return numeroTelefonico;
	}
	
	/*******************************************************************/
	
	public void setId(int id){
		ID_EMPLEADO = id;
	}
	
	public int getId(){
		return ID_EMPLEADO;
	}
	
	public void setIdentificacion(String identificacion){
		TX_IDENTIFICACION = identificacion;
	}
	
	public String getIdentificacion(){
		return TX_IDENTIFICACION;
	}
	
	public void setNombres(String nombres){
		TX_NOMBRES = nombres;
	}
	
	public String getNombres(){
		return TX_NOMBRES;
	}
	
	public void setApellidos(String apellidos){
		TX_APELLIDOS = apellidos;
	}
	
	public String getApellidos(){
		return TX_APELLIDOS;
	}
	
	public void setDireccion(String direccion){
		TX_DIRECCION = direccion;
	}
	
	public String getDireccion(){
		return TX_DIRECCION;
	}
	
	public void setRefDireccion(String refDireccion){
		TX_REFDIR = refDireccion;
	}
	
	public String getRefDireccion(){
		return TX_REFDIR;
	}
	
	public void setTelefono(String telefono){
		TX_TELEFONO = telefono;
	}
	
	public String getTelefono(){
		return TX_TELEFONO;
	}
	
	public void setTelefono2(String telefono2){
		TX_TELEFONO2 = telefono2;
	}
	
	public String getTelefono2(){
		return TX_TELEFONO2;
	}
	
	public void setEmail(String email){
		TX_EMAIL = email;
	}
	
	public String getEmail(){
		return TX_EMAIL;
	}
	
	public void setGenero(String genero){
		TX_SEX = genero;
	}
	
	public String getGenero(){
		return TX_SEX;
	}
	
	public void setFecNac(String fechaNacimiento){
		FEC_NACIMIENTO = fechaNacimiento;
	}
	
	public String getFecNac(){
		return FEC_NACIMIENTO;
	}
	
	public void setIDCiuNac(int ciudadNacimiento){
		ID_CIUDAD_NACIO = ciudadNacimiento;
	}
	
	public int getIDCiuNac(){
		return ID_CIUDAD_NACIO;
	}
	
	public void setIDEstCivil(int estadoCivil){
		ID_ESTADO_CIVIL = estadoCivil;
	}
	
	public int getIDEstCivil(){
		return ID_ESTADO_CIVIL;
	}
	
	public void setObservacion(String observacion){
		TX_OBSERVACION = observacion;
	}
	
	public String getObservacion(){
		return TX_OBSERVACION;
	}
	
	public void setObservacion2(String observacion2){
		TX_OBSERVACION2 = observacion2;
	}
	
	public String getObservacion2(){
		return TX_OBSERVACION2;
	}
	
	public void setEstado(String estado){
		ESTADO = estado;
	}
	
	public String getEstado(){
		return ESTADO;
	}
	
	public void setFecReg(String fechaRegistro){
		FEC_REGISTRO = fechaRegistro;
	}
	
	public String getFecReg(){
		return FEC_REGISTRO;
	}
	
	public void setFecMod(String fechaModificacion){
		FEC_MODIFICACION = fechaModificacion;
	}
	
	public String getFecMod(){
		return FEC_MODIFICACION;
	}
	
	public void setUsrReg(String idUsuarioRegistro){
		USUARIO_REGISTRO = idUsuarioRegistro;
	}
	
	public String getUsrReg(){
		return USUARIO_REGISTRO;
	}
	
	public void setUsrMod(String idUsuarioModificacion){
		USUARIO_MODIFICA = idUsuarioModificacion;
	}
	
	public String getUsrMod(){
		return USUARIO_MODIFICA;
	}
	
	public void setIDUsuario(String idUsuario){
		ID_USUARIO = idUsuario;
	}
	
	public String getIDUsuario(){
		return ID_USUARIO;
	}
	
	public String toString(){
		return String.format(" Empleado[ID: %d, IDENTIFICACION: %s, NOMBRES: %s, APELLIDOS: %s, DIRECCION: %s, REF. DIRECCION: %s, " +
							 " TELEFONO: %s, TELEFONO2: %s, EMAIL: %s, SEXO: %s, FECHA NAC.: %s, ID.CIUDAD NAC: %d, ID. EST. CIVIL: %d, " +
							 " OBSERVACION: %s, OBSERVACION2: %s, ESTADO: %s, FECHA REG.: %s, FECHA MOD.: %s, USR. REG.: %s, USR. MOD.: %s, " +
							 " ID USUARIO: %s ]", 
							getId(), getIdentificacion(), getNombres(), getApellidos(), getDireccion(),
							getRefDireccion(), getTelefono(), getTelefono2(), getEmail(), getGenero(), 
							getFecNac(), getIDCiuNac(), getIDEstCivil(), getObservacion(), getObservacion2(), 
							getEstado(), getFecReg(), getFecMod(), getUsrReg(), getUsrMod(), 
							getIDUsuario() );
	}
	
}
