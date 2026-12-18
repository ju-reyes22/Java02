package jul.presentacion; 

import jul.dominio.Cliente; 
import java.util.List; 
import javax.swing.JTable; 
import javax.swing.JScrollPane; 
import javax.swing.table.DefaultTableModel;

public class ClienteTabla{
	//Atributos
	private JScrollPane panel; 
	private JTable tabla;
	private List<Cliente> lista; 
	//Constructores 
	public ClienteTabla(List<Cliente> lista){
		this.lista = lista; 
		//configurar las columnas para la tabla 
		String[] columnas = {
			"cedula",
			"nombre",
			"email",
			"telefono"
		}; 
		//Configuracion del modelo de datos para la tabla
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
		//Creaciond e la tabla
		this.tabla = new JTable(modelo); 
		this.panel = new JScrollPane(tabla); 
	}
	//metodos 
	public JScrollPane getPanel(){return panel;}
	public JTable getTabla(){return tabla;}
	public Cliente getClienteSeleccionado(){
		int fila = tabla.getSelectedRow();
		if (fila == -1) return null; 
		int indice = tabla.convertRowIndexToModel(fila); 
		
		return lista.get(indice); 
	}
}