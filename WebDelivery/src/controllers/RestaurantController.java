package controllers;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.StringTokenizer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonIOException;
import com.google.gson.reflect.TypeToken;

import beans.Customer;
import beans.Location;
import beans.Restaurant;

public class RestaurantController {

	private HashMap<String, Restaurant> restaurants = new HashMap<String, Restaurant>();
	private ArrayList<Restaurant> restaurantList = new ArrayList<Restaurant>();

	public void addRestaurant(Restaurant restaurant) throws JsonIOException, IOException {

		List<Restaurant> allRestaurants = readAllRestaurants();
		Restaurant restaurantToWrite = new Restaurant(allRestaurants.size() + 1, restaurant.getName(),
				restaurant.getType(), "", new Location(restaurant.getLocation().getAddress(), restaurant.getLocation().getLatitude(),
				restaurant.getLocation().getLongitude()), restaurant.getOpenTime(), restaurant.getCloseTime());
		allRestaurants.add(restaurantToWrite);

		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		FileWriter writer = new FileWriter("data/restaurants.json");
		gson.toJson(allRestaurants, writer);
		writer.flush();
		writer.close();
	}

	public List<Restaurant> readAllRestaurants() throws FileNotFoundException {

		List<Restaurant> restaurants = new ArrayList<Restaurant>();
		String path = "data/restaurants.json";
		Type listType = new TypeToken<ArrayList<Restaurant>>() {
		}.getType();
		BufferedReader reader = new BufferedReader(new FileReader(path));
		restaurants = new Gson().fromJson(reader, listType);

		return restaurants;
	}

	public void addRestaurant1(Restaurant restaurant) {
		Integer maxId = -1;
		for (String id : restaurants.keySet()) {
			int idNum = Integer.parseInt(id);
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
