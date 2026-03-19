package app.view;

import app.Main;
import app.model.PlanAhorro;
import app.service.AhorroService;
import javafx.beans.binding.Bindings;
import javafx.geometry.HPos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class FormularioView extends GridPane{

	public FormularioView(Main main) {
		TextField txtNombre=new TextField();
		TextField txtAhorro=new TextField();
		TextField txtMeses=new TextField();
			
		Label lblVistaPrevia= new Label();
		Button btnCalcular =new Button("Calcular ahorro");
	
		this.setHgap(10);
		this.setVgap(10);
		this.add(new Label("Nombre"),0,0);
		this.add(txtNombre,1,0);
		
		this.add(new Label("Ahorro"),0,1);
		this.add(txtAhorro,1,1);
		
		this.add(new Label("Meses"),0,2);
		this.add(txtMeses,1,2);
		
		this.add(lblVistaPrevia,0,3, 2, 1);
		
		this.add(btnCalcular, 1, 4);
		GridPane.setHalignment(lblVistaPrevia, HPos.CENTER);
		lblVistaPrevia.textProperty().bind(Bindings.concat(txtNombre.textProperty()," ahorrara ",txtAhorro.textProperty()," por ",txtMeses.textProperty()," meses"));
		
		btnCalcular.setOnAction(a->{
			try {
				String nombre=txtNombre.getText();
				String ahorro=txtAhorro.getText();
				String meses=txtMeses.getText();
				AhorroService service = new AhorroService();
				PlanAhorro plan=service.crearPlanAhorro(nombre, ahorro, meses);
				double total =service.calcularTotal(plan);
				String mensaje=service.generarMensaje(plan);
				main.mostrarResultados(mensaje);
			}catch(IllegalArgumentException e) {
				main.mostrarError(e.getMessage());
			}
		});

}
}
