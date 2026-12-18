package jul.aplicacion; 

import jul.infraestructura.ProductosRepositorioTXT;
import jul.infraestructura.ProductosRepositorioJSON;
import jul.infraestructura.ProductosRepositorio; 


public class ProductosRepositorioFactory{
	
	public static ProductosRepositorio get(String tipo,String archivo){
		switch(tipo){
			case "TXT" -> {
				return new ProductosRepositorioTXT(archivo);
			}
			case "JSON" -> {
				return new ProductosRepositorioJSON(archivo);
			}
			default -> {
				throw new RuntimeException("El tipo de archivo no esta contemplado");
			}
		}
	}
}