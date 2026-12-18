package jul.presentacion; 

import jul.dominio.Cliente; 
import jul.presentacion.ClienteTabla;
import javax.swing.*; 
import javax.swing.table.DefaultTableModel;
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
		ventana.add(tabla.getPanel()); 
		ventana.setVisible(true); 
	}
}