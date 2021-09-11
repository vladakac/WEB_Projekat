package controllers;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;

import beans.Location;
import beans.Manager;
import beans.Restaurant;

public class RestaurantController {

	public static ManagersController managers = new ManagersController();
	
	public void addRestaurant(Restaurant restaurant) throws JsonIOException, IOException, ParseException {

		List<Restaurant> allRestaurants = readAllRestaurants();
		Restaurant restaurantToWrite = new Restaurant(allRestaurants.size() + 1, restaurant.getName(),
				restaurant.getType(), "", restaurant.getManagerId(), new Location(restaurant.getLocation().getAddress(), restaurant.getLocation().getCity(), restaurant.getLocation().getPostalCode(), restaurant.getLocation().getCountry(), restaurant.getLocation().getLatitude(),
				restaurant.getLocation().getLongitude()), restaurant.getOpenTime(), restaurant.getCloseTime(), restaurant.getImageId(), restaurant.getComments());
		allRestaurants.add(restaurantToWrite);

		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		FileWriter writer = new FileWriter("data/restaurants.json");
		gson.toJson(allRestaurants, writer);
		writer.flush();
		writer.close();
	}
	
	public void updateRestaurant(Restaurant novi) throws IOException, ParseException{
		
		List<Restaurant> allRestaurants = readAllRestaurants();
		Manager mng = new Manager();
		
		for(Restaurant stari : allRestaurants) {
			if(stari.getRestaurantId() == novi.getRestaurantId()) {
				stari.setName(novi.getName());
				stari.setType(novi.getType());
				stari.setStatus(novi.getStatus());
				stari.setLocation(novi.getLocation());
				stari.setManagerId(novi.getManagerId());
				stari.setOpenTime(novi.getOpenTime());
				stari.setCloseTime(novi.getCloseTime());
				stari.setArticles(novi.getArticles());
				stari.setComments(novi.getComments());
				stari.setComments(novi.getComments());
				//System.out.println(stari.toString());
				
				mng = managers.findManagerById(stari.getManagerId());
				mng.restaurantId = stari.getRestaurantId();
				managers.editManager(mng);
				break;
			}
		}
		
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		FileWriter writer = new FileWriter("data/restaurants.json");
		gson.toJson(allRestaurants, writer);
		writer.flush();
		writer.close();
		System.out.println("Restaurant updated");
	}
	
	public List<Restaurant> readAllRestaurants() throws FileNotFoundException, ParseException {
		
		List<Restaurant> restaurants = new ArrayList<Restaurant>();
		List<Restaurant> restaurantsToReturn = new ArrayList<Restaurant>();
		
		String path = "data/restaurants.json";
		Type listType = new TypeToken<ArrayList<Restaurant>>() {
		}.getType();
		BufferedReader reader = new BufferedReader(new FileReader(path));
		restaurants = new Gson().fromJson(reader, listType);
		
		restaurantsToReturn = SortOpenFirst(restaurants);
		return restaurantsToReturn;
	}
	
	
	
	public boolean deleteRestaurant (String id) throws IOException, ParseException {
		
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
	
	public Restaurant getRestaurantById(String id) throws JsonSyntaxException, IOException, ParseException {
		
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
		
	public List<Restaurant> SortOpenFirst(List<Restaurant> restaurantsToSort) throws ParseException{
		
		List<Restaurant> restaurantsSorted = new ArrayList<Restaurant>();
		
		//Postavljanje statusa restorana na osnovu vremena
		for(Restaurant r : restaurantsToSort) {
			String open = r.getOpenTime();
		    Date time1 = new SimpleDateFormat("HH:mm").parse(open);
		    Calendar calendar1 = Calendar.getInstance();
		    calendar1.setTime(time1);
		    calendar1.add(Calendar.DATE, 1);

		    String close = r.getCloseTime();
		    Date time2 = new SimpleDateFormat("HH:mm").parse(close);
		    Calendar calendar2 = Calendar.getInstance();
		    calendar2.setTime(time2);
		    calendar2.add(Calendar.DATE, 1);

		    DateFormat df = new SimpleDateFormat("HH:mm");
		    Date today = Calendar.getInstance().getTime();  
		    String reportDate = df.format(today);
		    Date d = new SimpleDateFormat("HH:mm").parse(reportDate);
		    Calendar calendar3 = Calendar.getInstance();
		    calendar3.setTime(d);
		    calendar3.add(Calendar.DATE, 1);

		    Date x = calendar3.getTime();
		    if (x.after(calendar1.getTime()) && x.before(calendar2.getTime())) {
		       	r.setStatus("Otvoren");
		    }
		    else {
		    	r.setStatus("Zatvoren");
		    }
		}
		
		//Sortiranje - prvo otvoreni pa zatvoreni
		for(Restaurant r : restaurantsToSort) {
			if(r.getStatus().equals("Otvoren")) {
				restaurantsSorted.add(r);
			}	
		}
		for(Restaurant r : restaurantsToSort) {
			if(r.getStatus().equals("Zatvoren")) {
				restaurantsSorted.add(r);
			}
		}
		return restaurantsSorted;
	}

	public Restaurant findRestaurant(int id) throws FileNotFoundException, ParseException {
		List<Restaurant> restaurants = readAllRestaurants();
		Restaurant ret = new Restaurant();
		for (Restaurant r : restaurants) {
			if (r.getRestaurantId() == id) 
				ret = r;
				
		}
		return ret;		
	}
		
	
}
