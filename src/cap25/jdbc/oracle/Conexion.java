package cap25.jdbc.oracle;

/**
 * @author Erik
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.CallableStatement;
import java.sql.ResultSet;

class Conexion {
	
	private String user = "HR";
	private String passw = "hr";
	private String URL = "jdbc:oracle:thin:@192.168.131.102:1521:";
	private String DRIVER = "oracle.jdbc.driver.OracleDriver";
	private String DATABASE = "ORCL";
	protected String strSentencia = new String();
	protected String strSentencia1 = new String();
	protected String strSentencia2 = new String();
	protected int results = 0;
	protected Connection m_conn = null;
	protected PreparedStatement pstmt = null;
	protected CallableStatement cstmt = null;
	protected ResultSet rst = null;
	
	public Conexion() throws SQLException{
		// TODO Auto-generated constructor stub
		URL      = URL + DATABASE;			
	}

	public Conexion(String param1, String param2) throws SQLException{
		// TODO Auto-generated constructor stub
		URL      = URL + DATABASE;
		user     = param1;
		passw    = param2;
	}
	
    public Conexion(String... params) throws SQLException{
		DRIVER   = params[0];
		DATABASE = params[1];
		URL      = params[2] + DATABASE;
		user     = params[3];
		passw    = params[4];
    }
    
    private void setConexion(String driver, String url, String usuario, String clave )throws SQLException{
    	if (m_conn == null){
        	DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
            m_conn = DriverManager.getConnection(url, usuario, clave );
    	}
        m_conn.setAutoCommit(false);		
    }
    
    public Connection getConexion()throws SQLException{
    	setConexion(DRIVER, URL, user, passw);
        results = 0;
        return m_conn;
    }	
		
    public void closeConexion(){
		try{
			if (m_conn != null && !m_conn.isClosed())
				m_conn.close();
			m_conn = null;
		}catch(SQLException e){
			e.printStackTrace();
		}
    }
    
	protected PreparedStatement preparedStatement() throws SQLException{
		pstmt = m_conn.prepareStatement(strSentencia);
		return pstmt;
	}
	
	protected CallableStatement prepareCall() throws SQLException{
		cstmt = m_conn.prepareCall(strSentencia);
		return cstmt;
	}
	
	protected ResultSet executeQuery() throws SQLException{
		rst = pstmt.executeQuery();
		return rst;
	}
	
	protected int executeUpdate() throws SQLException{
		results = pstmt.executeUpdate();
		return results;
	}
	
	protected int executeCallUpdate() throws SQLException{
		results = cstmt.executeUpdate();
		return results;
	}
	
	protected void closeResultSet() {
		//if (rst!=null) 
        //rst.close();
		try{
			if (rst != null)
				rst.close();
			rst = null;
		}catch(SQLException e){
			e.printStackTrace();
		}
	}
	
	protected void closePreparedStatement() {
		//if (pstmt!=null) 
        //pstmt.close();		
		try{
			if (pstmt != null && !pstmt.isClosed())
				pstmt.close();
			pstmt = null;
		}catch(SQLException e){
			e.printStackTrace();
		}
	}
	
	protected void closeCallableStatement() {
		//if (cstmt!=null) 
        //cstmt.close();		
		try{
			if (cstmt != null && !cstmt.isClosed())
				cstmt.close();
			cstmt = null;
		}catch(SQLException e){
			e.printStackTrace();
		}
	}
	
	public void commit() {
		try{
			if (m_conn != null && !m_conn.isClosed())
				m_conn.commit();			
		}catch(SQLException e){
			e.printStackTrace();
		}
	}
	
	public void rollback() {
		try{
			if (m_conn != null && !m_conn.isClosed())
				m_conn.rollback();
		}catch(SQLException e){
			e.printStackTrace();
		}
	}
	
	public void close(){
		try{
			if (m_conn != null && !m_conn.isClosed())
				m_conn.close();
			m_conn = null;
		}catch(SQLException e){
			e.printStackTrace();
		}
	}

}
