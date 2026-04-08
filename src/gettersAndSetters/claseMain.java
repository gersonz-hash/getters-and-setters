package gettersAndSetters;

public class claseMain {

	public static void main(String[] args) {
		persona();
		producto();
		pin();
		cursoYCalificaciones();
		estudianteBecado();
		termometroInteligente();
	    relojConFormato();
		contactoConTelefono();
		juegoPuntajeMaximo();
	    facturaConTotal();
		
		
	}
	//CLASE PERSONA
	public static void persona() {
System.out.println("****PERSONA****");
		
		clasePersona persona1=new clasePersona();
		
		persona1.setNombre("\tGerson\n");
		persona1.setApellido("Zeceña\n");
		persona1.setEdad(19);
		
		System.out.println(persona1.mostrar());
		
		System.out.println();
	}
	//CLASE PRODUCTO CON VALIDACION
	public static void producto() {
		System.out.println("\n******PRODUCTO******");
		
		
		productoConValidaciones producto=new productoConValidaciones();
		
		producto.setCodigo(1);
		producto.setNombre("Apple");
		producto.setPrecio(5000);
		producto.setStock(12);
		
		System.out.println("Codigo del Producto: "+producto.getCodigo());
		System.out.println("Nombre: "+producto.getNombre());
		System.out.println("Precio: "+producto.getPrecio());
		System.out.println("Existencia: "+producto.getStock());
		
		System.out.println("\nVenta descontando Existencias: ");
		producto.vender(3);
		
		System.out.println("\nVenta con más cantidad que existencias: ");
		producto.vender(13);
		
	}
	
	//CLASE CUENTA CON PIN 
	public static void pin() {
		System.out.println("\n*******Cuenta Bancaria********");
		
		cuentaConPin cuenta =new cuentaConPin();
		
		cuenta.setTitular("David");
		cuenta.setSaldo(15000.19);
		cuenta.setPin(12345);
		
		System.out.println("Titular: "+cuenta.getTitular());
		System.out.println("Saldo actual: "+cuenta.getSaldo());
		
		System.out.println("\nIntento 1 con pin (correcto)");
		cuenta.retirar(200, 12345);
		
		System.out.println("\nIntento 2 con pin (incorrecto)");
		cuenta.retirar(15000, 1234);
		
		System.out.println("\nIntento 3 con saldo (insuficiente)");
		cuenta.retirar(16000, 12345);
	}
	
	//CURSO Y CALIFICACIONES
	public static void cursoYCalificaciones() {
		System.out.println("\n******CURSO Y FALIFICACIONES******");
		Curso calificaciones=new Curso();
		
		calificaciones.setNombreCurso("Programacion");
		calificaciones.setNota1(20);
		calificaciones.setNota2(100);
		calificaciones.setNota3(97);
		
		System.out.println("Curso: "+calificaciones.getNombreCurso());
		System.out.println("Nota 1: "+calificaciones.getNota1());
		System.out.println("Nota 2: "+calificaciones.getNota2());
		System.out.println("Nota 3: "+calificaciones.getNota3());
		
		System.out.println("El promedio de las notas es de: "+calificaciones.promedio());
		
		
		System.out.println("Estado: ");
		calificaciones.estado();
	}
	
	//ESTUDIANTE Y BECA
	public static void estudianteBecado() {
		System.out.println("\n******ESTUDIANTE BECADO*******");
		
		Estudiante e1=new Estudiante();
		
		e1.setCarnet("0905-25-1463");
		e1.setNombre("Pablo Emilio Escobar");
		e1.setPromedio(85.99);
		
		System.out.println("Carnet: "+e1.getCarnet());
		System.out.println("Nombre: "+e1.getNombre());
		System.out.println("Promedio: "+e1.getPromedio());
		
		System.out.println("El estudiante es becado: "+ e1.esBecado());
		
	}
	public static void termometroInteligente() {
		System.out.println("\n******TERMÓMETRO INTELIGENTE*******");
		
		Termometro grados =new Termometro();
		
		grados.setCelsius(-200.98);
		
		System.out.println("Grados celsius: "+grados.getCelsius());
		
		System.out.println("Grados Fahrenheit: "+grados.getFahrenheit());
		
	}
	public static void relojConFormato() {
		System.out.println("\n******RELOJ CON FORMATO******");
		
		Reloj hora=new Reloj();
		
		hora.setHora(23);
		hora.setMinuto(31);
		hora.setSegundo(10);
		
		System.out.println("Hora: "+hora.mostrarHora());
		
	}
	public static void contactoConTelefono() {
		System.out.println("\n******Contacto******");
		
		Contacto persona1 = new Contacto();
		
		persona1.setNombre("Walter Anibal");
		persona1.setTelefono("57621205");
		persona1.setEmail("walteranibal@gmail.com");
		
		System.out.println(persona1.mostrarContacto());
		
	}
	public static void juegoPuntajeMaximo(){
		System.out.println("\n******Juego con Puntaje Maximo******");
		
		Jugador player1=new Jugador();
		
		player1.setNombre("Alondra");
		player1.setPuntajeActual(100);
		player1.setPuntajeMaximo(300);
		player1.actualizarPuntaje(302);
		
		System.out.println("Nombre: "+player1.getNombre());
		System.out.println("Puntaje Actual: "+player1.getPuntajeActual());
		
		
		System.out.println("Nuevo puntaje maximo :"+player1.getPuntajeMaximo());
	}
	
	public static void facturaConTotal(){
		System.out.println("\n******FACTURA CON TOTAL******");
		
		Factura fac1=new Factura();
		
		fac1.setCodigoFactura(1);
		fac1.setDescripcion("Leche en polvo para niños");
		fac1.setCantidad(4);
		fac1.setPrecioUnitario(15.98);
		
		System.out.println(fac1.mostrarFactura());
		
	}
}
