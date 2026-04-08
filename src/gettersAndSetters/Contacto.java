package gettersAndSetters;

public class Contacto {
	private String nombre;
	private String telefono;
	private String email;
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		if(telefono.length()==8) {
			this.telefono = telefono;
		}else {
			System.out.println("No pueden ser más de 8 Digitos...");
		}
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String mostrarContacto() {
		return "Nombre: "+nombre +"\n"+
				"Telefono: "+telefono + "\n"+
				"Email: "+ email;
		
	}
	
}
