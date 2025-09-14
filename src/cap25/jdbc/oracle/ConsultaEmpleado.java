package cap25.jdbc.oracle;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConsultaEmpleado {
	
	static final String DRIVER = "oracle.jdbc.OracleDriver";
	static final String URL = "jdbc:oracle:thin:@srvoracle.atm.com.ec:1521:ORCL";
	static final String USER = "hr";
	static final String PASSWD = "hr";
	
	static final String strSELECTALL = " SELECT ID_EMPLEADO,TX_IDENTIFICACION,TX_NOMBRES,TX_APELLIDOS,TX_DIRECCION,TX_REFDIR,TX_TELEFONO,TX_TELEFONO2,TX_EMAIL,TX_SEX,TO_CHAR(FEC_NACIMIENTO, 'DD/MM/YYYY') FEC_NACIMIENTO,ID_CIUDAD_NACIO,ID_ESTADO_CIVIL,TX_OBSERVACION,TX_OBSERVACION2,ESTADO,FEC_REGISTRO,FEC_MODIFICACION,USUARIO_REGISTRO,USUARIO_MODIFICA,ID_USUARIO FROM HR_EMPLEADO ORDER BY ID_EMPLEADO ";
	static final String strSELECT = " SELECT ID_EMPLEADO,TX_IDENTIFICACION,TX_NOMBRES,TX_APELLIDOS,TX_DIRECCION,TX_REFDIR,TX_TELEFONO,TX_TELEFONO2,TX_EMAIL,TX_SEX,TO_CHAR(FEC_NACIMIENTO, 'DD/MM/YYYY') FEC_NACIMIENTO,ID_CIUDAD_NACIO,ID_ESTADO_CIVIL,TX_OBSERVACION,TX_OBSERVACION2,ESTADO,FEC_REGISTRO,FEC_MODIFICACION,USUARIO_REGISTRO,USUARIO_MODIFICA,ID_USUARIO FROM HR_EMPLEADO WHERE TX_APELLIDOS LIKE ? ORDER BY ID_EMPLEADO ";
	static final String strBUSCAxID = " SELECT ID_EMPLEADO,TX_IDENTIFICACION,TX_NOMBRES,TX_APELLIDOS,TX_DIRECCION,TX_REFDIR,TX_TELEFONO,TX_TELEFONO2,TX_EMAIL,TX_SEX,TO_CHAR(FEC_NACIMIENTO, 'DD/MM/YYYY') FEC_NACIMIENTO,ID_CIUDAD_NACIO,ID_ESTADO_CIVIL,TX_OBSERVACION,TX_OBSERVACION2,ESTADO,FEC_REGISTRO,FEC_MODIFICACION,USUARIO_REGISTRO,USUARIO_MODIFICA,ID_USUARIO FROM HR_EMPLEADO WHERE ID_EMPLEADO = ? ORDER BY ID_EMPLEADO ";
	static final String strINSERT = " INSERT INTO HR_EMPLEADO (ID_EMPLEADO,TX_IDENTIFICACION,TX_NOMBRES,TX_APELLIDOS,TX_DIRECCION,TX_REFDIR,TX_TELEFONO,TX_TELEFONO2,TX_EMAIL,TX_SEX,FEC_NACIMIENTO,ID_CIUDAD_NACIO,ID_ESTADO_CIVIL,TX_OBSERVACION,TX_OBSERVACION2,ESTADO,FEC_REGISTRO,USUARIO_REGISTRO,ID_USUARIO) " +
									" VALUES (HR_S_EMPLEADO.NEXTVAL,?,?,?,?,?,?,?,?,?,TO_DATE(?, 'DD/MM/YYYY'),?,?,?,?,?,SYSDATE,USER,?) ";
	static final String strUPDATE = " UPDATE HR_EMPLEADO SET TX_IDENTIFICACION = ?, TX_NOMBRES = ?, TX_APELLIDOS = ?, TX_DIRECCION = ?, " +
       								" TX_REFDIR = ?, TX_TELEFONO = ?, TX_TELEFONO2 = ?, TX_EMAIL = ?, TX_SEX = ?, FEC_NACIMIENTO = TO_DATE(?, 'DD/MM/YYYY'), ID_CIUDAD_NACIO = ?, " +
       								" ID_ESTADO_CIVIL = ?, TX_OBSERVACION = ?, TX_OBSERVACION2 = ?, ESTADO = ?, FEC_MODIFICACION = SYSDATE, USUARIO_MODIFICA = USER, " +
       								" ID_USUARIO = ? WHERE ID_EMPLEADO = ? ";
	
	private Connection conn = null;
	private PreparedStatement pstm = null;
	private PreparedStatement pstm2 = null;
	private PreparedStatement pstm3 = null;
	private PreparedStatement pstm4 = null;
	private PreparedStatement pstm5 = null;
	
	public ConsultaEmpleado() {
		// TODO Auto-generated constructor stub
		try{
			DriverManager.registerDriver(new oracle.jdbc.OracleDriver());
			conn = DriverManager.getConnection(URL, USER, PASSWD);
			pstm = conn.prepareStatement(strSELECTALL);
			pstm2 = conn.prepareStatement(strSELECT);
			pstm3 = conn.prepareStatement(strINSERT);
			pstm4 = conn.prepareStatement(strUPDATE);
			pstm5 = conn.prepareStatement(strBUSCAxID);
			
		}catch(SQLException e){
			e.printStackTrace();
			System.exit(1);
		}catch(Exception e){
			e.printStackTrace();
			System.exit(1);
		}
	}
	
	public List <Empleado> getTodasLasPersonas(){
		List <Empleado> resultado = null;
		ResultSet rst = null;
		
		try{
			rst = pstm.executeQuery();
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
			try{
				rst.close();
			}catch(SQLException e){
				e.printStackTrace();
				//close();
			}
		}		
		return resultado;
	}
	
	public List <Empleado> getPersonaPorApellido(String apellido){
		List <Empleado> resultado = null;
		ResultSet rst = null;
		String parametro = "%" + apellido.toUpperCase() + "%";
		
		try{
			pstm2.setString(1, parametro);
			rst = pstm2.executeQuery();
			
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
			try{
				rst.close();
			}catch(SQLException e){
				e.printStackTrace();
				//close();
			}
		}			
		return resultado;
	}
	
	public List <Empleado> getPersonaPorID(int ID){
		List <Empleado> resultado = null;
		ResultSet rst = null;
		//String parametro = "%" + apellido.toUpperCase() + "%";
		
		try{
			pstm5.setInt(1, ID);
			rst = pstm5.executeQuery();
			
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
			try{
				rst.close();
			}catch(SQLException e){
				e.printStackTrace();
				//close();
			}
		}			
		return resultado;
	}
	
	public int agregarPersona(String pnombre, String apaterno, String email, String num){
		int resultado = 0;
		try{
			pstm3.setString(1, pnombre);
			pstm3.setString(2, apaterno);
			pstm3.setString(3, email);
			pstm3.setString(4, num);
			
			resultado = pstm3.executeUpdate();
			
		}catch(SQLException e){
			e.printStackTrace();
			//close();
		}
		
		return resultado;
	}
	
	public int agregarPersona(Empleado persona){
		int resultado = 0;
		try{
			//pstm3.setInt(1, persona.getId());
			pstm3.setString(1, persona.getIdentificacion());
			pstm3.setString(2, persona.getNombres());
			pstm3.setString(3, persona.getApellidos());
			pstm3.setString(4, persona.getDireccion());
			pstm3.setString(5, persona.getRefDireccion());
			pstm3.setString(6, persona.getTelefono());
			pstm3.setString(7, persona.getTelefono2());
			pstm3.setString(8, persona.getEmail());
			pstm3.setString(9, persona.getGenero());
			pstm3.setString(10, persona.getFecNac());
			pstm3.setInt(11, persona.getIDCiuNac());
			pstm3.setInt(12, persona.getIDEstCivil());
			pstm3.setString(13, persona.getObservacion());
			pstm3.setString(14, persona.getObservacion2());
			pstm3.setString(15, persona.getEstado());
			pstm3.setString(16, persona.getIDUsuario());
			
			resultado = pstm3.executeUpdate();
			
		}catch(SQLException e){
			e.printStackTrace();
			//close();
		}
		
		return resultado;
	}
	
	public int actualizaPersona(Empleado persona){
		int resultado = 0;
		try{			
			pstm4.setString(1, persona.getIdentificacion());
			pstm4.setString(2, persona.getNombres());
			pstm4.setString(3, persona.getApellidos());
			pstm4.setString(4, persona.getDireccion());
			pstm4.setString(5, persona.getRefDireccion());
			pstm4.setString(6, persona.getTelefono());
			pstm4.setString(7, persona.getTelefono2());
			pstm4.setString(8, persona.getEmail());
			pstm4.setString(9, persona.getGenero());
			pstm4.setString(10, persona.getFecNac());
			pstm4.setInt(11, persona.getIDCiuNac());
			pstm4.setInt(12, persona.getIDEstCivil());
			pstm4.setString(13, persona.getObservacion());
			pstm4.setString(14, persona.getObservacion2());
			pstm4.setString(15, persona.getEstado());
			pstm4.setString(16, persona.getIDUsuario());
			pstm4.setInt(17, persona.getId());
			
			resultado = pstm4.executeUpdate();
			
		}catch(SQLException e){
			e.printStackTrace();
			//close();
		}
		
		return resultado;
	}
	
	public void close(){
		try{
			if (conn != null && !conn.isClosed())
				conn.close();
		}catch(SQLException e){
			e.printStackTrace();
		}
	}
	
}

