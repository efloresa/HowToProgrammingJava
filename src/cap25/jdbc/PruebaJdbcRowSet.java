package cap25.jdbc;

import java.sql.ResultSetMetaData;
import java.sql.SQLException;

import javax.sql.rowset.JdbcRowSet;

import com.sun.rowset.JdbcRowSetImpl;

public class PruebaJdbcRowSet {
	
	static final String CONTROLADOR = "oracle.jdbc.OracleDriver"; // "com.mysql.jdbc.Driver";
	static final String URL_BASEDATOS = "jdbc:oracle:thin:@srvoracle.atm.com.ec:1521:ORCL"; // "jdbc:mysql://192.168.56.102/books";
	static final String NOMBREUSUARIO = "hr"; // "books"; 
	static final String CONTRASENIA = "hr"; // "books"; 
	
	public PruebaJdbcRowSet() {
		// TODO Auto-generated constructor stub
		try{
			Class.forName(CONTROLADOR);
			JdbcRowSet rowSet = new JdbcRowSetImpl();
			rowSet.setUrl(URL_BASEDATOS);
			rowSet.setUsername(NOMBREUSUARIO);
			rowSet.setPassword(CONTRASENIA);
			rowSet.setCommand("SELECT bookId, surname, firstName, title FROM WEB_BOOKSTORE_BOOKS");
			rowSet.execute();
			
			ResultSetMetaData metaDatos = rowSet.getMetaData();
			int numeroDeColumnas = metaDatos.getColumnCount();
			System.out.println("Tabla WEB_BOOKSTORE_BOOKS de la base de datos Books:\n" );
			
			for(int i = 1; i <= numeroDeColumnas; i++)
				System.out.printf("%-8s\t", metaDatos.getColumnName(i));
			System.out.println();
			
			while(rowSet.next()){
				for(int i = 1; i <= numeroDeColumnas; i++)
					System.out.printf( "%-8s\t", rowSet.getObject(i));
				System.out.println();
			}
			rowSet.close();
			
		}catch(SQLException e){
			e.printStackTrace();
			System.exit(1);
		}catch(ClassNotFoundException e){
			e.printStackTrace();
			System.exit(1);
		}
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		new PruebaJdbcRowSet();
	}

}
