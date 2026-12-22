package jul.infraestructura; 

import  java.sql.*; 
import jul.dominio.Productos; 
import jul.dominio.Configuracion; 
import jul.infraestructura.ProductosRepositorio;
import java.util.List; 
import java.util.ArrayList; 

public class ProductosRepositorioDB implements ProductosRepositorio{
	//Atributos 
	private String DBUrl; 
	private String DBUser; 
	private String DBPassword; 
	
	private String sqlConsulta = "select id, nombre,descripcion, precio, stock, marca, categoria from productos;";
	//Constructor
	public ProductosRepositorioDB(Configuracion config){
		this.DBUrl = config.getDBUrl();
		this.DBUser = config.getDBUser();
		this.DBPassword = config.getDBPass();
	}
	//Métodos
	@Override // indica que el metodo que cumple con el contrato
	public List<Productos> getAll(){
		List<Productos> lista = new ArrayList<>();
		try {
			//Conectarnos a la base de datos y crear un cursor
			Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
			Statement stm = conn.createStatement();
			ResultSet res = stm.executeQuery(sqlConsulta);
			//recorre el resultado de la consulta
			while(res.next()){
				Productos productos = new Productos(
				res.getString("id"), 
				res.getString("nombre"),
				res.getString("descripcion"),
				res.getString("precio"),
				res.getString("stock"),
				res.getString("marca"),
				res.getString("categoria")
				);
				lista.add(productos);
			}
			return lista;
		}
		catch(Exception e){
			String mensaje = "Error al leer base de datos: " +e.getMessage();
			throw new RuntimeException(mensaje, e);
		}
	}
}