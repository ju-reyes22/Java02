package jul.presentacion; 

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.GridLayout;
import java.awt.BorderLayout;

public class ProductosFormulario{
	//Atributos
	private JPanel panel; 
	
	//Constructores
	public ProductosFormulario(){
		//Creamos el par etiqueta-campo para cada atributo
		JLabel lblId = new JLabel("Id:");
		JLabel lblNombre = new JLabel("Nombre:"); 
		JLabel lblDescripcion  = new JLabel("Descripcion");
		JLabel lblPrecio = new JLabel("Precio:");
		JLabel lblStock = new JLabel("Stock:");
		JLabel lblMarca = new JLabel("Marca"); 
		JLabel lblCategoria = new JLabel("Categoria");
		
		JTextField txtId = new JTextField(12);
		JTextField txtNombre = new JTextField(12);
		JTextField txtDescripcion = new JTextField(12);
		JTextField txtPrecio = new JTextField(12);
		JTextField txtStock = new JTextField(12);
		JTextField txtMarca = new JTextField(12);
		JTextField txtCategoria = new JTextField(12);
		
		//Creacion de botones del formulario 
		JButton btnGrabar = new JButton("Grabar");
		JButton btnGBorrar = new JButton("Borrar");
		
		//Crear y configurar el panel del formulario (filas- columnas - margen H y V )
		this.panel = new JPanel(new GridLayout(0, 2, 5, 5));
		
		//Agregar los campos y los botones al panel 
		panel.add(lblId); 
		panel.add(txtId); 
		
		panel.add(lblNombre); 
		panel.add(txtNombre); 
		
		panel.add(lblDescripcion); 
		panel.add(txtDescripcion); 
		
		panel.add(lblPrecio); 
		panel.add(txtPrecio); 
		
		panel.add(lblStock); 
		panel.add(txtStock); 
		
		panel.add(lblMarca); 
		panel.add(txtMarca); 
		
		panel.add(lblCategoria); 
		panel.add(txtCategoria); 
		
		panel.add(btnGrabar); 
		panel.add(btnGBorrar); 
	}
	//Métodos
	public JPanel getPanel(){return panel; }
}