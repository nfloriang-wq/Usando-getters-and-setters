package gett_and_sett;

public class Persona {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	private String nombre;
	private String apellido;
	private int edad;
	
	public Persona(String nombre, String apellido, int edad) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.setEdad(edad);
	}
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		if (edad >= 0) {
		this.edad = edad;
	} else {
		System.out.println("Debe ingresar un numero valido");
		this.edad = 0;
	}
	}

	public void mostrar() {
        System.out.println("Datos: " + nombre + " " + apellido + ", Edad: " + edad);
	}
	
}
