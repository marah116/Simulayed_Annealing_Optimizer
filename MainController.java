package application;

import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;

public class MainController {

	@FXML
	private LineChart<Number, Number> convergenceChart;

	@FXML
	private Label bestValueLabel;

	@FXML
	public void initialize() {
		// Initialize chart styling
		convergenceChart.setStyle("-fx-background-color: white; -fx-border-radius: 5;");
	}

	@FXML
	public void onStartClicked() {
		convergenceChart.getData().clear();
		XYChart.Series<Number, Number> series = new XYChart.Series<>();
		series.setName("Energy Value");

		SimulatedAnnealingRastrigin.Result result = SimulatedAnnealingRastrigin.runOptimization(series);
		convergenceChart.getData().add(series);

		bestValueLabel.setText(String.format("%.6f", result.bestEnergy));
		bestValueLabel.setStyle("-fx-text-fill: #2d3747; -fx-font-weight: bold;");
	}
}