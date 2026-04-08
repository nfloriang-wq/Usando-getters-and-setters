package gett_and_sett;

public class cursoCalificaciones {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	private String nombreCurso;
	private int nota1;
	private int nota2;
	private int nota3;
	public cursoCalificaciones(String nombreCurso, int nota1, int nota2, int nota3) {
		super();
		this.nombreCurso = nombreCurso;
		this.nota1 = nota1;
		this.nota2 = nota2;
		this.nota3 = nota3;
	}
	public double getNota1() {
		return nota1;
	}
	public void setNota1(int nota) {
    if (nota >= 0 && nota <= 100) { this.nota1 = nota; } else {
    	System.out.println("La nota es invalida");
    }
	}
	
	public double getNota2() {
		return nota2;
	}
	public void setNota2(int nota) {
		if (nota >= 0 && nota <= 100) {this.nota2 = nota; } else {
			System.out.println("La nota es invalida");
		}
	}
	public double getNota3() {
		return nota3;
	}
	public void setNota3(int nota) {
		if (nota >=0 && nota <= 100) {this.nota3 = nota;} else {
			System.out.println("La nota es invalida");
		}
	}
	
	public double Promedio() {
		return (nota1 + nota2 + nota3) / 3;
	}
	
	public String Estado() {
		if (Promedio() >= 61) {
			return "Aprobado";
		} else {
			return "Reprobado";
		}
	}
	public void mostrarResultados() {
		System.out.println("--- Resultados ---");
		System.out.println("Notas: (" + nota1 + ", " + nota2 + ", " + nota3 + ")");
		System.out.println("Promedio: " + Promedio());
		System.out.println("Estado: " + Estado());
	}
	
}
