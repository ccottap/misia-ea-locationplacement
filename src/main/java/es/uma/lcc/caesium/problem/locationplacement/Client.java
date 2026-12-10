package es.uma.lcc.caesium.problem.locationplacement;

/**
 * A client on a 2D plane with some coordinates and a weight (demand)
 * @author ccottap
 * @version 1.0
 */
public record Client(double weight, Coordinates coordinates) {
	/**
	 * Creates a new Client object with the given weight and coordinates
	 * @param weight the weight (demand) of the client
	 * @param coordinates the coordinates of the client
	 * @throws IllegalArgumentException if weight is negative
	 */
	public Client {
		if (weight < 0) {
			throw new IllegalArgumentException("Weight must be non-negative");
		}
	}
	@Override
	public String toString() {
		return "Client [weight=" + weight + ", coordinates=" + coordinates + "]";
	}

}
