package gett_and_sett;

public class Termometro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	private double celsius;

    public Termometro(double temperaturaInicial) {
        setCelsius(temperaturaInicial);
    }

    public double getCelsius() {
        return celsius;
    }

    public void setCelsius(double celsius) {
        if (celsius >= -273.15) {
            this.celsius = celsius;
        } else {
            System.out.println("Error si " + celsius + " es menor al cero sera (-273.15°C)");
            this.celsius = -273.15;
        }
    }
    
    public double getFahrenheit() {
        return (celsius * 9 / 5) + 32; 
    }

    public void mostrarTemperatura() {
        System.out.println("------------------------------------");
        System.out.println("Temperatura en Celsius: " + celsius + "°C");
        System.out.println("Temperatura en Fahrenheit: " + getFahrenheit() + "°F");
    }
}