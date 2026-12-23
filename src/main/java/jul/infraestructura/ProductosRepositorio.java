package jul.infraestructura; 

import jul.dominio.Productos; 
import java.util.List; 

public interface ProductosRepositorio{
	//declarar los metodos
	public List<Productos> getAll(); //no se exigen parametros
	public boolean grabar(Productos productos); 
}