package app.service;
import app.model.PlanAhorro;
public class AhorroService {
	public PlanAhorro crearPlanAhorro(String nombre,String ahorroTexto,String mesesTexto) {
		if(nombre.isBlank()) {
			throw new IllegalArgumentException("El nombre no puede estar vacio");
		}
		double ahorroMensual;
		try {
			ahorroMensual=Double.parseDouble(ahorroTexto);
		}catch(NumberFormatException e) {
			throw new IllegalArgumentException("Error. Solo puede ingresar numeros");
			
		}
		
		int meses;
		try {
			meses=Integer.parseInt(mesesTexto);
		}catch(NumberFormatException e) {
			throw new IllegalArgumentException("Error. Solo puede ingresar numeros");
		}
		if(ahorroMensual<=0) {
			throw new IllegalArgumentException("El ahorro mensual debe ser mayor a 0");
		}
		if(meses<1||meses>120) {
			throw new IllegalArgumentException("los meses deben estar entre 1 y 120");
		}
		return new PlanAhorro(nombre,ahorroMensual,meses);

	}
	public double calcularTotal(PlanAhorro plan) {
		return plan.getAhorroMensual()*plan.getMeses();
	}
	public String generarMensaje(PlanAhorro plan) {
		return plan.getNombre()+" ahorrará $ "+(int)calcularTotal(plan)+" en "+plan.getMeses()+" meses ";
		//// CASTING: convierte un número a otro tipo de número
		// (int) 1200.0 → 1200  (saca los decimales)
		// No confundir con parseInt que convierte STRING a número
	}

}
