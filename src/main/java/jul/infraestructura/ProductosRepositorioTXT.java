package jul.infraestructura; 

import jul.dominio.Productos;
import java.util.List; 
import java.util.ArrayList; 
import java.nio.file.Files; 
import java.nio.file.Path; 

public class ProductosRepositorioTXT implements ProductosRepositorio{
	//Atributos
	private String nombreArchivo; 
	//Constructor
	public ProductosRepositorioTXT(String nombreArchivo){
		this.nombreArchivo = nombreArchivo; 
	}
	//Métodos
	@Override // indica que el metodo que cumple con el contrato
	public List<Productos> getAll(){
		List<Productos> lista = new ArrayList<>();
		try {
			List<String> contenido = Files.readAllLines(Path.of(nombreArchivo));
			for(String fila: contenido){
				String[] campos = fila.split(";");
				String id= campos[0];
				String nombre = campos[1];
				String descripcion = campos[2];
				String precio = campos[3];
				String stock = campos[4];
				String marca = campos[5];
				String categoria = campos[6];
				
				Productos productos = new Productos(
				id, 
				nombre,
				descripcion,
				precio,
				stock,
				marca,
				categoria
				);
				lista.add(productos);
			}
			return lista;
		}
		catch(Exception e){
			String mensaje = "Error al leer Archivo TXT: " +e.getMessage();
			throw new RuntimeException(mensaje, e);
		}
	}
	@Override
	public boolean grabar(Productos productos){
		//TODO: Falta programar la grabacion de un producto en el archivo TXT
		return true; 
	}
}