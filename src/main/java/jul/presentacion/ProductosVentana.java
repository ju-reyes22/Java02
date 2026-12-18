package jul.presentacion; 

import jul.dominio.Productos; 
import jul.presentacion.ProductosTabla;
import javax.swing.*; 
import javax.swing.table.DefaultTableModel;
import java.awt.GridLayout; 
import java.awt.BorderLayout; 
import javax.swing.BorderFactory;
import java.util.List;

public class ProductosVentana{
	//Atributos 
	private String titulo; 
	private int ancho; 
	private int alto;
	//Constructor
	public ProductosVentana(String titulo, int ancho, int alto){
		this.titulo = titulo; 
		this.ancho = ancho; 
		this.alto = alto; 
	}
	//Métodos
	public void show(List<Productos> lista){
		SwingUtilities.invokeLater(() -> dibujar(lista)); 
	}
	//Dibuja la ventana y su composicion
	public void dibujar(List<Productos> lista ){
		// Creacion de la ventana
		JFrame ventana = new JFrame(titulo); 
		
		//Configuracion de geometria
		ventana.setSize(alto, ancho); 
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setLocationRelativeTo(null); 
		
		//Crear la ProductosTabla
		ProductosTabla tabla = new ProductosTabla(lista); 
		
		//Crear el formulario
		ProductosFormulario formulario = new ProductosFormulario(); 
		
		//Configuracion del lienso de la ventana
		JPanel panelIzquierdo = new JPanel(new BorderLayout()); 
		panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(40, 20, 30, 30));
		panelIzquierdo.add(formulario.getPanel(), BorderLayout.NORTH);
		
		//Agregacion de los objetos a la ventana 
		ventana.add(panelIzquierdo, BorderLayout.WEST);
		ventana.add(tabla.getPanel(), BorderLayout.CENTER); 
		
		//Configurar el evento click de la tabla de productos
		tabla.getTabla().getSelectionModel().addListSelectionListener(
			e -> {
				if(!e.getValueIsAdjusting()){
					Productos productos = tabla.getProductoSeleccionada();
					if(productos != null) formulario.cargarDatos(productos);
				}
			}
		);
		ventana.setVisible(true); 
	}
} 