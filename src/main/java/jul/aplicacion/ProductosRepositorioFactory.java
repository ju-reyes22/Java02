package jul.aplicacion; 

import jul.infraestructura.ProductosRepositorioTXT;
import jul.infraestructura.ProductosRepositorioJSON;
import jul.infraestructura.ProductosRepositorioDB; 
import jul.infraestructura.ProductosRepositorio; 
import jul.dominio.Configuracion; 


public class ProductosRepositorioFactory{
	public static ProductosRepositorio get(Configuracion config){
		switch(config.getTipoEntrada()){
			case "TXT" -> {
				return new ProductosRepositorioTXT(config.getNombreArchivo());
			}
			case "JSON" -> {
				return new ProductosRepositorioJSON(config.getNombreArchivo());
			}
			case "DB" -> {
				return new ProductosRepositorioDB(config);
			}
			default -> {
				throw new RuntimeException("El tipo de archivo no esta contemplado");
			}
		}
	}
}