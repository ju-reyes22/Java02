package jul.infraestructura; 

import jul.dominio.Cliente;
import java.util.List; 
import java.util.ArrayList; 
import java.nio.file.Files; 
import java.nio.file.Path; 
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class ClienteRepositorioJSON implements ClienteRepositorio{
	//Atributos
	private String nombreArchivo;
	//Constructores
	public ClienteRepositorioJSON(String nombreArchivo){
		this.nombreArchivo = nombreArchivo;
	}
	//Métodos 
	@Override //indica que le metodo cumple con el contrato 
	public List<Cliente> getAll(){
		List<Cliente> lista = new ArrayList<>();
		try {
			String contenido = Files.readString(Path.of(nombreArchivo));
			JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
			for(JsonElement elemento: datos){
				JsonObject fila = elemento.getAsJsonObject();
				String cedula = fila.get("cedula").getAsString();
				String nombre = fila.get("nombre").getAsString();
				String email = fila.get("email").getAsString();
				String telefono = fila.get("telefono").getAsString();
				
				Cliente cliente = new Cliente(cedula, nombre, email,telefono);
				lista.add(cliente);
			}
			return lista;
		}
		catch(Exception e){
			String mensaje = "Error al leer archivo JSON: " +e.getMessage();
			throw new RuntimeException(mensaje, e);
		}
	}
}