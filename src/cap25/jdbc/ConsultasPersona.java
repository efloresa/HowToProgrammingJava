package cap25.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConsultasPersona {
	static final String DRIVER = "oracle.jdbc.driver.OracleDriver"; //"com.mysql.jdbc.Driver";
	static final String URL = "jdbc:oracle:thin:@10.9.3.56:1521/ATMPROD"; //"jdbc:oracle:thin:@192.168.131.102:1521:ORCL"; //"jdbc:mysql://192.168.56.102/books";
	static final String USER = "EFLORES"; //"books";
	static final String PASSWD = "EFLORES"; //"books";
	
	private Connection conn = null;
	private PreparedStatement seleccionarTodasLasPersonas = null;
	private PreparedStatement seleccionarPersonasPorApellidos = null;
	private PreparedStatement insertarNuevaPersona = null;
	
	public ConsultasPersona() {
		// TODO Auto-generated constructor stub
		try{
			//DriverManager.registerDriver(new com.mysql.jdbc.Driver());
			DriverManager.registerDriver(new oracle.jdbc.OracleDriver());
			conn = DriverManager.getConnection(URL, USER, PASSWD);
			seleccionarTodasLasPersonas = conn.prepareStatement("SELECT * FROM DIRECTION");
			seleccionarPersonasPorApellidos = conn.prepareStatement("SELECT * FROM DIRECTION WHERE APELLIDOPATERNO = ?");
			insertarNuevaPersona = conn.prepareStatement("INSERT INTO DIRECTION (PRIMERNOMBRE, APELLIDOPATERNO, EMAIL, NUMEROTELEFONICO) VALUES (?,?,?,?)");
		}catch(SQLException e){
			e.printStackTrace();
			System.exit(1);
		}
	}
	
	public List <Persona> getTodasLasPersonas(){
		List <Persona> resultado = null;
		ResultSet conjuntoResultados = null;
		
		try{
			conjuntoResultados = seleccionarTodasLasPersonas.executeQuery();
			resultado = new ArrayList <Persona> ();
			while(conjuntoResultados.next()){
				resultado.add(new Persona(
						conjuntoResultados.getInt("idDireccion"),
						conjuntoResultados.getString("primerNombre"),
						conjuntoResultados.getString("apellidoPaterno"),
						conjuntoResultados.getString("email"),
						conjuntoResultados.getString("numeroTelefonico")
				));
			}
		}catch(SQLException e){
			e.printStackTrace();
		}finally{
			try{
				conjuntoResultados.close();
			}catch(SQLException e){
				e.printStackTrace();
				close();
			}
		}		
		return resultado;
	}
	
	public List <Persona> getPersonasPorApellido(String nombre){
		List <Persona> resultado = null;
		ResultSet conjuntoResultados = null;
		
		try{
			seleccionarPersonasPorApellidos.setString(1, nombre);
			conjuntoResultados = seleccionarPersonasPorApellidos.executeQuery();
			
			resultado = new ArrayList <Persona> ();
			while(conjuntoResultados.next()){
				resultado.add(new Persona(
						conjuntoResultados.getInt("idDireccion"),
						conjuntoResultados.getString("primerNombre"),
						conjuntoResultados.getString("apellidoPaterno"),
						conjuntoResultados.getString("email"),
						conjuntoResultados.getString("numeroTelefonico")
				));
			}
		}catch(SQLException e){
			e.printStackTrace();
		}finally{
			try{
				conjuntoResultados.close();
			}catch(SQLException e){
				e.printStackTrace();
				close();
			}
		}			
		return resultado;
	}
	
	public int agregarPersona(String pnombre, String apaterno, String email, String num){
		int resultado = 0;
		try{
			insertarNuevaPersona.setString(1, pnombre);
			insertarNuevaPersona.setString(2, apaterno);
			insertarNuevaPersona.setString(3, email);
			insertarNuevaPersona.setString(4, num);
			
			resultado = insertarNuevaPersona.executeUpdate();
			
		}catch(SQLException e){
			e.printStackTrace();
			close();
		}
		
		return resultado;
	}
	
	public void close(){
		try{
			conn.close();
		}catch(SQLException e){
			e.printStackTrace();
		}
	}
	
}
