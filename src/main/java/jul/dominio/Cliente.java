package jul.dominio;

public class Cliente{
	
	//Atributos
	private String cedula; 
	private String nombre; 
	private String email; 
	private String telefono; 
	
	//Constructor 
	public Cliente  (String cedula, String nombre, String email, String telefono){
		this.cedula = cedula; 
		this.nombre = nombre; 
		this.email = email; 
		this.telefono = telefono; 
	}
	
	//Metodo get
	public String getCedula(){
		return this.cedula; 
	}
	public String getNombre(){
		return this.nombre; 
	}
	public String getEmail(){
		return this.email; 
	}
	public String getTelefono(){
		return this.telefono; 
	}
}