package jul.infraestructura; 

import jul.dominio.Cliente;
import java.util.List; 
import java.util.ArrayList; 
import java.nio.file.Files; 
import java.nio.file.Path; 

public class ClienteRepositorioTXT implements ClienteRepositorio{
	//Atributos
	private String nombreArchivo;
	//Constructores
	public ClienteRepositorioTXT(String nombreArchivo){
		this.nombreArchivo = nombreArchivo;
	}
	//Métodos
	@Override //indica que el metodo cumple con el contrato
	public List<Cliente> getAll(){
		List<Cliente> lista = new ArrayList<>();
		try{
			List<String> contenido = Files.readAllLines(Path.of(nombreArchivo));
			for (String fila : contenido){
				String[] campos = fila.split(";");
				String cedula = campos[0];
				String nombre = campos[1];
				String email = campos[2];
				String telefono = campos[3];
				
				Cliente cliente = new Cliente(cedula, nombre, email,telefono);
				lista.add(cliente);
			}
			return lista;
		}
		catch(Exception e){
			String mensaje = "Error al leer Archivo TXT: " +e.getMessage();
			throw new RuntimeException(mensaje, e);
		}
	} 
}