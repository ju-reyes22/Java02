package jul.presentacion; 

import jul.dominio.Cliente; 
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
	public void dibujar(List<Cliente> lista ){
		//Crear la ventana 
		JFrame ventana = new JFrame(titulo); 
		//Configuracion de geometria
		ventana.setSize(alto, ancho); 
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setLocationRelativeTo(null); 
		//configurar las columnas para la tabla 
		String[] columnas = {
			"cedula",
			"nombre",
			"email",
			"telefono"
		}; 
		//Configurar el modelo de datos para la tabla
		DefaultTableModel modelo = new DefaultTableModel(columnas,0); 
		for(Cliente cliente: lista){
			Object[] fila = {
				cliente.getCedula(),
				cliente.getNombre(),
				cliente.getEmail(),
				cliente.getTelefono()
			}; 
			modelo.addRow(fila); 
		}
		//Agregar la tabla a la ventana 
		JTable tabla = new JTable(modelo); 
		JScrollPane panel = new JScrollPane(tabla); 
		ventana.add(panel); 
		ventana.setVisible(true); 
	}
}