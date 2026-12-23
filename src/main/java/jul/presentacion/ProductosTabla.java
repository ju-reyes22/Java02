package jul.presentacion; 

import jul.dominio.Productos; 
import java.util.List; 
import javax.swing.JTable; 
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel; 

public class ProductosTabla{
	//Atributos
	private JScrollPane panel; 
	private JTable tabla; 
	private List<Productos> lista; 
	//Constructores
	public ProductosTabla(List<Productos> lista){
		this.lista = lista;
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
		this.tabla =  new JTable(modelo);
		this.panel = new JScrollPane(tabla);
	}
	//Métodos getters
	public JScrollPane getPanel(){return panel;}
	public JTable getTabla(){return tabla;}
	//Método obtener el producto seleccionado por el usuario
	public Productos getProductoSeleccionada(){
		int fila = tabla.getSelectedRow(); 
		if(fila == -1)return null;
		int indice = tabla.convertRowIndexToModel(fila);
		
		return lista.get(indice);
	}
	//Método para cargar los datos de la tabla
	public void cargarDatos(List<Productos> lista){
		this.tabla.clearSelection();
		DefaultTableModel modelo = (DefaultTableModel) this.tabla.getModel(); 
		modelo.setRowCount(0);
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
	}
}