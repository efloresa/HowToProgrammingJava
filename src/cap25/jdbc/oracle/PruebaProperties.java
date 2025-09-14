package cap25.jdbc.oracle;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Set;

public class PruebaProperties {
	
	public Properties tabla;
	
	public PruebaProperties() {
		// TODO Auto-generated constructor stub
		tabla = new Properties();
		
		tabla.setProperty("DRIVER", "oracle.jdbc.OracleDriver");
		tabla.setProperty("URL", "jdbc:oracle:thin:@srvoracle.atm.com.ec:1521:ORCL");
		tabla.setProperty("USER", "hr");
		tabla.setProperty("PASSWD", "hr");
		
		System.out.println( "Despues de establecer propiedades" );
		//listarPropiedades();
		
		//tabla.setProperty( "color", "rojo" );
		//System.out.println( "Despues de reemplazar propiedades" );
		//listarPropiedades();
		
		guardarPropiedades();
		
		tabla.clear();
		//System.out.println( "Despues de borrar propiedades" );
		//listarPropiedades();
		
		cargarPropiedades();
		//Object valor = tabla.getProperty( "color" );
		
		//if ( valor != null )
			//System.out.printf( "El valor de la propiedad color es %s\n", valor );
		//else 
			//System.out.println( "La propiedad color no está en la tabla" );		
	}
	
	public void guardarPropiedades(){
		try{
			FileOutputStream salida = new FileOutputStream("props.dat");
			tabla.store(salida, "Propiedades de ejemplo");
			salida.close();
			System.out.println("Despues de guardar las propiedades" );
			//listarPropiedades();
		}catch (IOException e){
			e.printStackTrace();
		}
	}
	
	public void cargarPropiedades(){
		try{
			FileInputStream entrada = new FileInputStream("props.dat");
			tabla.load(entrada);
			entrada.close();
			System.out.println("Después de cargar las propiedades" );
			listarPropiedades();
		}catch(IOException e){
			e.printStackTrace();
		}
	}
	
	public void listarPropiedades(){
		Set <Object> claves = tabla.keySet();
		for(Object clave : claves)
			System.out.printf("%s\t%s\n", clave, tabla.getProperty((String) clave));
		System.out.println();
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new PruebaProperties();
	}

}

