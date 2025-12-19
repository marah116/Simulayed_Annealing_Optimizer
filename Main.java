package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
	@Override
	public void start(Stage primaryStage) throws Exception {
		Parent root = FXMLLoader.load(getClass().getResource("/application/main_view.fxml"));
		primaryStage.setTitle("Simulated Annealing Optimizer");

		Scene scene = new Scene(root, 1000, 700);
		scene.getStylesheets().add(getClass().getResource("/application/application.css").toExternalForm());

		primaryStage.setScene(scene);
		primaryStage.setMinWidth(900);
		primaryStage.setMinHeight(650);
		primaryStage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}
}