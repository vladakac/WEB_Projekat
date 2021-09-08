package controllers;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;

import beans.Location;
import beans.Restaurant;

public class RestaurantController {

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
	
	public void updateRestaurant(Restaurant novi) throws IOException{
		
		List<Restaurant> allRestaurants = readAllRestaurants();
		
		for(Restaurant stari : allRestaurants) {
			if(stari.getRestaurantId() == novi.getRestaurantId()) {
				stari.setName(novi.getName());
				stari.setType(novi.getType());
				stari.setStatus(novi.getStatus());
				stari.setLocation(novi.getLocation());
				stari.setManager(novi.getManager());
				stari.setOpenTime(novi.getOpenTime());
				stari.setCloseTime(novi.getCloseTime());
				stari.setArticles(novi.getArticles());
				stari.setComments(novi.getComments());
				System.out.println(stari.toString());
				break;
			}
		}
		
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		FileWriter writer = new FileWriter("data/restaurants.json");
		gson.toJson(allRestaurants, writer);
		writer.flush();
		writer.close();
		System.out.println("Restaurant updated");
		System.out.println(allRestaurants.toString());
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
	
	public boolean deleteRestaurant (String id) throws IOException {
		
		boolean retVal = false;
		List<Restaurant> allRestaurants = readAllRestaurants();
		for(Restaurant r : allRestaurants) {
			if(Integer.toString(r.getRestaurantId()).equals(id)) {
				r.setFlagDeleted(true);
				retVal = true;
				break;
			}
		}
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		FileWriter writer = new FileWriter("data/restaurants.json");
		gson.toJson(allRestaurants, writer);
		writer.flush();
		writer.close();
		System.out.println("Restaurant deleted");
		return retVal;
	}
	
	public Restaurant getRestaurantById(String id) throws JsonSyntaxException, IOException {
		
			Restaurant restaurant = new Restaurant();
			ArrayList<Restaurant> restaurants = (ArrayList<Restaurant>) readAllRestaurants();
			if(restaurants.size() != 0)
			{
				for(Restaurant r : restaurants) {
					if(Integer.toString(r.getRestaurantId()).equals(id)) {
						restaurant = r;
						break;
					}
				}
			}
			//System.out.println(restaurant);
			return restaurant;
		}
		
		
	
}
