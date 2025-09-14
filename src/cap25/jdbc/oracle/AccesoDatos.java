package cap25.jdbc.oracle;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AccesoDatos extends Conexion {
	
	private String strSELECTALL = " SELECT ID_EMPLEADO,TX_IDENTIFICACION,TX_NOMBRES,TX_APELLIDOS,TX_DIRECCION,TX_REFDIR,TX_TELEFONO,TX_TELEFONO2,TX_EMAIL,TX_SEX,TO_CHAR(FEC_NACIMIENTO, 'DD/MM/YYYY') FEC_NACIMIENTO,ID_CIUDAD_NACIO,ID_ESTADO_CIVIL,TX_OBSERVACION,TX_OBSERVACION2,ESTADO,FEC_REGISTRO,FEC_MODIFICACION,USUARIO_REGISTRO,USUARIO_MODIFICA,ID_USUARIO FROM HR_EMPLEADO ORDER BY ID_EMPLEADO ";
	private String strSELECT = " SELECT ID_EMPLEADO,TX_IDENTIFICACION,TX_NOMBRES,TX_APELLIDOS,TX_DIRECCION,TX_REFDIR,TX_TELEFONO,TX_TELEFONO2,TX_EMAIL,TX_SEX,TO_CHAR(FEC_NACIMIENTO, 'DD/MM/YYYY') FEC_NACIMIENTO,ID_CIUDAD_NACIO,ID_ESTADO_CIVIL,TX_OBSERVACION,TX_OBSERVACION2,ESTADO,FEC_REGISTRO,FEC_MODIFICACION,USUARIO_REGISTRO,USUARIO_MODIFICA,ID_USUARIO FROM HR_EMPLEADO WHERE TX_APELLIDOS LIKE ? ORDER BY ID_EMPLEADO ";
	private String strBUSCAxID = " SELECT ID_EMPLEADO,TX_IDENTIFICACION,TX_NOMBRES,TX_APELLIDOS,TX_DIRECCION,TX_REFDIR,TX_TELEFONO,TX_TELEFONO2,TX_EMAIL,TX_SEX,TO_CHAR(FEC_NACIMIENTO, 'DD/MM/YYYY') FEC_NACIMIENTO,ID_CIUDAD_NACIO,ID_ESTADO_CIVIL,TX_OBSERVACION,TX_OBSERVACION2,ESTADO,FEC_REGISTRO,FEC_MODIFICACION,USUARIO_REGISTRO,USUARIO_MODIFICA,ID_USUARIO FROM HR_EMPLEADO WHERE ID_EMPLEADO = ? ORDER BY ID_EMPLEADO ";
	private String strINSERT = " INSERT INTO HR_EMPLEADO (ID_EMPLEADO,TX_IDENTIFICACION,TX_NOMBRES,TX_APELLIDOS,TX_DIRECCION,TX_REFDIR,TX_TELEFONO,TX_TELEFONO2,TX_EMAIL,TX_SEX,FEC_NACIMIENTO,ID_CIUDAD_NACIO,ID_ESTADO_CIVIL,TX_OBSERVACION,TX_OBSERVACION2,ESTADO,FEC_REGISTRO,USUARIO_REGISTRO,ID_USUARIO) " +
									" VALUES (HR_S_EMPLEADO.NEXTVAL,?,?,?,?,?,?,?,?,?,TO_DATE(?, 'DD/MM/YYYY'),?,?,?,?,?,SYSDATE,USER,?) ";
	private String strUPDATE = " UPDATE HR_EMPLEADO SET TX_IDENTIFICACION = ?, TX_NOMBRES = ?, TX_APELLIDOS = ?, TX_DIRECCION = ?, " +
       								" TX_REFDIR = ?, TX_TELEFONO = ?, TX_TELEFONO2 = ?, TX_EMAIL = ?, TX_SEX = ?, FEC_NACIMIENTO = TO_DATE(?, 'DD/MM/YYYY'), ID_CIUDAD_NACIO = ?, " +
       								" ID_ESTADO_CIVIL = ?, TX_OBSERVACION = ?, TX_OBSERVACION2 = ?, ESTADO = ?, FEC_MODIFICACION = SYSDATE, USUARIO_MODIFICA = USER, " +
       								" ID_USUARIO = ? WHERE ID_EMPLEADO = ? ";
		
	public AccesoDatos() throws Exception {
		// TODO Auto-generated constructor stub
		super();
	}
	
	public List <Empleado> getAllEmployees(){
		strSentencia = strSELECTALL;
		List <Empleado> resultado = null;
		
		try{
			getConexion();
			preparedStatement();
			executeQuery();
			resultado = new ArrayList <Empleado> ();
			while(rst.next()){
				resultado.add(new Empleado(
						rst.getInt("ID_EMPLEADO"),
						rst.getString("TX_IDENTIFICACION"),
						rst.getString("TX_NOMBRES"),
						rst.getString("TX_APELLIDOS"),
						rst.getString("TX_DIRECCION"),
						rst.getString("TX_REFDIR"),
						rst.getString("TX_TELEFONO"),
						rst.getString("TX_TELEFONO2"),
						rst.getString("TX_EMAIL"),
						rst.getString("TX_SEX"),
						rst.getString("FEC_NACIMIENTO"),
						rst.getInt("ID_CIUDAD_NACIO"),
						rst.getInt("ID_ESTADO_CIVIL"),
						rst.getString("TX_OBSERVACION"),
						rst.getString("TX_OBSERVACION2"),
						rst.getString("ESTADO"),
						rst.getString("FEC_REGISTRO"),
						rst.getString("FEC_MODIFICACION"),
						rst.getString("USUARIO_REGISTRO"),
						rst.getString("USUARIO_MODIFICA"),
						rst.getString("ID_USUARIO")
				));
			}
		}catch(SQLException e){
			e.printStackTrace();
		}catch(Exception e){
			e.printStackTrace();
		}finally{
			closeResultSet();
		}		
		return resultado;
	}
	
	public List <Empleado> getEmpleadoPorApellido(String apellido){
		strSentencia = strSELECT;
		List <Empleado> resultado = null;
		String parametro = "%" + apellido.toUpperCase() + "%";
		
		try{
			getConexion();
			preparedStatement();
			pstmt.setString(1, parametro);
			executeQuery();
			
			resultado = new ArrayList <Empleado> ();
			while(rst.next()){
				resultado.add(new Empleado(
						rst.getInt("ID_EMPLEADO"),
						rst.getString("TX_IDENTIFICACION"),
						rst.getString("TX_NOMBRES"),
						rst.getString("TX_APELLIDOS"),
						rst.getString("TX_DIRECCION"),
						rst.getString("TX_REFDIR"),
						rst.getString("TX_TELEFONO"),
						rst.getString("TX_TELEFONO2"),
						rst.getString("TX_EMAIL"),
						rst.getString("TX_SEX"),
						rst.getString("FEC_NACIMIENTO"),
						rst.getInt("ID_CIUDAD_NACIO"),
						rst.getInt("ID_ESTADO_CIVIL"),
						rst.getString("TX_OBSERVACION"),
						rst.getString("TX_OBSERVACION2"),
						rst.getString("ESTADO"),
						rst.getString("FEC_REGISTRO"),
						rst.getString("FEC_MODIFICACION"),
						rst.getString("USUARIO_REGISTRO"),
						rst.getString("USUARIO_MODIFICA"),
						rst.getString("ID_USUARIO")
				));
			}
		}catch(SQLException e){
			e.printStackTrace();
		}finally{
			closeResultSet();
		}			
		return resultado;
	}
	
	public List <Empleado> getEmpleadoPorID(int ID){
		strSentencia = strBUSCAxID;
		List <Empleado> resultado = null;
		
		try{
			getConexion();
			preparedStatement();
			pstmt.setInt(1, ID);
			executeQuery();
			
			resultado = new ArrayList <Empleado> ();
			while(rst.next()){
				resultado.add(new Empleado(
						rst.getInt("ID_EMPLEADO"),
						rst.getString("TX_IDENTIFICACION"),
						rst.getString("TX_NOMBRES"),
						rst.getString("TX_APELLIDOS"),
						rst.getString("TX_DIRECCION"),
						rst.getString("TX_REFDIR"),
						rst.getString("TX_TELEFONO"),
						rst.getString("TX_TELEFONO2"),
						rst.getString("TX_EMAIL"),
						rst.getString("TX_SEX"),
						rst.getString("FEC_NACIMIENTO"),
						rst.getInt("ID_CIUDAD_NACIO"),
						rst.getInt("ID_ESTADO_CIVIL"),
						rst.getString("TX_OBSERVACION"),
						rst.getString("TX_OBSERVACION2"),
						rst.getString("ESTADO"),
						rst.getString("FEC_REGISTRO"),
						rst.getString("FEC_MODIFICACION"),
						rst.getString("USUARIO_REGISTRO"),
						rst.getString("USUARIO_MODIFICA"),
						rst.getString("ID_USUARIO")
				));
			}
		}catch(SQLException e){
			e.printStackTrace();
		}finally{
			closeResultSet();
		}			
		return resultado;
	}
		
	public int agregarEmpleado(Empleado emp){
		int resultado = 0;
		strSentencia = strINSERT;
		try{
			getConexion();
			preparedStatement();
			pstmt.setString(1, emp.getIdentificacion());
			pstmt.setString(2, emp.getNombres());
			pstmt.setString(3, emp.getApellidos());
			pstmt.setString(4, emp.getDireccion());
			pstmt.setString(5, emp.getRefDireccion());
			pstmt.setString(6, emp.getTelefono());
			pstmt.setString(7, emp.getTelefono2());
			pstmt.setString(8, emp.getEmail());
			pstmt.setString(9, emp.getGenero());
			pstmt.setString(10, emp.getFecNac());
			pstmt.setInt(11, emp.getIDCiuNac());
			pstmt.setInt(12, emp.getIDEstCivil());
			pstmt.setString(13, emp.getObservacion());
			pstmt.setString(14, emp.getObservacion2());
			pstmt.setString(15, emp.getEstado());
			pstmt.setString(16, emp.getIDUsuario());
			
			resultado = pstmt.executeUpdate();
			
		}catch(SQLException e){
			e.printStackTrace();
		}
		
		return resultado;
	}
	
	public int actualizaEmpleado(Empleado emp){
		strSentencia = strUPDATE;
		int resultado = 0;
		try{			
			getConexion();
			preparedStatement();
			pstmt.setString(1, emp.getIdentificacion());
			pstmt.setString(2, emp.getNombres());
			pstmt.setString(3, emp.getApellidos());
			pstmt.setString(4, emp.getDireccion());
			pstmt.setString(5, emp.getRefDireccion());
			pstmt.setString(6, emp.getTelefono());
			pstmt.setString(7, emp.getTelefono2());
			pstmt.setString(8, emp.getEmail());
			pstmt.setString(9, emp.getGenero());
			pstmt.setString(10, emp.getFecNac());
			pstmt.setInt(11, emp.getIDCiuNac());
			pstmt.setInt(12, emp.getIDEstCivil());
			pstmt.setString(13, emp.getObservacion());
			pstmt.setString(14, emp.getObservacion2());
			pstmt.setString(15, emp.getEstado());
			pstmt.setString(16, emp.getIDUsuario());
			pstmt.setInt(17, emp.getId());
			
			resultado = pstmt.executeUpdate();
			
		}catch(SQLException e){
			e.printStackTrace();
		}
		
		return resultado;
	}
	
	public List <Ciudad> getAllCities(){
		strSentencia = "SELECT ID_CIUDAD, NOMBRE_CIUDAD, ABREVIATURA_CIUDAD, ID_PROVINCIA, ESTADO FROM HR_CIUDAD ORDER BY ID_CIUDAD";
		List <Ciudad> resultado = null;
		try{
			getConexion();
			preparedStatement();
			executeQuery();
			resultado = new ArrayList <Ciudad> ();
			while(rst.next()){
				resultado.add(new Ciudad(rst.getInt("ID_CIUDAD"), 
						rst.getString("NOMBRE_CIUDAD"),
						rst.getString("ABREVIATURA_CIUDAD"),
						rst.getInt("ID_PROVINCIA"),
						rst.getString("ESTADO")				
				));
			}
			
		}catch(SQLException e){
			e.printStackTrace();
		}finally{
			closeResultSet();
		}		
		return resultado;
	}
	
	public List<String> getEstadoCivil(){
		strSentencia = "SELECT P.ID_PARAMETRO, P.TX_DESC_LARGA " +
				" FROM GE_PARAMETROS_GENERALES P, GE_GRUPOS G " +
				" WHERE P.ID_GRUPO = G.ID_GRUPO " +
				" AND G.TX_DESC_CORTA = 'ESTCIV' " +
				" AND P.ESTADO = 'A' " +
				" AND G.ESTADO = 'A' " +
				" ORDER BY 1 ";
		List <String> resultado = null;
		try{
			getConexion();
			preparedStatement();
			executeQuery();
			resultado = new ArrayList <String> ();
			while (rst.next()){
				resultado.add(rst.getInt("ID_PARAMETRO") - 1, rst.getString("TX_DESC_LARGA"));
			}
		}catch(SQLException e){
			e.printStackTrace();
		}finally{
			closeResultSet();
		}
		return resultado;
	}
	
}

