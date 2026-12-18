package jul.infraestructura;

import jul.dominio.Cliente; 
import java.util.List; 

public interface ClienteRepositorio{
	//declarar los metodos
	public List<Cliente> getAll(); //no se exigen parametros
}