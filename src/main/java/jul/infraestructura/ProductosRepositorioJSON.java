package jul.infraestructura; 

import jul.dominio.Productos;
import java.util.List; 
import java.util.ArrayList; 
import java.nio.file.Files; 
import java.nio.file.Path; 
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class ProductosRepositorioJSON implements ProductosRepositorio{
	//Atributos
	private String nombreArchivo;
	//Constructor
	public ProductosRepositorioJSON(String nombreArchivo){
		this.nombreArchivo = nombreArchivo; 
	}
	//Métodos
	@Override // indica que el metodo que cumple con el contrato
	public List<Productos> getAll(){
		List<Productos> lista = new ArrayList<>();
		try {
			String contenido = Files.readString(Path.of(nombreArchivo));
			JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
			for(JsonElement fila: datos){
				JsonObject campos = fila.getAsJsonObject();
				String id = campos.get("id").getAsString();
				String nombre = campos.get("nombre").getAsString();
				String descripcion = campos.get("descripcion").getAsString();
				String precio = campos.get("precio").getAsString();
				String stock = campos.get("stock").getAsString();
				String marca = campos.get("marca").getAsString();
				String categoria = campos.get("categoria").getAsString();
				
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
			String mensaje = "Error al leer archivo JSON: " +e.getMessage();
			throw new RuntimeException(mensaje, e);
		}
	}
	@Override
	public boolean grabar(Productos productos){
		//TODO: Falta programar la grabacion de un producto en el archivo JSON
		return true; 
	}
}
