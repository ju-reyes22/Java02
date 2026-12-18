package jul.presentacion; 

import jul.dominio.Productos; 
import java.util.List; 
import javax.swing.JTable; 
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel; 

public class ProductosTabla{
	//Atributos
	private JScrollPane panel; 
	//Constructores
	public ProductosTabla(List<Productos> lista){
	//Configurar las columnas para tabla 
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
		//Creacion de la tabla
		JTable tabla =  new JTable(modelo);
		panel = new JScrollPane(tabla);
	}
	//Métodos
	public JScrollPane getPanel(){return panel;}
}