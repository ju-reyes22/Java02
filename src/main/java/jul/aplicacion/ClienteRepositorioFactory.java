package jul.aplicacion;

import jul.infraestructura.ClienteRepositorioTXT; 
import jul.infraestructura.ClienteRepositorioJSON; 
import jul.infraestructura.ClienteRepositorio; 

public class ClienteRepositorioFactory{
	public static ClienteRepositorio get(String tipo,String archivo){
		switch(tipo){
			case "TXT" -> {
				return new ClienteRepositorioTXT(archivo);
			}
			case "JSON" -> {
				return new ClienteRepositorioJSON(archivo);
			}
			default -> {
				throw new RuntimeException("El tipo de archivo no esta contemplado");
			}
		}
	}
}