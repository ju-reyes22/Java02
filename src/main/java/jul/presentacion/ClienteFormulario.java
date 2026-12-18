package jul.presentacion; 

import jul.dominio.Cliente; 
import javax.swing.JLabel; 
import javax.swing.JTextField; 
import javax.swing.JPanel;
import javax.swing.JButton; 
import java.awt.GridLayout; 
import java.awt.BorderLayout; 

public class ClienteFormulario {
	//Atributos
	private JPanel panel; 
	private JTextField txtCedula;
	private	JTextField txtNombre; 
	private	JTextField txtEmail; 
	private	JTextField txtTelefono; 
	
	//Constructores
	
	public ClienteFormulario(){
		//Creamos el par etiqueta-campo para cada atributo
		JLabel lblCedula = new JLabel("Cedula:"); 
		JLabel lblNombre = new JLabel("Nombre:"); 
		JLabel lblEmail = new JLabel("Email:"); 
		JLabel lblTelefono = new JLabel("Telefono:"); 
		
		this.txtCedula = new JTextField(25);
		this.txtNombre = new JTextField(25); 
		this.txtEmail = new JTextField(25); 
		this.txtTelefono = new JTextField(25); 
		
		//Creacion de botones 
		JButton btnGrabar = new JButton("Grabar"); 
		JButton btnBorrar = new JButton("Borrar"); 
		
		//Crear y configurar el panel del formulario (filas- columnas - margen H y V )
		this.panel = new JPanel(new GridLayout(0, 2, 5, 5));
		
		//Agregar los campos y los botones al panel 
		panel.add(lblCedula); 
		panel.add(txtCedula); 
		
		panel.add(lblNombre); 
		panel.add(txtNombre);
		
		panel.add(lblEmail); 
		panel.add(txtEmail);
		
		panel.add(lblTelefono); 
		panel.add(txtTelefono);
		
		panel.add(btnGrabar); 
		panel.add(btnBorrar);
		
	}
	//Métodos
	public JPanel getPanel(){return panel;}
	//Consulta los datos y los devuelve en el formulario
	public void cargarDatos(Cliente cliente){
		this.txtCedula.setText(cliente.getCedula()); 
		this.txtNombre.setText(cliente.getNombre()); 
		this.txtEmail.setText(cliente.getEmail()); 
		this.txtTelefono.setText(cliente.getTelefono()); 
	}
}