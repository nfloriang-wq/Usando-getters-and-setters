package gett_and_sett;

public class Factura {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	private String codigoFactura;
	private String descripcion;
	private int cantidad;
	private double precioUnitario;
	public Factura(String codigoFactura, String descripcion, int cantidad, double precioUnitario) {
		super();
		this.codigoFactura = codigoFactura;
		this.descripcion = descripcion;
		this.cantidad = cantidad;
		this.precioUnitario = precioUnitario;
	}
	
	public String getCodigoFactura() {
		return codigoFactura;
	}
	public void setCodigoFactura(String codigoFactura) {
		this.codigoFactura = codigoFactura;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public int getCantidad() {
		return cantidad;
	}
	public void setCantidad(int cantidad) {
		if (cantidad > 0) {
		this.cantidad = cantidad;
		} else {
			System.out.println("La cantidad deber ser mayor a 0");
			this.cantidad = 1;
		}
	}
	public double getPrecioUnitario() {
		return precioUnitario;
	}
	public void setPrecioUnitario(double precioUnitario) {
		if (precioUnitario < 0) {
		this.precioUnitario = precioUnitario;
		} else {
			System.out.println("El precio debe de ser mayor a 0");
			this.precioUnitario = 1;
		}
	}
	
	public double cacularTotal() {
		return cantidad * precioUnitario;
	}
	
	public void mostrarFactura() {
		System.out.println("Codigo del producto " + codigoFactura);
		System.out.println("Descripcion del producto " + descripcion);
		System.out.println("Cantidad de producto " + cantidad);
		System.out.println("El precio es de " + precioUnitario);
		System.out.println("-----------------------------------------");
		System.out.println("Total a pagar " + cacularTotal());
		System.out.println("-----------------------------------------");
	}
	
	
}
