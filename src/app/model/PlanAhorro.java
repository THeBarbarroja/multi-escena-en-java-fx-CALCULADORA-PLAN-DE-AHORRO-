package app.model;

public class PlanAhorro {
	private String nombre;
	private double ahorroMensual;
	private int meses;
	
	public PlanAhorro(String nombre, double ahorroMensual, int meses) {
		this.nombre = nombre;
		this.ahorroMensual = ahorroMensual;
		this.meses = meses;
	}

	public String getNombre() {
		return nombre;
	}

	public double getAhorroMensual() {
		return ahorroMensual;
	}

	public int getMeses() {
		return meses;
	}
}
