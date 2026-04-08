package gett_and_sett;

public class Jugador {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	private String nombre;
	private int puntajeActual;
	private int puntajeMaximo;
	public Jugador(String nombre) {
		super();
		this.nombre = nombre;
		this.puntajeActual = 0;
		this.puntajeMaximo = 0;
	}
	
	public void actualizarPuntaje(int nuevoPuntaje) {
		if (nuevoPuntaje >= 0) {
			this.puntajeActual = nuevoPuntaje;
			System.out.println("Se actualizo el puntaje " + puntajeActual);
			
			if (puntajeActual > this.puntajeMaximo) {
				this.puntajeMaximo = this.puntajeActual;
				System.out.println("FELICIDADES " + nombre + " has superado tu puntaje maximo");
			}
		} else {
			System.out.println("Ha ocurrido un error en el puntaje, el puntaje debe ser positivo");
		}
	}
	
	public void mostrarDatos() {
		System.out.println("Juador " + nombre);
		System.out.println("Puntaje actual " + puntajeActual);
		System.out.println("Mayor puntaje obtenido " + puntajeMaximo);
	}

	public int getPuntajeActual() {
		return puntajeActual;
	}

	public void setPuntajeActual(int puntajeActual) {
		this.puntajeActual = puntajeActual;
	}

	public int getPuntajeMaximo() {
		return puntajeMaximo;
	}

	public void setPuntajeMaximo(int puntajeMaximo) {
		this.puntajeMaximo = puntajeMaximo;
	}
}
