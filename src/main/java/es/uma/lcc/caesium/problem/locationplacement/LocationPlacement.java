package es.uma.lcc.caesium.problem.locationplacement;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

/**
 * Location Placement problem: given a set of clients on a place, select a number of locations to place facilities 
 * in order to minimize the distance from clients to their closest facility, weighted by client demand.
 * @author ccottap
 * @version 1.0
 */
public class LocationPlacement implements Iterable<Client> {
	/**
	 * the clients
	 */
	private List<Client> clients;
	/**
	 * the number of facilities to place
	 */
	private int numFacilities;
	/**
	 * bounding box of the clients
	 */
	private double maxX, maxY;
	
	/**
	 * Default constructor. Creates an instance with no clients and no facilities to place.
	 */
	public LocationPlacement() {
		clients = new ArrayList<Client>();
		numFacilities = 0;
		maxX = 0;
		maxY = 0;
	}
	
	/**
	 * Creates an instance by reading a file with the clients and the number of facilities to place. The file format is as follows:
	 * The first line contains the number of facilities to place.
	 * Each subsequent line contains a client, with the weight and the coordinates separated by spaces.
	 * @param file the file to read
	 * @throws FileNotFoundException if the file is not found
	 */
	public LocationPlacement(String file) throws FileNotFoundException {
		this();
		Scanner scanner = new Scanner(new File(file));
		scanner.useLocale(java.util.Locale.US); // Ensure dot as decimal separator
		numFacilities = scanner.nextInt();
		while (scanner.hasNext()) {
			double weight = scanner.nextDouble();
			double x = scanner.nextDouble();
			double y = scanner.nextDouble();
			addClient(new Client(weight, new Coordinates(x, y)));
		}
		scanner.close();
	}
	
	/**
	 * Sets the number of facilities to place
	 * @param numFacilities the number of facilities to place
	 * @throws IllegalArgumentException if numFacilities is negative
	 */
	public void setNumFacilities(int numFacilities) {
		if (numFacilities < 0) {
			throw new IllegalArgumentException("Number of facilities must be non-negative");
		}
		this.numFacilities = numFacilities;
	}
	
	/**
	 * Returns the number of facilities to place
	 * @return the number of facilities to place
	 */
	public int getNumFacilities() {
		return numFacilities;
	}
	
	/**
	 * Adds a client to the instance
	 * @param client the client to add
	 * @throws IllegalArgumentException if client is null
	 */
	public void addClient(Client client) {
		if (client == null) {
			throw new IllegalArgumentException("Client cannot be null");
		}
		clients.add(client);
		maxX = Math.max(maxX, client.coordinates().x());
		maxY = Math.max(maxY, client.coordinates().y());
	}

	@Override
	public Iterator<Client> iterator() {
		return new Iterator<Client>() {
			private int index = 0;
			@Override
			public boolean hasNext() {
				return index < clients.size();
			}
			@Override
			public Client next() {
				return clients.get(index++);
			}
		};
	}
	
	/**
	 * Returns the number of clients in the instance
	 * @return the number of clients in the instance
	 */
	public int getNumClients() {
		return clients.size();
	}
	
	/**
	 * Returns the client at the given index
	 * @param index the index of the client
	 * @return the client at the given index
	 * @throws IndexOutOfBoundsException if index is out of bounds
	 */
	public Client getClient(int index) {
		if (index < 0 || index >= clients.size()) {
			throw new IndexOutOfBoundsException("Index out of bounds");
		}
		return clients.get(index);
	}
	
	
	/**
	 * Returns the maximum x coordinate of the clients
	 * @return the maximum x coordinate of the clients
	 */
	public double getMaxX() {
		return maxX;
	}
	
	/**
	 * Returns the maximum y coordinate of the clients
	 * @return the maximum y coordinate of the clients
	 */
	public double getMaxY() {
		return maxY;
	}
	
	/**
	 * Writes the instance to a file in the same format as the input file
	 * @param file the file to write to
	 * @throws FileNotFoundException if the file cannot be created
	 */
	public void writeToFile(String file) throws FileNotFoundException {
		PrintWriter writer = new PrintWriter(new File(file));
		writer.println(numFacilities);
		for (Client client : clients) {
			writer.println(client.weight() + " " + client.coordinates().x() + " " + client.coordinates().y());
		}
		writer.close();
		
	}
	
	@Override
	public String toString() {
		String s = "LocationPlacement [numFacilities=" + numFacilities;
		for (Client client : clients) {
			s += "\n\t" + client;
		}
		s += "\nmaxX=" + maxX + ", maxY=" + maxY + "]";
		return s;
	}
	
	

}
