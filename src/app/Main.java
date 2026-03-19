package app;

import app.view.ErrorView;
import app.view.FormularioView;
import app.view.ResultadoView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    private Stage stage;
    
    @Override
    public void start(Stage stage) {
    	this.stage=stage;
    	FormularioView formulario =new FormularioView(this);
    	Scene scene =new Scene(formulario,400,300);
    	scene.getStylesheets().add(getClass().getResource("/app/style/style.css").toExternalForm());
    	stage.setScene(scene);
    	stage.setTitle("Plan de ahorro");
        stage.show();
	} 
    public void mostrarResultados(String mensaje) {
    	ResultadoView  resultados=new ResultadoView(this,mensaje);
    	Scene scene =new Scene(resultados,300,300);
    	scene.getStylesheets().add(getClass().getResource("/app/style/style.css").toExternalForm());
    	stage.setScene(scene);
    }
    public void volverFormulario() {
    	FormularioView formulario=new FormularioView(this);
    	Scene scene =new Scene(formulario,300,300);
    	scene.getStylesheets().add(getClass().getResource("/app/style/style.css").toExternalForm());
    	stage.setScene(scene);
	}
    public void mostrarError(String mensaje) {
    	ErrorView errores=new ErrorView(this,mensaje);
    	Scene scene=new Scene(errores,300,300);
    	scene.getStylesheets().add(getClass().getResource("/app/style/style.css").toExternalForm());
    	stage.setScene(scene);
    }
	public static void main(String[] args) {
		launch(args);
		

	}

}
