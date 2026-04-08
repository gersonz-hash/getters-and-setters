package gettersAndSetters;

public class cuentaConPin {
	private String titular;
	private double saldo;
	private int pin;
	
	public String getTitular() {
		return titular;
	}
	public void setTitular(String titular) {
		this.titular = titular;
	}
	public Double getSaldo() {
		return saldo;
	}
	public void setSaldo(Double saldo) {
		this.saldo = saldo;
	}
	public int getPin() {
		return pin;
	}
	public void setPin(int pin) {
		this.pin = pin;
	}
	public void retirar(double monto, int pinIngresado) {
		if(this.pin==pinIngresado) {
			
			if(monto<=saldo) {
				saldo =saldo-monto;
				System.out.println("Retiro exitoso. Nuevo saldo: "+saldo);
			}else {
				System.out.println("Saldo insuficiente");
			}
			
		}else {
			System.out.println("Pin incorrecto ");
		}
	}
	
	
}
