package jul.presentacion; 

import jul.dominio.Cliente; 
import jul.presentacion.ClienteTabla;
import javax.swing.*; 
import javax.swing.table.DefaultTableModel;
import java.awt.GridLayout; 
import java.awt.BorderLayout; 
import javax.swing.BorderFactory;
import java.util.List;

public class ClienteVentana{
	//atributos
	private String titulo; 
	private int alto; 
	private int ancho; 
	
	//constructor
	public ClienteVentana(String titulo, int alto, int ancho){
		this.titulo = titulo; 
		this.alto = alto; 
		this.ancho = ancho; 
	}
	//métodos
	public void show(List<Cliente> lista){
		SwingUtilities.invokeLater(() -> dibujar(lista));
	}
	//Dibujar la ventana y su composicion 
	public void dibujar(List<Cliente> lista ){
		//Creacion de la ventana
		JFrame ventana = new JFrame(titulo); 
		//Configuracion de geometria
		ventana.setSize(alto, ancho); 
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setLocationRelativeTo(null); 
		// Crear la ClienteTabla
		ClienteTabla tabla = new ClienteTabla(lista);
		
		//Crear el formulario 
		ClienteFormulario formulario = new ClienteFormulario();
		
		//Configuracion del lienso de la ventana
		JPanel panelIzquierdo = new JPanel(new BorderLayout());
		panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(40,20,30,30));
		panelIzquierdo.add(formulario.getPanel(), BorderLayout.NORTH);
		
		// Agregacion de los objetos a la ventana
		ventana.add(panelIzquierdo, BorderLayout.WEST);
		ventana.add(tabla.getPanel(), BorderLayout.CENTER); 
		
		//Configurar ek evento click de la tabla de cliente
		tabla.getTabla().getSelectionModel().addListSelectionListener(
			e -> {
				if(!e.getValueIsAdjusting()){
					Cliente cliente = tabla.getClienteSeleccionado();
					if(cliente != null) formulario.cargarDatos(cliente);
					
				}
			}
		);
		ventana.setVisible(true); 
	}
}