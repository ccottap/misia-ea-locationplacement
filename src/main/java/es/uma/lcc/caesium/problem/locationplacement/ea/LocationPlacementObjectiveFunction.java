package es.uma.lcc.caesium.problem.locationplacement.ea;

import java.util.ArrayList;
import java.util.List;

import es.uma.lcc.caesium.ea.base.Genotype;
import es.uma.lcc.caesium.ea.base.Individual;
import es.uma.lcc.caesium.ea.fitness.ContinuousObjectiveFunction;
import es.uma.lcc.caesium.ea.fitness.OptimizationSense;
import es.uma.lcc.caesium.problem.locationplacement.Client;
import es.uma.lcc.caesium.problem.locationplacement.Coordinates;
import es.uma.lcc.caesium.problem.locationplacement.LocationPlacement;

/**
 * Objective function for the Location Placement Problem. Solutions are represented as 
 * a vector of 2n floating-point values, each pair representing the coordinates of a facility.
 * @author ccottap
 * @version 1.0
 */
public class LocationPlacementObjectiveFunction extends ContinuousObjectiveFunction {
	/**
	 * the Location Placement problem instance
	 */
	private LocationPlacement lp;

	/**
	 * Basic constructor of the objective function
	 * @param lp the Location Placement problem instance
	 */
	public LocationPlacementObjectiveFunction(LocationPlacement lp) {
		super(getNumberOfVariables(lp));
		this.lp = lp;
		
		// --------------------------------------------------------------
		// TODO: define the range of each variable
		// --------------------------------------------------------------
		
	}

	/**
	 * Returns the number of variables to be optimized
	 * @param lvt the data to fit
	 * @return the number of parameters
	 */
	private static int getNumberOfVariables(LocationPlacement lp) {
		// --------------------------------------------------------------
		// TODO: compute and return the number of parameters
		// --------------------------------------------------------------
		return 0;
	}

	@Override
	protected double _evaluate(Individual ind) {
		Genotype g = ind.getGenome();		
		double score = 0.0;
		
		// --------------------------------------------------------------
		// TODO: compute score as the sum of the weighted distances from 
		// each client to its closest facility
		// --------------------------------------------------------------
		
		return score;
	}

	@Override
	public OptimizationSense getOptimizationSense() {
		return OptimizationSense.MINIMIZATION;
	}

	/**
	 * Returns the coordinates of the facilities represented by the given genotype
	 * @param g the genotype representing the solution
	 * @return a list of Coordinates representing the facilities
	 */
	public List<Coordinates> getCoordinates(Genotype g) {
		List<Coordinates> coordinates = new ArrayList<Coordinates>();

		// --------------------------------------------------------------
		// TODO: compute the coordinates stored in the genotype 
		// --------------------------------------------------------------
		
		return coordinates;
	}

}
