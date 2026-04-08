package gettersAndSetters;

public class Factura {
	private int codigoFactura;
	private String descripcion;
	private int cantidad;
	private double precioUnitario;
	
	public int getCodigoFactura() {
		return codigoFactura;
	}
	public void setCodigoFactura(int codigoFactura) {
		this.codigoFactura = codigoFactura;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public int getCantidad() {
		return cantidad;
	}
	public void setCantidad(int cantidad) {
		if(cantidad<0) {
			System.out.println("La cantidad debe ser mayor a 0");
		}else {
			this.cantidad = cantidad;
		}
	}
	public void getPrecioUnitario(double precioUnitario) {
		if(precioUnitario<0) {
			System.out.println("El precio debe ser mayor a 0");
		return;
	}
	}
	public void setPrecioUnitario(double precioUnitario) {
		this.precioUnitario = precioUnitario;
	}
	public double calcularTotal() {
		return cantidad*precioUnitario;
		
	}
	public String mostrarFactura() {
		return "Codigo Factura: "+codigoFactura+
				"\nDescripcion: "+descripcion+
				"\nCantidad: "+cantidad+
				"\nPrecio Unitario: "+precioUnitario+
				"\nTotal: "+calcularTotal();
	}
}
