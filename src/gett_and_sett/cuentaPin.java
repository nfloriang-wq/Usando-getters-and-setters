package gett_and_sett;

public class cuentaPin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	private String titular;
	private double saldo;
	private int pin;
	public cuentaPin(String titular, double saldo, int pin) {
		this.titular = titular;
		this.saldo = saldo;
		this.pin = pin;
	}
	
	public void retirar(double monto, int pinIngresado) {
		if (pinIngresado == this.pin) {
			
			if (monto > 0 && monto <= saldo) {
				saldo -= monto;
				System.out.println("Retiro de Q"+ monto + " A la cuenta del Titular " + titular);
				System.out.println("Saldo actualizado " + saldo);
			} else {
				System.out.println("El saldo es insuficiente");
			}
		} else {
			System.out.println("El pin es incorrecto");
		}
	}
	public void consultarSaldo(int pinIngresado) {
		if (pinIngresado == this.pin) {
		System.out.println("Titular " + titular + " cuenta con un saldo de " + saldo);
	} else {
		System.out.println("EL Pin ingresado es incorrecto no se puede mostrar el saldo");
	}	
	}
}
