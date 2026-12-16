package jul.presentacion; 

import jul.dominio.Cliente; 
import java.util.List; 

public class ClienteConsola{
	//Atributos
	//Constructor
	//Méthodos
	public void show(List<Cliente> lista){
		int contador = 0; 
		for(Cliente cliente: lista){
			contador ++; 
			System.out.println( " " + contador + ")" +
									" " + cliente.getCedula() +
									" " + cliente.getNombre() +
									" " + cliente.getEmail() +
									" " + cliente.getTelefono()
			);
		}
	}
}