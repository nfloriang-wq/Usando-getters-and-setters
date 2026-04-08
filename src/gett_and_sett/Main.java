package gett_and_sett;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Persona();
		
		Producto();
		
		cuentaBancaria();
		
		Cursos();
		
		Estudiante();
		
		Termometro(); 
		
		Reloj();
		
		Contacto();
		
		Jugador();
		
		Factura();

	}
   public static void Persona() {
	   System.out.println("--- Persona encapsulada ---");
	   Persona p1 = new Persona("Miguel", "Florian", 18);
	   
	   System.out.println("Validar datos");
	   p1.setEdad(0);
	   
	   System.out.println("--- Resumen de datos ingresados ---");
	   System.out.println("Su nombre es " + p1.getNombre());
	   System.out.println("Apellido " + p1.getApellido());
	   System.out.println("Su edad es " + p1.getEdad());
	   
	   p1.mostrar();
	   System.out.println("\n");
   }
   public static void Producto() {
	   System.out.println("--- Producto con Validaciones ---");
	   Producto_Con_Validaciones p1 = new Producto_Con_Validaciones("H11", "Laptop Dell", 5000, 0);
	   Producto_Con_Validaciones p2 = new Producto_Con_Validaciones("S21", "Reloj", -5.0, -2);
	   
	   p1.mostrar();
	   p2.mostrar();
	   
	   p1.Ventas(5);
	   p2.Ventas(11);
	   
	   p1.mostrar();
	   p2.mostrar();
	   System.out.println("\n");
   }
   
  public static void cuentaBancaria() {
	  System.out.println("--- Cuenta con Pin ---");
	  cuentaPin miCuenta = new cuentaPin("Miguel Gudiel", 5000.00, 1021);
	  
	  System.out.println("Pruebas de funcionamiento");
	  
	  System.out.println("--- Pruba no.1 ---");
	  miCuenta.retirar(250, 1234);
	  
	  System.out.println("--- Pruba no.2 ---");
	  miCuenta.retirar(5001, 1021);
	  
	  System.out.println("--- Pruba no.3 ---");
	  miCuenta.retirar(500, 1021);
	  System.out.println("\n");
  }
  
  public static void Cursos() {
	  System.out.println("--- Curso y Calificaciones ---");
	  cursoCalificaciones c1 = new cursoCalificaciones("Programacion l", 65,  80,  87);
	  cursoCalificaciones c2 = new cursoCalificaciones("Programacion l", 62,  70,  89);
	  cursoCalificaciones c3 = new cursoCalificaciones("Programacion l", 50,  56,  70);
	  
	  System.out.println("--- Resultado de Promedio de cursos ---");
	  c1.mostrarResultados();
	  c2.mostrarResultados();
	  c3.mostrarResultados();
	  System.out.println("\n");
  }
  
  public static void Estudiante() {
	  System.out.println("--- Estudiante y Beca ---");
	  Estudiante E1 = new Estudiante("102185", "Miguel Florian", 80);
	  Estudiante E2 = new Estudiante("149117", "Alvaro Granados", 89);
	  
	  System.out.println("--- Resultados ---");
	  E1.mostrarInfo();
	  E2.mostrarInfo();
	  System.out.println("\n");
  }
  
  public static void Termometro() {
	  System.out.println("--- Termometro inteligente ---");
	  Termometro t1 = new Termometro(34.0);
	  
	  Termometro t2 = new Termometro(75.0);
	  
	  System.out.println("--- Resultado de temperaturas ---");
	  t1.mostrarTemperatura();
	  t2.mostrarTemperatura();
	  System.out.println("\n");
  }
  
  public static void Reloj() {
	  System.out.println("--- Reloj con Formato ---");
	  Reloj R1 = new Reloj(17, 50, 35);
	  Reloj R2 = new Reloj(22, 59, 10);
	  Reloj R3 = new Reloj(24, 00, 60);
	  
	  System.out.println("--- Resultado de Horas ---");
	  R1.mostrarHora();
	  R2.mostrarHora();
	  R3.mostrarHora();
	  System.out.println("\n");
  }
  
  public static void Contacto() {
	  System.out.println("--- Contacto con telefono ---");
	  Contacto c1 = new Contacto("Miguel Gudiel", "40969455", "miguel@gmail.com.gt");

      
      Contacto c2 = new Contacto("Pablo Peñate", "123456", "pablop64@.com.gt");

      System.out.println("--- Verificando de datos ---");
      c1.mostrarContacto();
      c2.mostrarContacto();
      System.out.println("\n");
  }
  
  public static void Jugador() {
	  System.out.println("--- Juego con puntaje maximo ---");
	  Jugador j1 = new Jugador ("FG_Miguel");
	  
	  System.out.println("--- Primer partida ---");
	  j1.actualizarPuntaje(210);
	  j1.mostrarDatos();
	  
	  System.out.println("--- Segunda partida ---");
	  j1.actualizarPuntaje(400);
	  j1.mostrarDatos();
	  
	  System.out.println("--- Tercer partida ---");
	  j1.actualizarPuntaje(-25);
	  j1.mostrarDatos();
	  System.out.println("\n");
  }
  
  public static void Factura() {
	  System.out.println("--- Factura con total ---");
	  Factura f1 = new Factura("9876", "Hidratantes", 5, 10);
	  Factura f2 = new Factura("7654", "bolsa de pan", 2, 20);
	  Factura f3 = new Factura("3211", "Teclado", 1, 150);
	  
	  System.out.println("--- Listado de facturas ---");
	  f1.mostrarFactura();
	  f2.mostrarFactura();
	  f3.mostrarFactura();
  }
   
}
 