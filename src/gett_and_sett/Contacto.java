package gett_and_sett;

public class Contacto {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	private String nombre;
	private String numero;
	private String email;
	public Contacto(String nombre, String numero, String email) {
		super();
		this.nombre = nombre;
		this.numero = numero;
		this.email = email;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getNumero() {
		return numero;
	}
	public void setNumero(String numero) {
		if (numero.length() == 8) { 
		this.numero = numero;
		} else {
			System.out.println("El numero de telefono es invalido");
			this.numero = "00000000";
		}
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		if (email .contains("@")) {
		this.email = email;
		} else {
			System.out.println("El email es invalido");
			this.email = "no tienes email";
		}
	}
	
	public void mostrarContacto() {
        System.out.println("--- Información de Contacto ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Teléfono: " + numero);
        System.out.println("Email: " + email);
        System.out.println("-------------------------------");
    }
	
}
