package jul.dominio; 

import java.math.BigDecimal; 

public class Productos{
	
	//Atributos
	private String id; 
	private String nombre; 
	private String descripcion; 
	private BigDecimal precio; 
	private int stock;
	private String marca; 
	private String categoria; 
	
	//Constructores
	public Productos(
		String id, 
		String nombre,
		String descripcion,
		String precio,
		String stock,
		String marca,
		String categoria)
		{
		this.id = id; 
		this.nombre = nombre; 
		this.descripcion = descripcion; 
		BigDecimal precioBD = new BigDecimal(precio); 
		this.precio = precioBD; 
		int stockINT = Integer.parseInt(stock); 
		this.stock = stockINT; 
		this.marca = marca; 
		this.categoria =  categoria; 
		}
	
	//Métodos
	public String getId(){return id;}
	public String getNombre(){return nombre;}
	public String getDescripcion(){return descripcion;}
	public BigDecimal getPrecio(){return precio;}
	public int getStock(){return stock;}
	public String getMarca(){return marca;}
	public String getCategoria(){return categoria;}
}