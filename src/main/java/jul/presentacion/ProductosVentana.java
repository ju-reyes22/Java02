package jul.presentacion; 

import jul.dominio.Productos; 
import javax.swing.*; 
import javax.swing.table.DefaultTableModel;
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
	public void dibujar(List<Productos> lista ){
		// Crear la ventana 
		JFrame ventana = new JFrame(titulo); 
		//Configuracion de geometria
		ventana.setSize(alto, ancho); 
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setLocationRelativeTo(null); 
		//Configurar las columnas para la tabla
		String[] columnas = {
			"Id", 
			"Nombre",
			"Descripcion",
			"Precio",
			"Stock",
			"Marca",
			"Categoria"
		};
		//Configuracion del modelo de datos para la tabla
		DefaultTableModel modelo = new DefaultTableModel(columnas, 0); 
		for (Productos productos:lista ){
			Object[] fila = {
				productos.getId(),
				productos.getNombre(),
				productos.getDescripcion(),
				productos.getPrecio(),
				productos.getStock(),
				productos.getMarca(),
				productos.getCategoria()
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