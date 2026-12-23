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
	private String sqlConsultaPorCodigo = "select 1 from productos where id = ?;";
	private String sqlInsert = "insert into productos values(?,?,?,?,?,?,?);";
	//Constructor
	public ProductosRepositorioDB(Configuracion config){
		this.DBUrl = config.getDBUrl();
		this.DBUser = config.getDBUser();
		this.DBPassword = config.getDBPass();
	}
	//Métodos
	//Consulta a la base de datos y crear un cursor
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
	//Consulta si existe un código en la tabla de  MedicinaRepositorio
	private boolean existe(String id){
		try {
			Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
			PreparedStatement stm = conn.prepareStatement(sqlConsultaPorCodigo);
			stm.setString(1,id);
			ResultSet res = stm.executeQuery();
			return res.next();
		}
		catch(Exception e){
			String mensaje = "Error al consultar si existe un id en la base: " +e.getMessage();
			throw new RuntimeException(mensaje, e);
		}
	}
		//Operacion de insert a la tabla de ProductosRepositorio
		public boolean grabar(Productos productos){
			//Validar si existe el código del producto
			if(existe(productos.getId())){
				throw new RuntimeException("Error: El id del producto si existe");
			}
			//Insertar el producto
			try{
				Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
				PreparedStatement stm = conn.prepareStatement(sqlInsert);
				stm.setString(1,productos.getId());
				stm.setString(2,productos.getNombre());
				stm.setString(3,productos.getDescripcion());
				stm.setBigDecimal(4,productos.getPrecio());
				stm.setInt(5,productos.getStock());
				stm.setString(6,productos.getMarca());
				stm.setString(7,productos.getCategoria());
				int noFilas = stm.executeUpdate();
				return noFilas > 0; 
			}
			catch(Exception e){
			String mensaje = "Error al insertar el producto en la base : " +e.getMessage();
			throw new RuntimeException(mensaje, e);
		}
		}
}