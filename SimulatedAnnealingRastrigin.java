package application;

import javafx.scene.chart.XYChart;
import java.util.Random;

public class SimulatedAnnealingRastrigin {
	static final int DIMENSION = 15;
	static final double LOWER_BOUND = -2.0;
	static final double UPPER_BOUND = 2.0;
	static final double A = 10.0;
	static final int MAX_ITERATIONS = 10000;
	static final Random random = new Random();

	public static class Result {
		public double[] bestSolution;
		public double bestEnergy;

		public Result(double[] bestSolution, double bestEnergy) {
			this.bestSolution = bestSolution;
			this.bestEnergy = bestEnergy;
		}
	}

	public static Result runOptimization(XYChart.Series<Number, Number> chartSeries) {

		double[] currentSolution = randomSolution();
		double currentEnergy = rastrigin(currentSolution);

		double[] bestSolution = currentSolution.clone();
		double bestEnergy = currentEnergy;

		double temperature = 100.0;
		double coolingRate = 0.995;
		int plotInterval = 10;

		for (int i = 0; i < MAX_ITERATIONS; i++) {
			double[] newSolution = perturbSolution(currentSolution);
			double newEnergy = rastrigin(newSolution);

			if (acceptanceProbability(currentEnergy, newEnergy, temperature) > random.nextDouble()) {
				currentSolution = newSolution;
				currentEnergy = newEnergy;

				if (currentEnergy < bestEnergy) {
					bestSolution = currentSolution.clone();
					bestEnergy = currentEnergy;
				}
			}

			temperature *= coolingRate;

			if (i % plotInterval == 0) {
				chartSeries.getData().add(new XYChart.Data<>(i, currentEnergy));
			}
		}

		return new Result(bestSolution, bestEnergy);
	}

	static double[] randomSolution() {
		double[] solution = new double[DIMENSION];
		for (int i = 0; i < DIMENSION; i++) {
			solution[i] = LOWER_BOUND + (UPPER_BOUND - LOWER_BOUND) * random.nextDouble();
		}
		return solution;
	}

	static double rastrigin(double[] x) {
		double sum = A * x.length;
		for (double xi : x) {
			sum += xi * xi - A * Math.cos(2 * Math.PI * xi);
		}
		return sum;
	}

	static double[] perturbSolution(double[] x) {
		double[] newSolution = x.clone();
		int index = random.nextInt(DIMENSION);
		double perturb = (random.nextDouble() * 0.2 - 0.1);

		newSolution[index] += perturb;
		newSolution[index] = Math.max(LOWER_BOUND, Math.min(UPPER_BOUND, newSolution[index]));

		return newSolution;
	}

	static double acceptanceProbability(double oldEnergy, double newEnergy, double temperature) {
		if (newEnergy < oldEnergy) {
			return 1.0;
		}
		return Math.exp((oldEnergy - newEnergy) / temperature);
	}
}