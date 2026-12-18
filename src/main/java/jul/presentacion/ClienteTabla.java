package jul.presentacion; 

import jul.dominio.Cliente; 
import java.util.List; 
import javax.swing.JTable; 
import javax.swing.JScrollPane; 
import javax.swing.table.DefaultTableModel;

public class ClienteTabla{
	//Atributos
	private JScrollPane panel; 
	//Constructores 
	public ClienteTabla(List<Cliente> lista){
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
		JTable tabla = new JTable(modelo); 
		panel = new JScrollPane(tabla); 
	}
	//metodos 
	public JScrollPane getPanel(){return panel;}
}