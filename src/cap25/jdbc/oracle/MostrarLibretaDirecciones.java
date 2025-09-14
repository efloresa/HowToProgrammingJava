package cap25.jdbc.oracle;

import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.net.URL;
import java.text.ParseException;
import java.util.List;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.text.MaskFormatter;

public class MostrarLibretaDirecciones extends JFrame {
	private Empleado employee;
	//private ConsultaEmpleado consultarData;
	private AccesoDatos consultarData;
	private List <Empleado> listEmployee;
	
	private List <Ciudad> listCities;
	
	private List <String> listEstCivil;
	
	private int numeroDeEntradas = 0;
	private int indiceEntradaActual;
		
	private JLabel lblID;
	private JTextField txtID;
	private JLabel lblIdentificacion;
	private JTextField txtIdentificacion;
	private JLabel lblApellidos;
	private JTextField txtApellidos;
	private JLabel lblNombres;
	private JTextField txtNombres;
	private JLabel lblDireccion;
	private JTextField txtDireccion;
	private JLabel lblRefDireccion;
	private JTextField txtRefDireccion;
	private JLabel lblTelefono;
	private JTextField txtTelefono;
	private JLabel lblTelefono2;
	private JTextField txtTelefono2;
	private JLabel lblEmail;
	private JTextField txtEmail;
	private JLabel lblGenero;
	//private JTextField txtGenero;
	private JLabel lblFecNac;
	//private JTextField txtFecNac;
	private JLabel lblCiudad;
	//private JTextField txtCiudad;
	private JLabel lblEstCiv;
	//private JTextField txtEstCiv;
	private JLabel lblObservacion;
	private JTextField txtObservacion;
	private JLabel lblObservacion2;
	private JTextField txtObservacion2;
	private JLabel lblEstado;
	//private JTextField txtEstado;
	private JLabel lblIdUsuario;
	private JTextField txtIdUsuario;
	
	private JLabel lblConsultar;
	private JTextField txtConsultar;
	
	private JPanel panelConsulta;
	private JPanel panelNavegar;
	private JPanel panelMostrar;
	private JPanel panelBotones;
	
	private JTextField txtIndice;
	private JTextField txtCantMaxReg;
	private JLabel lblDe;
	
	private JButton btnAnterior;
	private JButton btnSiguiente;
	private JButton btnExplorar;
	private JButton btnConsultar;
	private JButton btnInsertar;
	private JButton btnGrabar;
	private JButton btnCancelar;
	private JButton btnModificar;
	
	private MaskFormatter formato; 
	private JFormattedTextField txtFecNac;
	
	private JComboBox txtGenero;
	private JComboBox txtCiudad;
	private JComboBox txtEstCiv;
	private JComboBox txtEstado;
	
	private char chrModo = 'c';
	private static String strTitulo = "Libreta de direcciones";
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -3020891475057833186L;
	private static final String currentPattern = "dd/MM/yyyy";

	public MostrarLibretaDirecciones() {
		// TODO Auto-generated constructor stub
		super( strTitulo );
		
		// establece la conexión a la base de datos y las instrucciones PreparedStatement
		try {
			//consultarData = new ConsultaEmpleado();
			consultarData = new AccesoDatos();			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.exit(NORMAL);
		}
		
		panelNavegar = new JPanel();
		panelConsulta = new JPanel();
		panelMostrar = new JPanel();
		panelBotones = new JPanel();
		
		txtIndice = new JTextField(2);
		txtIndice.setHorizontalAlignment(JTextField.CENTER);
		
		lblDe = new JLabel();
		txtCantMaxReg = new JTextField(2);		
		
		lblID = new JLabel();
		txtID = new JTextField(15);
		txtID.setEditable(false);
		txtID.setDocument(new UpperCasePlainDocument());
		
		lblIdentificacion = new JLabel();
		txtIdentificacion = new JTextField(15);
		txtIdentificacion.setDocument(new UpperCasePlainDocument());
		
		lblNombres = new JLabel();
		txtNombres = new JTextField(15);
		txtNombres.setDocument(new UpperCasePlainDocument());
		
		lblApellidos = new JLabel();
		txtApellidos = new JTextField(15);
		txtApellidos.setDocument(new UpperCasePlainDocument());
		
		lblDireccion = new JLabel();
		txtDireccion = new JTextField(15);
		txtDireccion.setDocument(new UpperCasePlainDocument());
		
		lblRefDireccion = new JLabel();
		txtRefDireccion = new JTextField(15);
		txtRefDireccion.setDocument(new UpperCasePlainDocument());
		
		lblTelefono = new JLabel();
		txtTelefono = new JTextField(15);
		txtTelefono.setDocument(new UpperCasePlainDocument());
		
		lblTelefono2 = new JLabel();
		txtTelefono2 = new JTextField(15);		
		txtTelefono2.setDocument(new UpperCasePlainDocument());
		
		lblEmail = new JLabel();
		txtEmail = new JTextField(15);
		txtEmail.setDocument(new UpperCasePlainDocument());
		
		lblGenero = new JLabel();
		txtGenero = new JComboBox();
		txtGenero.setModel(new DefaultComboBoxModel(new String[] {"MASCULINO", "FEMENINO"}));
		
		lblFecNac = new JLabel();
		//txtFecNac = new JTextField(15);		
		try{
			formato = new MaskFormatter("##/##/####");			
		}catch(ParseException e){
			e.printStackTrace(); 
		}

		formato.setPlaceholderCharacter('-');			
		txtFecNac = new JFormattedTextField(formato); 
		txtFecNac.setColumns(15);

		lblCiudad = new JLabel();
		txtCiudad = new JComboBox();		
		txtCiudad.setModel(createModelCities());
		
		lblEstCiv = new JLabel();
		txtEstCiv = new JComboBox();		
		txtEstCiv.setModel(createModelEstCivil());
		
		lblObservacion = new JLabel();
		txtObservacion = new JTextField(15);
		txtObservacion.setDocument(new UpperCasePlainDocument());
		
		lblObservacion2 = new JLabel();
		txtObservacion2 = new JTextField(15);
		txtObservacion2.setDocument(new UpperCasePlainDocument());
		
		lblEstado = new JLabel();
		txtEstado = new JComboBox();
		txtEstado.setModel(new DefaultComboBoxModel(new String[] {"ACTIVO", "INACTIVO"}));
		
		lblIdUsuario = new JLabel();
		txtIdUsuario = new JTextField(15);
		txtIdUsuario.setDocument(new UpperCasePlainDocument());
		
		lblConsultar = new JLabel();
		txtConsultar = new JTextField(15);
		txtConsultar.setDocument(new UpperCasePlainDocument());
		
		btnAnterior = new JButton();
		btnAnterior.setIcon(new ImageIcon("resources/images/anterior.gif"));
		btnAnterior.setToolTipText("Anterior");
		btnAnterior.setText( "Anterior" );
		btnAnterior.setEnabled(false);
		
		btnSiguiente = new JButton();
		btnSiguiente.setIcon(new ImageIcon("resources/images/siguiente.gif"));
		btnSiguiente.setToolTipText("Siguiente");
		
		btnConsultar = new JButton();
		btnConsultar.setIcon(new ImageIcon("resources/images/consultar.gif"));
		btnConsultar.setToolTipText("Buscar");
		
		btnExplorar = new JButton();
		btnExplorar.setIcon(new ImageIcon("resources/images/buscar.gif"));
		btnExplorar.setToolTipText("Explorar Todo");
		
		btnInsertar = new JButton();	
		btnInsertar.setIcon(new ImageIcon("resources/images/nuevo.gif"));
		btnInsertar.setToolTipText("Insertar");
		
		btnGrabar = new JButton();
		btnGrabar.setIcon(new ImageIcon("resources/images/guardar.gif"));
		btnGrabar.setToolTipText("Grabar");
		btnGrabar.setEnabled(false);
		
		btnModificar = new JButton();
		btnModificar.setIcon(new ImageIcon("resources/images/modificar.gif"));
		btnModificar.setToolTipText("Modificar");
		btnModificar.setEnabled(false);
		
		btnCancelar = new JButton();
		btnCancelar.setIcon(new ImageIcon("resources/images/cancelar.gif"));
		//btnCancelar.setIcon(createImageIcon("/resources/images/cancelar.gif"));
		btnCancelar.setToolTipText("Cancelar");
		btnCancelar.setEnabled(false);			
		
		setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10 ) );
						
		panelMostrar.setLayout(new GridLayout(17, 2, 4, 4));
		
		lblID.setText("ID EMPLEADO :");
		panelMostrar.add(lblID);
		panelMostrar.add(txtID);
		
		lblIdentificacion.setText("IDENTIFICACION :");
		panelMostrar.add(lblIdentificacion);
		panelMostrar.add(txtIdentificacion);
		
		lblNombres.setText("NOMBRES :");
		panelMostrar.add(lblNombres);
		panelMostrar.add(txtNombres);
		
		lblApellidos.setText("APELLIDOS :");
		panelMostrar.add(lblApellidos);
		panelMostrar.add(txtApellidos);
		
		lblDireccion.setText("DIRECCION :");
		panelMostrar.add(lblDireccion);
		panelMostrar.add(txtDireccion);
		
		lblRefDireccion.setText("REF. DIRECCION :");
		panelMostrar.add(lblRefDireccion);
		panelMostrar.add(txtRefDireccion);
		
		lblTelefono.setText("TELEFONO :");
		panelMostrar.add(lblTelefono);
		panelMostrar.add(txtTelefono);
		
		lblTelefono2.setText("TELEFONO2 :");
		panelMostrar.add(lblTelefono2);
		panelMostrar.add(txtTelefono2);
		
		lblEmail.setText("EMAIL :");
		panelMostrar.add(lblEmail);
		panelMostrar.add(txtEmail);
		
		lblGenero.setText("SEXO :");
		panelMostrar.add(lblGenero);
		panelMostrar.add(txtGenero);
		
		lblFecNac.setText("FEC. NAC. :");
		panelMostrar.add(lblFecNac);
		panelMostrar.add(txtFecNac);
		
		lblCiudad.setText("CIU. NAC. :");
		panelMostrar.add(lblCiudad);
		panelMostrar.add(txtCiudad);
		
		lblEstCiv.setText("EST. CIV. :");
		panelMostrar.add(lblEstCiv);
		panelMostrar.add(txtEstCiv);
		
		lblObservacion.setText("OBSERVACION :");
		panelMostrar.add(lblObservacion);
		panelMostrar.add(txtObservacion);
		
		lblObservacion2.setText("OBSERVACION2 :");
		panelMostrar.add(lblObservacion2);
		panelMostrar.add(txtObservacion2);
		
		lblEstado.setText("ESTADO :");
		panelMostrar.add(lblEstado);
		panelMostrar.add(txtEstado);
				
		lblIdUsuario.setText("ID USUARIO :");
		panelMostrar.add(lblIdUsuario);
		panelMostrar.add(txtIdUsuario);
		
		add(panelMostrar);
		
		panelConsulta.setLayout(new BoxLayout(panelConsulta, BoxLayout.X_AXIS));		
		panelConsulta.setBorder(BorderFactory.createTitledBorder("Buscar por apellidos"));		
		lblConsultar.setText("Apellidos:" );
		panelConsulta.add(Box.createHorizontalStrut(5));
		panelConsulta.add(lblConsultar);
		panelConsulta.add(Box.createHorizontalStrut(10));
		panelConsulta.add(txtConsultar);
		panelConsulta.add(Box.createHorizontalStrut(10));
		
		//btnConsultar.setText("Buscar");
		btnConsultar.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				btnConsultarActionPerformed(evt);
			} // fin del método actionPerformed
		});  // fin de la clase interna anónima   // fin de la llamada a addActionListener		
		
		panelConsulta.add(btnConsultar);
		panelConsulta.add(Box.createHorizontalStrut(5));
		add(panelConsulta);		
		
		panelBotones.setLayout(new BoxLayout(panelBotones, BoxLayout.X_AXIS));
		
		//btnExplorar.setText("Explorar Todo");
		btnExplorar.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				btnExplorarActionPerformed(evt);
			} // fin del método actionPerformed
		});  // fin de la clase interna anónima   // fin de la llamada a addActionListener		
		
		panelBotones.add(btnExplorar);
		
		btnModificar.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				btnModificarActionPerformed(evt);
			} // fin del método actionPerformed
		});  // fin de la clase interna anónima   // fin de la llamada a addActionListener		
		
		panelBotones.add(btnModificar);
		
		btnInsertar.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				btnInsertarActionPerformed(evt);
			} // fin del método actionPerformed
		});  // fin de la clase interna anónima  // fin de la llamada a addActionListener		
		
		panelBotones.add(btnInsertar);
		
		btnGrabar.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				btnGrabarActionPerformed(evt);
			} // fin del método actionPerformed
		});  // fin de la clase interna anónima  // fin de la llamada a addActionListener
		
		panelBotones.add(btnGrabar);
		
		btnCancelar.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				btnCancelarActionPerformed(evt);
			} // fin del método actionPerformed
		});  // fin de la clase interna anónima  // fin de la llamada a addActionListener
		
		panelBotones.add(btnCancelar);
		
		add(panelBotones);
		
		panelNavegar.setLayout(new BoxLayout( panelNavegar, BoxLayout.X_AXIS ) );
		
		btnAnterior.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt ){
				btnAnteriorActionPerformed( evt );
			} // fin del método actionPerformed
		}); // fin de la clase interna anónima // fin de la llamada a addActionListener
		 
		panelNavegar.add(btnAnterior);
		panelNavegar.add(Box.createHorizontalStrut(10));
		
		txtIndice.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				txtIndiceActionPerformed(evt);
			} // fin del método actionPerformed
		}); // fin de la clase interna anónima  // fin de la llamada a addActionListener
		 		
		panelNavegar.add(txtIndice);
		panelNavegar.add(Box.createHorizontalStrut(10));
		
		lblDe.setText("de");
		panelNavegar.add(lblDe);
		panelNavegar.add(Box.createHorizontalStrut(10));
		
		txtCantMaxReg.setHorizontalAlignment(JTextField.CENTER);
		txtCantMaxReg.setEditable(false);
		panelNavegar.add(txtCantMaxReg);
		panelNavegar.add(Box.createHorizontalStrut(10));
		
		btnSiguiente.setText("Siguiente");
		btnSiguiente.setEnabled(false);
		btnSiguiente.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				botonSiguienteActionPerformed(evt);
			} // fin del método actionPerformed
		}); // fin de la clase interna anónima  // fin de la llamada a addActionListener
				
		panelNavegar.add(btnSiguiente);		
		
		add(panelNavegar);
		
		addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent evt){
				consultarData.close(); // cierra la conexión a la base de datos
				System.exit(0);
			} // fin del método windowClosing
		}); // fin de la clase interna anónima  // fin de la llamada a addWindowListener
		
		setSize(425, 700);
		setResizable(false);
		setVisible(true);		
	}
	
	// maneja la llamada cuando se hace clic en btnAnterior
	private void btnAnteriorActionPerformed(ActionEvent evt){
		indiceEntradaActual--;
	
		if(indiceEntradaActual < 0)
			indiceEntradaActual = numeroDeEntradas - 1;
		
		txtIndice.setText( "" + ( indiceEntradaActual + 1 ) );
		txtIndiceActionPerformed(evt);
	} // fin del método botonAnteriorActionPerformed
	
	// maneja la llamada cuando se hace clic en btnSiguiente
	private void botonSiguienteActionPerformed(ActionEvent evt){ 
		indiceEntradaActual++;
		if ( indiceEntradaActual >= numeroDeEntradas )
			indiceEntradaActual = 0;
		
		txtIndice.setText( "" + (indiceEntradaActual + 1 ) );
		txtIndiceActionPerformed(evt);		
	} // fin del método botonSiguienteActionPerformed	
	
	// maneja la llamada cuando se hace clic en btnConsultar
	private void btnConsultarActionPerformed(ActionEvent evt){
		String strCriterio = txtConsultar.getText();
		chrModo = 'c';
		clearTexts();
		manageButtons();
		
		listEmployee = consultarData.getEmpleadoPorApellido(strCriterio);
		numeroDeEntradas = listEmployee.size();
		
		if(numeroDeEntradas != 0 ){
			indiceEntradaActual = 0;
			employee = listEmployee.get( indiceEntradaActual );
			txtID.setText( "" + employee.getId() );
			txtIdentificacion.setText( employee.getIdentificacion() );
			txtNombres.setText( employee.getNombres() );
			txtApellidos.setText( employee.getApellidos() );
			txtDireccion.setText( employee.getDireccion() );
			txtRefDireccion.setText( employee.getRefDireccion() );
			txtTelefono.setText( employee.getTelefono() );
			txtTelefono2.setText( employee.getTelefono2() );
			txtEmail.setText( employee.getEmail() );
			//txtGenero.setText( employee.getGenero() );
			txtGenero.setSelectedItem((employee.getGenero().equals("M")?0:1));
			txtFecNac.setText( employee.getFecNac() );
			txtCiudad.setSelectedIndex(employee.getIDCiuNac() - 1);
			txtEstCiv.setSelectedIndex(employee.getIDEstCivil() - 1);
			txtObservacion.setText(employee.getObservacion());
			txtObservacion2.setText(employee.getObservacion2());
			txtEstado.setSelectedIndex(employee.getEstado().equals("A")?0:1);
			txtIdUsuario.setText(employee.getIDUsuario());
			
			txtCantMaxReg.setText( "" + numeroDeEntradas );
			txtIndice.setText( "" + ( indiceEntradaActual + 1 ) );
			
			btnSiguiente.setEnabled(true);
			btnAnterior.setEnabled(true);
			btnModificar.setEnabled(true);
		}else // fin de if	
			btnExplorarActionPerformed( evt );
		
		employee = null;
	} // fin del método botonConsultaActionPerformed	
	
	// maneja la llamada cuando se introduce un nuevo valor en txtIndice
	private void txtIndiceActionPerformed(ActionEvent evt){
		indiceEntradaActual = (Integer.parseInt(txtIndice.getText()) - 1 );
	
		if ( numeroDeEntradas != 0 && indiceEntradaActual < numeroDeEntradas ){
			employee = listEmployee.get(indiceEntradaActual );
			txtID.setText("" + employee.getId() );
			txtIdentificacion.setText( employee.getIdentificacion() );
			txtNombres.setText( employee.getNombres() );
			txtApellidos.setText( employee.getApellidos() );
			txtDireccion.setText( employee.getDireccion() );
			txtRefDireccion.setText( employee.getRefDireccion() );
			txtTelefono.setText( employee.getTelefono() );
			txtTelefono2.setText( employee.getTelefono2() );
			txtEmail.setText( employee.getEmail() );
			//txtGenero.setText( employee.getGenero() );
			txtGenero.setSelectedItem((employee.getGenero().equals("M")?"MASCULINO":"FEMENINO"));
			txtFecNac.setText( employee.getFecNac() );
			txtCiudad.setSelectedIndex(employee.getIDCiuNac() - 1);
			txtEstCiv.setSelectedIndex(employee.getIDEstCivil() - 1);
			txtObservacion.setText(employee.getObservacion());
			txtObservacion2.setText(employee.getObservacion2());
			txtEstado.setSelectedIndex(employee.getEstado().equals("A")?0:1);
			txtIdUsuario.setText(employee.getIDUsuario());
			
			txtCantMaxReg.setText( "" + numeroDeEntradas );
			txtIndice.setText( "" + ( indiceEntradaActual + 1 ) );
		} // fin de if
		
		employee = null;
	} // fin del método campoTextoIndiceActionPerformed
		
	// maneja la llamada cuando se hace clic en btnExplorar
	private void btnExplorarActionPerformed(ActionEvent evt){
		chrModo = 'c';
		clearTexts();
		manageButtons();
		listEmployee = consultarData.getAllEmployees();
		numeroDeEntradas = listEmployee.size();
	
		if ( numeroDeEntradas != 0 ){
			indiceEntradaActual = 0;
			employee = listEmployee.get( indiceEntradaActual );
			txtID.setText( "" + employee.getId() );
			txtIdentificacion.setText( employee.getIdentificacion() );
			txtNombres.setText( employee.getNombres() );
			txtApellidos.setText( employee.getApellidos() );
			txtDireccion.setText( employee.getDireccion() );
			txtRefDireccion.setText( employee.getRefDireccion() );
			txtTelefono.setText( employee.getTelefono() );
			txtTelefono2.setText( employee.getTelefono2() );
			txtEmail.setText( employee.getEmail() );
			//txtGenero.setText( employee.getGenero() );
			txtGenero.setSelectedItem((employee.getGenero().equals("M")?"MASCULINO":"FEMENINO"));
			txtFecNac.setText( employee.getFecNac() );
			txtCiudad.setSelectedIndex(employee.getIDCiuNac() - 1);
			txtEstCiv.setSelectedIndex(employee.getIDEstCivil() - 1);
			txtObservacion.setText(employee.getObservacion());
			txtObservacion2.setText(employee.getObservacion2());
			txtEstado.setSelectedIndex(employee.getEstado().equals("A")?0:1);
			txtIdUsuario.setText(employee.getIDUsuario());
			
			txtCantMaxReg.setText( "" + numeroDeEntradas );
			txtIndice.setText( "" + ( indiceEntradaActual + 1 ) );
			
			btnSiguiente.setEnabled(true);
			btnAnterior.setEnabled(true);
			btnModificar.setEnabled(true);				
		} // fin de if
		
		employee = null;			
	} // fin del método botonExplorarActionPerformed

	public void btnModificarActionPerformed(ActionEvent e){
		chrModo='m';
		//btnGrabarActionPerformed(e);
		listEmployee = consultarData.getEmpleadoPorID(Integer.parseInt(txtID.getText()));
		numeroDeEntradas = listEmployee.size();
		
		if(numeroDeEntradas != 0 ){
			indiceEntradaActual = 0;
			employee = listEmployee.get( indiceEntradaActual );
			txtID.setText( "" + employee.getId() );
			txtIdentificacion.setText( employee.getIdentificacion() );
			txtNombres.setText( employee.getNombres() );
			txtApellidos.setText( employee.getApellidos() );
			txtDireccion.setText( employee.getDireccion() );
			txtRefDireccion.setText( employee.getRefDireccion() );
			txtTelefono.setText( employee.getTelefono() );
			txtTelefono2.setText( employee.getTelefono2() );
			txtEmail.setText( employee.getEmail() );
			//txtGenero.setText( employee.getGenero() );
			txtGenero.setSelectedItem((employee.getGenero().equals("M")?"MASCULINO":"FEMENINO"));
			txtFecNac.setText( employee.getFecNac() );
			txtCiudad.setSelectedIndex(employee.getIDCiuNac() - 1);
			txtEstCiv.setSelectedIndex(employee.getIDEstCivil() - 1);
			txtObservacion.setText(employee.getObservacion());
			txtObservacion2.setText(employee.getObservacion2());
			txtEstado.setSelectedIndex(employee.getEstado().equals("A")?0:1);
			txtIdUsuario.setText(employee.getIDUsuario());
			
			txtCantMaxReg.setText( "" + numeroDeEntradas );
			txtIndice.setText( "" + ( indiceEntradaActual + 1 ) );
		}
		manageButtons();
	}	

	// maneja la llamada cuando se hace clic en btnInsertar
	private void btnInsertarActionPerformed(ActionEvent evt){
		chrModo = 'i';
		clearTexts();
		manageButtons();
	} // fin del método botonInsertarActionPerformed
	
	public void btnGrabarActionPerformed(ActionEvent e){		
		String strFecNac = (String) txtFecNac.getValue();
        strFecNac = strFecNac==null?"":reformat(strFecNac);
        
        int resultado = 0;
        
		if (chrModo == 'i'){
	        employee = new Empleado( 0,
									txtIdentificacion.getText(),
									txtNombres.getText(),
									txtApellidos.getText(),
									txtDireccion.getText(),
									txtRefDireccion.getText(),
									txtTelefono.getText(),
									txtTelefono2.getText(),
									txtEmail.getText(),
									txtGenero.getSelectedItem().equals("MASCULINO")?"M":"F",
									strFecNac,
									txtCiudad.getSelectedIndex() + 1,
									txtEstCiv.getSelectedIndex() + 1,
									"",
									"",
									txtEstado.getSelectedItem().equals("ACTIVO")?"A":"I",
									"",
									"",
									"",
									"",
									"");
			
				resultado = consultarData.agregarEmpleado(employee);
		}else if (chrModo == 'm'){
			employee.setId(Integer.parseInt(txtID.getText()));
			employee.setIdentificacion(txtIdentificacion.getText());
			employee.setDireccion(txtDireccion.getText());
			employee.setRefDireccion(txtRefDireccion.getText());
			employee.setTelefono(txtTelefono.getText());
			employee.setTelefono2(txtTelefono2.getText());
			employee.setEmail(txtEmail.getText());
			employee.setGenero(txtGenero.getSelectedItem().equals("MASCULINO")?"M":"F");
			employee.setFecNac(strFecNac);
			employee.setIDCiuNac(txtCiudad.getSelectedIndex() + 1);
			employee.setIDEstCivil(txtEstCiv.getSelectedIndex() + 1);
			employee.setObservacion(employee.getObservacion());
			employee.setObservacion2(employee.getObservacion2());
			employee.setEstado(txtEstado.getSelectedItem().equals("ACTIVO")?"A":"I");
			employee.setIDUsuario(employee.getIDUsuario());
			
			resultado = consultarData.actualizaEmpleado(employee);
		}
		
		if ( resultado == 1 ){
			JOptionPane.showMessageDialog(this, "Transaccion exitosa " , strTitulo, JOptionPane.PLAIN_MESSAGE );
			consultarData.commit();
		}else{
			JOptionPane.showMessageDialog(this, "No se " + (chrModo=='i'?"agrego":"modifico") + " registro", strTitulo, JOptionPane.PLAIN_MESSAGE );
			consultarData.rollback();
		}
		
		chrModo = 'c';
		employee = null;
		clearTexts();
		manageButtons();
	}	
	
	public void btnCancelarActionPerformed(ActionEvent e){
		chrModo = 'x';
		clearTexts();
		manageButtons();
	}
	
	public void keyTipedListener(KeyEvent e){
		Character c = e.getKeyChar();
		if (Character.isLetter(c))
			e.setKeyChar(Character.toUpperCase(c));
	}
	
	private void clearTexts(){
		txtID.setText("");
		txtIdentificacion.setText("");
		txtNombres.setText("");
		txtApellidos.setText("");
		txtDireccion.setText("");
		txtRefDireccion.setText("");
		txtTelefono.setText("");
		txtTelefono2.setText("");		
		txtEmail.setText("");	
		//txtGenero.setText("");
		txtGenero.setSelectedIndex(0);
		txtFecNac.setValue(null);	
		txtCiudad.setSelectedIndex(0);
		txtEstCiv.setSelectedIndex(0);
		
		txtCantMaxReg.setText("");
		txtIndice.setText("");
		//consultarData.close();
		txtConsultar.setText("");
	}
	
	private void manageButtons(){
		switch (chrModo){
			case 'x':
				btnAnterior.setEnabled(false);
				btnSiguiente.setEnabled(false);
				btnConsultar.setEnabled(true);
				btnExplorar.setEnabled(true);
				btnModificar.setEnabled(false);
				btnInsertar.setEnabled(false);
				btnGrabar.setEnabled(false);
				btnCancelar.setEnabled(false);
				break;
			case 'm':
				btnAnterior.setEnabled(false);
				btnSiguiente.setEnabled(false);
				btnConsultar.setEnabled(false);
				btnExplorar.setEnabled(false);
				btnInsertar.setEnabled(false);
				btnGrabar.setEnabled(true);
				btnCancelar.setEnabled(true);	
				break;
			case 'i':
				btnAnterior.setEnabled(false);
				btnSiguiente.setEnabled(false);
				btnConsultar.setEnabled(false);
				btnExplorar.setEnabled(false);
				btnModificar.setEnabled(false);
				btnGrabar.setEnabled(true);
				btnCancelar.setEnabled(true);
				break;
			case 'c':
				btnAnterior.setEnabled(false);
				btnSiguiente.setEnabled(false);
				btnConsultar.setEnabled(true);
				btnExplorar.setEnabled(true);
				btnModificar.setEnabled(false);
				btnInsertar.setEnabled(true);
				btnGrabar.setEnabled(false);
				btnCancelar.setEnabled(false);
				break;
			default:
				break;
		}		
	}
	
    /** Returns an ImageIcon, or null if the path was invalid. */
    protected ImageIcon createImageIcon(String path) {
        URL imgURL = this.getClass().getResource(path);
        //String direc = getDirectorioSistema();
        if (imgURL != null) {
            return new ImageIcon(imgURL);
        } else {
            System.err.println("Couldn't find file: " + path);
            return null;
        }
    }

    protected String getDirectorioSistema() {
        String strRes="";
        try{
            URL urlArc=this.getClass().getResource("/HowToProgrammingJava/bin/cap25/jdbc/oracle/Empleado.class");
            if (urlArc!=null) {
                //Utilizar "decode" porque los espacios en blanco que puede incluir la ruta del archivo son
                //reemplazados con "%20" por el método "getPath()" y eso trae problemas al usar "FileInputStream".
                strRes=java.net.URLDecoder.decode(urlArc.getPath(),"UTF-8");
                strRes=strRes.substring(0, strRes.lastIndexOf("/Empleado"));
                if (strRes.indexOf("file:")!=-1)
                    strRes=strRes.substring(5);
            }
        }catch (Exception e){
            strRes=null;
            System.out.println("strRes: " + strRes);
        }
        return strRes;
    }
	
    /** Formats and displays today's date. */
    private String reformat(String dateParse) {
        //SimpleDateFormat formatter;
        Fecha fecha;
        String resultado;
        try {
        	//formatter = new SimpleDateFormat(currentPattern);
            //String dateString = formatter.format(formatter.parse(dateParse));
            //resultado = dateString;
            
            fecha = new Fecha(dateParse);
            fecha.comprobarFecha();
            resultado = dateParse;
        } catch (IllegalArgumentException e) {
        	e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Fecha no es correcta", strTitulo, JOptionPane.WARNING_MESSAGE);
            resultado="";
            chrModo = 'e';
        } catch (Exception e) {
        	e.printStackTrace();
        	JOptionPane.showMessageDialog(this, "Fecha no es correcta", strTitulo, JOptionPane.WARNING_MESSAGE);
			resultado="";
            chrModo = 'e';
		}
        return resultado;
    }
        
    @SuppressWarnings("unchecked")
	protected DefaultComboBoxModel createModelCities(){
    	Vector modelo = new Vector();
    	listCities = consultarData.getAllCities();
    	modelo.removeAllElements();
    	
    	for (Ciudad cities : listCities){
     		modelo.add(cities.getNombreCiudad());
    	}      	
    	return new DefaultComboBoxModel(modelo);
    }    
    
	@SuppressWarnings("unchecked")
	protected DefaultComboBoxModel createModelEstCivil(){
    	Vector modelo = new Vector();
    	listEstCivil = consultarData.getEstadoCivil();
    	modelo.removeAllElements();
    	
    	for (String strEstCivil : listEstCivil){
     		modelo.add(strEstCivil);
    	}      	
    	return new DefaultComboBoxModel(modelo);
    }    
    
	// método main
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new MostrarLibretaDirecciones();
		
	}	
	
}
