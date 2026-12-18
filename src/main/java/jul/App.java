package jul; 

import jul.dominio.Productos;
import jul.dominio.Configuracion; 
import jul.infraestructura.ProductosRepositorio; 
import jul.aplicacion.ProductosRepositorioFactory; 
import jul.presentacion.ProductosVentana;
import java.util.List; 
import java.util.ArrayList; 

public class App{
	public static void main (String[] args){
		Configuracion config = new Configuracion(); // Para que el constructor busque el archivo config.json 
		ProductosRepositorio repo = ProductosRepositorioFactory.get(config.getTipoArchivo(), config.getNombreArchivo());// declara una variable local que es igual a la fabrica cuyos parametros son utilizados
		List<Productos> lista = repo.getAll();
		ProductosVentana ventana = new ProductosVentana("petLuxe - Lista de productos",900,1800);
		ventana.show(lista);
	}
}