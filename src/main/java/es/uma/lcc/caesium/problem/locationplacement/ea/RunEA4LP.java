package es.uma.lcc.caesium.problem.locationplacement.ea;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.List;
import java.util.Locale;

import com.github.cliftonlabs.json_simple.JsonException;
import com.github.cliftonlabs.json_simple.JsonObject;
import com.github.cliftonlabs.json_simple.Jsoner;

import es.uma.lcc.caesium.ea.base.EvolutionaryAlgorithm;
import es.uma.lcc.caesium.ea.config.EAConfiguration;
import es.uma.lcc.caesium.ea.statistics.VarianceDiversity;
import es.uma.lcc.caesium.problem.locationplacement.Coordinates;
import es.uma.lcc.caesium.problem.locationplacement.LocationPlacement;

/**
 * Class for testing the evolutionary algorithm for location placement.
 * @author ccottap
 * @version 1.0
 */
public class RunEA4LP {

	/**
	 * Main method
	 * @param args command-line arguments
	 * @throws FileNotFoundException if configuration file cannot be read 
	 * @throws JsonException if the configuration file is not correctly formatted
	 */
	public static void main(String[] args) throws FileNotFoundException, JsonException {
		if (args.length < 2) {
			System.out.println("Parameters: <algorithm-configuration> <problem-data>");
			System.exit(1);
		}
		
		FileReader reader = new FileReader(args[0] + ".json");
		EAConfiguration conf = new EAConfiguration((JsonObject) Jsoner.deserialize(reader));
		conf.setVariationFactory(new LocationPlacementFactory());
		
		int numruns = conf.getNumRuns();
		System.out.println(conf);
		EvolutionaryAlgorithm myEA = new EvolutionaryAlgorithm(conf);
		
		LocationPlacement lp = new LocationPlacement(args[1] + ".dat");
		System.out.println(lp);
		LocationPlacementObjectiveFunction obj = new LocationPlacementObjectiveFunction(lp);
		myEA.setObjectiveFunction(obj);
		myEA.getStatistics().setDiversityMeasure(new VarianceDiversity());

		int bestRun = 0;
		double best = Double.POSITIVE_INFINITY;
		List<Coordinates> bestSol = null;
		for (int i=0; i<numruns; i++) {
			myEA.run();
			double currbest = myEA.getStatistics().getBest(i).getFitness();
			if (currbest < best) {
				best = currbest;
				bestRun = i;
				bestSol = obj.getCoordinates(myEA.getStatistics().getBest(i).getGenome());
			}
			System.out.println ("Run " + i + ": " + 
								String.format(Locale.US, "%.2f", myEA.getStatistics().getTime(i)) + "s\t" +
								myEA.getStatistics().getBest(i).getFitness());
		}
		PrintWriter file = new PrintWriter(args[0] + "-stats-" + args[1] + ".json");
		file.print(myEA.getStatistics().toJSON().toJson());
		file.close();
		
		System.out.println("Best placement found in run #" + bestRun + " (score = " + best + "):");
		PrintWriter sol = new PrintWriter(args[0] + "-sol-" + args[1] + ".txt");
		for (Coordinates c : bestSol) {
			sol.println(c.x() + " " + c.y());
		}
		sol.close();
		
	}
	
	
	
	

}
