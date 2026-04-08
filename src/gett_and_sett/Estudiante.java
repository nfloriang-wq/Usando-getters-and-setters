package gett_and_sett;

public class Estudiante {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	private String carnet;
	private String nombre;
	private int promedio;
	public Estudiante(String carnet, String nombre, int promedio) {
		super();
		this.carnet = carnet;
		this.nombre = nombre;
		this.setPromedio(promedio);
	
	}
	public int getPromedio() {
		return promedio;
	}
	public void setPromedio(int promedio) {
		if (promedio >= 0 && promedio <= 100) {
		this.promedio = promedio;
	}else {
		System.out.println("Ocurrio un error verifique si " + promedio + " es valido");
		this.promedio = 0;
	}
	}
	public boolean esBecado() {
		return this.promedio >= 85;
	}
	
	public void mostrarInfo() {
		System.out.println("No. carnet " + carnet + " Nombre del estudiante " + nombre);
		System.out.println("Su promedio es de " + promedio);
		if (esBecado()) {
		System.out.println("El estudiante aspira a una beca");
	} else {
		System.out.println("El estudiante no aplica para la beca");
	}
	}
}
