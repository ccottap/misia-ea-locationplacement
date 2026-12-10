package es.uma.lcc.caesium.problem.locationplacement.ea;

import java.util.List;

import es.uma.lcc.caesium.ea.operator.variation.VariationFactory;
import es.uma.lcc.caesium.ea.operator.variation.VariationOperator;

/**
 * A user-defined factory for variation operators for Location Placement
 * @author ccottap
 * @version 1.0
 */
public class LocationPlacementFactory extends VariationFactory {

	@Override
	public VariationOperator create (String name, List<String> pars) {
		VariationOperator op = null;
				
		switch (name.toUpperCase()) {
		
		default:
			op = super.create(name, pars);
		}
		
		return op;
	}

}
