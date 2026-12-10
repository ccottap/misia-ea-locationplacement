package es.uma.lcc.caesium.problem.locationplacement;

/**
 * Coordinates on a 2D plane
 * @param x the x coordinate
 * @param y the y coordinate
 * @author ccottap
 * @version 1.0
 */
public record Coordinates(double x, double y) {
	/**
	 * Creates a new Coordinates object with the given x and y values
	 * @param x the x coordinate
	 * @param y the y coordinate
	 * @throws IllegalArgumentException if x or y are negative
	 */
	public Coordinates {
		if (x < 0 || y < 0) {
			throw new IllegalArgumentException("Coordinates must be non-negative");
		}
	}
	@Override
	public String toString() {
		return "(" + x + ", " + y + ")";
	}
	/**
	 * Calculates the Euclidean distance to another Coordinates object
	 * @param other the other Coordinates object
	 * @return the Euclidean distance to the other Coordinates object
	 */
	public double distanceTo(Coordinates other) {
		return Math.sqrt(Math.pow(this.x - other.x, 2) + Math.pow(this.y - other.y, 2));
	}
}
