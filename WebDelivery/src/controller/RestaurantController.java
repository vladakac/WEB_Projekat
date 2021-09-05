package controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.StringTokenizer;



import beans.Restaurant;

public class RestaurantController {

	private HashMap<String, Restaurant> restaurants = new HashMap<String, Restaurant>();
	private ArrayList<Restaurant> restaurantList = new ArrayList<Restaurant>();
	
	public RestaurantController() {
		this(".");
	}
	
	public RestaurantController(String path) {
		BufferedReader in = null;
		try {
			File file = new File(path + "/restaurants.txt");
			System.out.println(file.getCanonicalPath());
			in = new BufferedReader(new FileReader(file));
			readProducts(in);
		} catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			if ( in != null ) {
				try {
					in.close();
				}
				catch (Exception e) { }
			}
		}
	}

	/**
	 * Cita proizvode iz datoteke i smesta ih u asocijativnu listu proizvoda.
	 * Kljuc je id proizvoda.
	 */
	private void readProducts(BufferedReader in) {
		String line, id = "", name = "", type="", status = "", location="";
		StringTokenizer st;
		try {
			while ((line = in.readLine()) != null) {
				line = line.trim();
				if (line.equals("") || line.indexOf('#') == 0)
					continue;
				st = new StringTokenizer(line, ";");
				while (st.hasMoreTokens()) {
					id = st.nextToken().trim();
					name = st.nextToken().trim();
					type = st.nextToken().trim();
					status = st.nextToken().trim();
					location = st.nextToken().trim();
				}
				Restaurant restaurant = new Restaurant(Integer.parseInt(id), name, type, status, Integer.parseInt(location));
				
				restaurants.put(id, restaurant);
				restaurantList.add(restaurant);
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

	/** Vraca kolekciju proizvoda. */
	public Collection<Restaurant> values() {
		System.out.println(restaurants.values());
		return restaurants.values();
	}

	/** Vraca kolekciju proizvoda. */
	public Collection<Restaurant> getValues() {
		return restaurants.values();
	}

	/** Vraca proizvod na osnovu njegovog id-a. */
	public Restaurant getRestaurant(String id) {
		return restaurants.get(id);
	}

	/** Vraca listu proizvoda. */
	public ArrayList<Restaurant> getRestaurantList() {
		return restaurantList;
	}
	
	public void addRestaurant(Restaurant restaurant) {
		Integer maxId = -1;
		for (String id : restaurants.keySet()) {
			int idNum =Integer.parseInt(id);
			if (idNum > maxId) {
				maxId = idNum;
			}
		}
		maxId++;
		restaurant.setRestaurantId(maxId);
		this.restaurantList.add(restaurant);
		this.restaurants.put(Integer.toString(restaurant.getRestaurantId()), restaurant);
	}
}

