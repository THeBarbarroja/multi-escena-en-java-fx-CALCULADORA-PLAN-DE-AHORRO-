package app.view;
import app.Main;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class ResultadoView extends VBox{
	public ResultadoView(Main main,String mensaje) {
		Label lblResultado=new Label(mensaje);
		Button btnVolver=new Button("volver");
		this.setAlignment(Pos.CENTER);
		this.getChildren().addAll(lblResultado,btnVolver);
		btnVolver.setOnAction(e->{
			main.volverFormulario();
		});
	}
	

}
