package cap25.jdbc;

import java.awt.BorderLayout;
import java.awt.GraphicsConfiguration;
import java.awt.HeadlessException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;
import java.util.regex.PatternSyntaxException;

import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.ScrollPaneConstants;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

public class MostrarResultadosConsulta extends JFrame {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -6306825760874982531L;
	static final String CONTROLADOR = "com.mysql.jdbc.Driver";
	static final String URL_BASEDATOS = "jdbc:mysql://192.168.56.102/books";
	static final String NOMBREUSUARIO = "books";
	static final String CONTRASENIA = "books";
	
	static final String CONSULTA_PREDETERMINADA = "SELECT * FROM WEB_BOOKSTORE_BOOKS";
	
	private ResultSetTableModel modeloTabla;
	private JTextArea areaConsulta;
	
	public MostrarResultadosConsulta() throws HeadlessException {
		// TODO Auto-generated constructor stub
		super("Visualizacion de los resultados de la consulta" );
		try{
			modeloTabla = new ResultSetTableModel(CONTROLADOR, URL_BASEDATOS,NOMBREUSUARIO,CONTRASENIA, CONSULTA_PREDETERMINADA);
			
			areaConsulta = new JTextArea(CONSULTA_PREDETERMINADA, 3, 100);
			areaConsulta.setWrapStyleWord(true);
			areaConsulta.setLineWrap(true);
			
			JScrollPane scrollPane = new JScrollPane(areaConsulta, ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED, ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
			
			JButton botonEnviar = new JButton("Enviar Consulta");
			
			Box boxNorte = Box.createHorizontalBox();
			boxNorte.add(scrollPane);
			boxNorte.add(botonEnviar);
			
			JTable tablaResultados = new JTable(modeloTabla);
			
			JLabel etiquetaFiltro = new JLabel("Filtro:");			
			final JTextField textoFiltro = new JTextField();
			
			JButton botonFiltro = new JButton("Aplicar filtro");
			
			Box boxSur = Box.createHorizontalBox();
			boxSur.add(etiquetaFiltro);
			boxSur.add(textoFiltro);
			boxSur.add(botonFiltro);
			
			add(boxNorte, BorderLayout.NORTH);
			add(new JScrollPane(tablaResultados), BorderLayout.CENTER);
			add(boxSur, BorderLayout.SOUTH);
			
			botonEnviar.addActionListener(new ActionListener(){
				public void actionPerformed(ActionEvent evento){
					try{
						modeloTabla.establecerConsulta(areaConsulta.getText());
					}catch(SQLException e){
						JOptionPane.showMessageDialog(null, e.getMessage(), "Error en base de datos", JOptionPane.ERROR_MESSAGE);
						try{
							modeloTabla.establecerConsulta(CONSULTA_PREDETERMINADA);
							areaConsulta.setText(CONSULTA_PREDETERMINADA);
						}catch(SQLException e1){
							JOptionPane.showMessageDialog(null, e1.getMessage(), "Error en base de datos", JOptionPane.ERROR_MESSAGE);
							modeloTabla.desconectarDeBaseDatos();
							System.exit(1);
						}
					}
				}
			});
			
			final TableRowSorter <TableModel> sorter = new TableRowSorter <TableModel> (modeloTabla);
			tablaResultados.setRowSorter(sorter);
			setSize(500, 250);
			setVisible(true);
			
			botonFiltro.addActionListener(new ActionListener(){
				public void actionPerformed(ActionEvent e){
					String texto = textoFiltro.getText();
					if(texto.length() == 0)
						sorter.setRowFilter(null);
					else{
						try{
							sorter.setRowFilter(RowFilter.regexFilter(texto));
						}catch(PatternSyntaxException e1){
							JOptionPane.showMessageDialog(null, "Patron de exp reg incorrecto", "Patron de exp reg incorrecto", JOptionPane.ERROR_MESSAGE);
						}
					}
				}
			});
			
		}catch(ClassNotFoundException e){
			JOptionPane.showMessageDialog(null, "No se encontro controlador de base de datos", "No se encontro el controlador", JOptionPane.ERROR_MESSAGE);
			System.exit(NORMAL);
		}catch(SQLException e){
			JOptionPane.showMessageDialog(null, e.getMessage(), "Error en base de datos", JOptionPane.ERROR_MESSAGE);
			modeloTabla.desconectarDeBaseDatos();
			System.exit(NORMAL);			
		}
		
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		
		addWindowListener(new WindowAdapter(){
			public void windowClosed(WindowEvent evento){
				modeloTabla.desconectarDeBaseDatos();
				System.exit(NORMAL);
			}
		});
		
	}

	public MostrarResultadosConsulta(GraphicsConfiguration gc) {
		super(gc);
		// TODO Auto-generated constructor stub
	}

	public MostrarResultadosConsulta(String title) throws HeadlessException {
		super(title);
		// TODO Auto-generated constructor stub
	}

	public MostrarResultadosConsulta(String title, GraphicsConfiguration gc) {
		super(title, gc);
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new MostrarResultadosConsulta();
	}

}
