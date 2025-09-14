package cap25.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;


public class MostrarAutores {
	
	//static final String CONTROLADOR = "com.mysql.jdbc.Driver";
	//static final String URL_BASEDATOS = "jdbc:mysql://192.168.56.102/books";
	
	static final String CONTROLADOR = "oracle.jdbc.OracleDriver";
	static final String URL_BASEDATOS = "jdbc:oracle:thin:@192.168.131.102:1521:ORCL";
	
	public MostrarAutores() {
		// TODO Auto-generated constructor stub
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Connection conexion = null;
		Statement instruccion = null;
		ResultSet conjuntoResultados = null;
		
		try{
			Class.forName(CONTROLADOR);
			conexion = DriverManager.getConnection(URL_BASEDATOS, "books", "books");
			//conexion = DriverManager.getConnection(URL_BASEDATOS, "hr", "hr");
			instruccion = conexion.createStatement();
			
			conjuntoResultados = instruccion.executeQuery("select bookId,surname,firstName,title from WEB_BOOKSTORE_BOOKS ");
			
			ResultSetMetaData metaDatos = conjuntoResultados.getMetaData();
			
			int numeroDeColumnas = metaDatos.getColumnCount();
			System.out.println("Tabla Autores de la base de datos Libros:\n" );
			
			for(int i=1; i <= numeroDeColumnas; i++)
				System.out.printf( "%-8s\t", metaDatos.getColumnName( i ) );
			System.out.println();
			
			while(conjuntoResultados.next()){
				for ( int i = 1; i <= numeroDeColumnas; i++ )
					System.out.printf( "%-8s\t", conjuntoResultados.getObject( i ) );
				System.out.println();
			}			
			
		}catch(SQLException e){
			e.printStackTrace();
		}catch(ClassNotFoundException e){
			e.printStackTrace();
		}finally{
			try{
				conjuntoResultados.close();
				instruccion.close();
				conexion.close();
			}catch(Exception e){
				e.printStackTrace();
			}
		}
		
	}
	
}
