package gett_and_sett;

public class Reloj {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	private int hora;
	private int minutos;
	private int segundos;
	public Reloj(int hora, int minutos, int segundos) {
		super();
		this.hora = hora;
		this.minutos = minutos;
		this.segundos = segundos;
	}
	public int getHora() {
		return hora;
	}
	public void setHora(int hora) {
		if (hora >= 0 && hora <= 23) {
		this.hora = hora;
		}else {
			System.out.println("Error la hora es invalidad");
			this.hora = 0;
		}
	}
	public int getMinutos() {
		return minutos;
	}
	public void setMinutos(int minutos) {
		if (minutos >= 0  && minutos <=59) {
		this.minutos = minutos;
		} else {
			System.out.println("Error los minutos son invalidos");
			this.minutos = 0;
		}
	}
	public int getSegundos() {
		return segundos;
	}
	public void setSegundos(int segundos) {
		if (segundos >= 0 && segundos <= 59) {
		this.segundos = segundos;
		} else {
			System.out.println("Error los segundo son invalidos");
			this.segundos = 0;
		}
	}
	
	public String formatoHora() {
		return String.format("%02d:%02d:%02d", hora, minutos, segundos);
	}
	
	public void mostrarHora() {
		System.out.println("Hora " + formatoHora());
	}
}
