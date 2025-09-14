package cap25.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.table.AbstractTableModel;

public class ResultSetTableModel extends AbstractTableModel {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 4048142269449537026L;
	private Connection conn;
	private Statement instruccion;
	private ResultSet conjuntoResultados;
	private ResultSetMetaData metaDatos;
	private int numeroDeFilas;
	
	private boolean conectadoABaseDatos = false;
	
	public ResultSetTableModel() {
		// TODO Auto-generated constructor stub
	}

	public ResultSetTableModel(String controlador, String url, String nombreusuario, String contrasenia, String consulta) throws SQLException, ClassNotFoundException {
		// TODO Auto-generated constructor stub
		Class.forName(controlador);
		conn = DriverManager.getConnection(url, nombreusuario, contrasenia);
		instruccion = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
		
		conectadoABaseDatos = true;
		establecerConsulta(consulta);
	}
	
	public int getColumnCount() throws IllegalStateException {
		// TODO Auto-generated method stub
		if(!conectadoABaseDatos)
			throw new IllegalStateException("No hay conexion a base de datos");
		try{
			return metaDatos.getColumnCount();
		}catch(SQLException e){
			e.printStackTrace();
		}
		return 0;
	}

	public String getColumnName(int columna) throws IllegalStateException {
		// TODO Auto-generated method stub
		if(!conectadoABaseDatos)
			throw new IllegalStateException("No hay conexion a base de datos");
		try{
			return metaDatos.getColumnName(columna);
		}catch(SQLException e){
			e.printStackTrace();
		}
		return "";
	}

	public int getRowCount() throws IllegalStateException {
		// TODO Auto-generated method stub
		if(!conectadoABaseDatos)
			throw new IllegalStateException("No hay conexion a base de datos");
	
		return numeroDeFilas;
	}

	public Object getValueAt(int fila, int columna) throws IllegalStateException {
		// TODO Auto-generated method stub
		if(!conectadoABaseDatos)
			throw new IllegalStateException("No hay conexion a base de datos");
		
		try{
			conjuntoResultados.absolute(fila + 1);
			return conjuntoResultados.getObject(columna + 1);
		}catch(SQLException e){
			e.printStackTrace();
		}
		return "";
	}
	
	public void establecerConsulta(String consulta) throws SQLException, IllegalStateException{
		if(!conectadoABaseDatos)
			throw new IllegalStateException("No hay conexion a base de datos");
		
		conjuntoResultados = instruccion.executeQuery(consulta);
		metaDatos = conjuntoResultados.getMetaData();
		conjuntoResultados.last();
		numeroDeFilas = conjuntoResultados.getRow();
		
		fireTableStructureChanged();
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	@SuppressWarnings("unchecked")
	public Class getColumnClass(int columna) throws IllegalStateException{
		if(!conectadoABaseDatos)
			throw new IllegalStateException("No hay conexion a base de datos");
		try{
			String nombreClase = metaDatos.getColumnClassName(columna + 1);
			return Class.forName(nombreClase);
		}catch(Exception e){
			e.printStackTrace();
		}
		return Object.class;
	}
	
	public void desconectarDeBaseDatos(){
		if(conectadoABaseDatos){
			try{
				conjuntoResultados.close();
				instruccion.close();
				conn.close();
			}catch(SQLException e){
				e.printStackTrace();
			}finally{
				conectadoABaseDatos = false;
			}
		}
	}
	
}
