package jul; 

import jul.dominio.Productos;
import jul.infraestructura.ProductosRepositorioTXT;
import jul.infraestructura.ProductosRepositorioJSON;
import jul.presentacion.ProductosVentana;
import java.util.List; 
import java.util.ArrayList; 

public class App{
	public static void main (String[] args){
		String nombreArchivo = args[0];
		int largoArchivo = nombreArchivo.length();
		int posicion = nombreArchivo.lastIndexOf(".");
		String tipoArchivo = nombreArchivo.substring(posicion+1,largoArchivo).toUpperCase();
		
		List<Productos> lista = new ArrayList<>();
		switch(tipoArchivo){
			case "TXT" -> {
				ProductosRepositorioTXT repo = new ProductosRepositorioTXT(nombreArchivo);
				lista = repo.getAll();
			}
			case "JSON" -> {
				ProductosRepositorioJSON repo = new ProductosRepositorioJSON(nombreArchivo);
				lista = repo.getAll();
			}
			default -> {
				throw new RuntimeException("El tipo de archivo no esta contemplado");
			}
		}
		ProductosVentana ventana = new ProductosVentana("petLuxe - Lista de prodcutos",800,1200);
		ventana.show(lista);
	}
}