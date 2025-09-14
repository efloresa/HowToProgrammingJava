package cap24.redes;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.JEditorPane;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.event.HyperlinkEvent;
import javax.swing.event.HyperlinkListener;

public class LeerArchivoServidor extends JFrame {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTextField campoIntroducir;
	private JEditorPane areaContenido;	
	
	public LeerArchivoServidor() {
		// TODO Auto-generated constructor stub
		super("Navegador Web simple");
		campoIntroducir = new JTextField("Escriba el URL del archivo");
		campoIntroducir.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				getLaPagina(e.getActionCommand());
			}
		});
		
		add(campoIntroducir, BorderLayout.NORTH);
		
		areaContenido = new JEditorPane();
		areaContenido.setEditable(false);
		areaContenido.addHyperlinkListener(new HyperlinkListener(){
			public void hyperlinkUpdate(HyperlinkEvent e){
				if (e.getEventType() == HyperlinkEvent.EventType.ACTIVATED)
					getLaPagina(e.getURL().toString());
			}
		});
		
		add(new JScrollPane(areaContenido));
		setSize(400, 300);
		setVisible(true);
		
	}
	
	public void getLaPagina(String ubicacion){
		try{
			areaContenido.setPage(ubicacion);
			campoIntroducir.setText(ubicacion);
		}catch(IOException e){
			JOptionPane.showMessageDialog(this, "Error al obtener el URL especificado", "URL incorrecto", JOptionPane.ERROR_MESSAGE);
		}
	}

}
