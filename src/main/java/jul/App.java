package jul; 

import jul.dominio.Cliente;
import jul.dominio.Configuracion; 
import jul.infraestructura.ClienteRepositorio; 
import jul.aplicacion.ClienteRepositorioFactory; 
import jul.presentacion.ClienteVentana;
import java.util.List; 
import java.util.ArrayList; 

public class App{
	public static void main (String[] args){
		Configuracion config = new Configuracion(); // Para que el constructor busque el archivo config.json 
		ClienteRepositorio repo = ClienteRepositorioFactory.get(config.getTipoArchivo(), config.getNombreArchivo());// declara una variable local que es igual a la fabrica cuyos parametros son utilizados
		List<Cliente> lista = repo.getAll();
		ClienteVentana ventana = new ClienteVentana("petLuxe - Lista de clientes",1200,700);
		ventana.show(lista);
	}
}