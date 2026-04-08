package gettersAndSetters;

public class productoConValidaciones {
	private int codigo;
	private String nombre;
	private double precio;
	private int stock;
	public int getCodigo() {
		return codigo;
	}
	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public double getPrecio() {
		return precio;
	}
	public void setPrecio(double precio) {
		if(precio>0) {
		this.precio = precio;
		} else {
			System.out.println("El precio debe ser mayor a 0");
		}
	}
	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {
		if(stock>=0) {
		this.stock = stock;
		}else {
			System.out.println("El stock no puede ser negativo");
		}
	}
	public void vender(int cantidad) {
		if(stock>=cantidad) {
			stock=stock-cantidad;
			System.out.println("Venta realizada. Stock restante: "+stock);
		}else {
			System.out.println("No hay existencias suficientes");
		}
	}
	
}
