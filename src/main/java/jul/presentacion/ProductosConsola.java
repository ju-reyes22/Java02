package jul.presentacion; 

import jul.dominio.Productos; 
import java.util.List; 


public class ProductosConsola{
	//Atributos
	//Constructor
	//Méthodos
	public void show(List<Productos> lista){
		int contador = 0; 
		for(Productos productos: lista){
			contador ++; 
			System.out.println( " " + contador + ")" +
									" " + productos.getId() +
									" " + productos.getNombre() +
									" " + productos.getDescripcion() +
									" " + productos.getPrecio() +
									" " + productos.getStock() +
									" " + productos.getMarca() +
									" " + productos.getCategoria() 
									
			);
		}
	}
}