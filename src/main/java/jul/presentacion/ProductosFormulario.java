package jul.presentacion; 

import jul.dominio.Productos;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.GridLayout;
import java.awt.BorderLayout;

public class ProductosFormulario{
	//Atributos
	private JPanel panel; 
	private JTextField  txtId;
	private	JTextField txtNombre;
	private	JTextField txtDescripcion;
	private	JTextField txtPrecio;
	private	JTextField txtStock;
	private	JTextField txtMarca;
	private	JTextField txtCategoria;
	private JButton btnGrabar;
	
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
		
		this.txtId = new JTextField(12);
		this.txtNombre = new JTextField(30);
		this.txtDescripcion = new JTextField(30);
		this.txtPrecio = new JTextField(12);
		this.txtStock = new JTextField(12);
		this.txtMarca = new JTextField(12);
		this.txtCategoria = new JTextField(25);
		
		//Creacion de botones del formulario 
		this.btnGrabar = new JButton("Grabar");
		JButton btnGBorrar = new JButton("Borrar");
		
		//Crear y configurar el panel del formulario (filas- columnas - margen H y V )
		this.panel = new JPanel(new GridLayout(0, 1, 5, 5));
		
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
	//Métodos getters
	public JPanel getPanel(){return this.panel; }
	public JButton getBotonGrabar(){return this.btnGrabar;}
	//Metodo para cargar datos de un producto  en los campos del formulario
	public void cargarDatos(Productos productos){
		this.txtId.setText(productos.getId()) ;
		this.txtNombre.setText(productos.getNombre()) ;
		this.txtDescripcion.setText(productos.getDescripcion());
		this.txtPrecio.setText(String.valueOf(productos.getPrecio())) ;
		this.txtStock.setText(String.valueOf(productos.getStock()));
		this.txtMarca.setText(productos.getMarca()) ;
		this.txtCategoria.setText(productos.getCategoria()) ;
	}
	//Método para leerDatos de los campos del formulario
	public Productos leerDatos(){
		Productos productos = new Productos(
			this.txtId.getText(),
			this.txtNombre.getText(),
			this.txtDescripcion.getText(),
			this.txtPrecio.getText(), 
			this.txtStock.getText(),
			this.txtMarca.getText(),
			this.txtCategoria.getText()
		);
		return productos; 
	}
}