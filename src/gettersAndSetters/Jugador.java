package gettersAndSetters;

public class Jugador {
	private String nombre;
	private int puntajeActual;
	private int puntajeMaximo;
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getPuntajeActual() {
		return puntajeActual;
	}
	public void setPuntajeActual(int puntajeActual) {
		if(puntajeActual>0) {
		this.puntajeActual = puntajeActual;
		}else {
			System.out.println("ERROR: EL PUNTAJE NO PUEDE SER NEGATIVO...");
		}
	}
	public int getPuntajeMaximo() {
		return puntajeMaximo;
	}
	public void setPuntajeMaximo(int puntajeMaximo) {
		this.puntajeMaximo = puntajeMaximo;
	}
	public void actualizarPuntaje(int nuevoPuntaje) {
		if(nuevoPuntaje<0) {
			System.out.println("Puntaje invalido");
			return;
		}
		if(nuevoPuntaje>puntajeMaximo) {
			puntajeMaximo=nuevoPuntaje;
			
		}
	}
	
}
