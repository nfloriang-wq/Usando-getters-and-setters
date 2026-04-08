package gett_and_sett;

public class Producto_Con_Validaciones {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	
	private String codigo;
    private String nombre;
    private double precio;
    private int stock;

    

    public Producto_Con_Validaciones(String codigo, String nombre, double precio, int stock) {
		super();
		this.codigo = codigo;
		this.nombre = nombre;
		
		
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		if (precio > 0) {
			this.precio = precio;
		} else {
			System.out.println("El precio de " + nombre + " debe ser mayor a 0 sino se asignara otro precio");
			this.precio = 1;
		}
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		if (stock >= 0) {
			this.stock = stock;
		} else {
			System.out.println("el precio de stock no puede ser negativo");
			this.stock = 0;
		}
	}
	
	public void Ventas(int cantidad) {
		if (cantidad >= stock) {
			stock -= cantidad;
		} else {
			System.out.println("No hay suficiente stock para poder vender " + cantidad + " de " + nombre);
		}
	}

	public void aplicarDescuento(double porcentaje) {
        double descuento = precio * (porcentaje / 100);
        precio = precio - descuento;
        System.out.println("Descuento del " + porcentaje + "% aplicado a: " + nombre);
    }

    public void mostrar() {
        System.out.println("Cod: " + codigo + " | " + nombre + "Stock: " + stock + " | Precio final: Q" + precio);
    }
}
