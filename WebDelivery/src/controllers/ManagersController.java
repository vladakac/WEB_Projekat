package controllers;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonIOException;
import com.google.gson.reflect.TypeToken;

import beans.Manager;
import beans.Restaurant;
import beans.User;

public class ManagersController {
	
	public static RestaurantController restaurants = new RestaurantController();
	
	public ManagersController() {
		
	}
	
	public void addManager(Manager manager) throws JsonIOException, IOException {
		
		List<Manager> allManagers = readAllManagers();
		Manager managerToWrite = new Manager(allManagers.size()+1, manager.username, manager.password, manager.firstName, manager.lastName, manager.gender, null, "manager", manager.restaurantId);	
		allManagers.add(managerToWrite);		
		
		saveAllManagers(allManagers);		
	}
	
	public List<Manager> readAllManagers() throws FileNotFoundException{
		
		List<Manager> managers = new ArrayList<Manager>();		
		String path = "data/managers.json";
		Type listType = new TypeToken<ArrayList<Manager>>(){}.getType();
		BufferedReader reader = new BufferedReader(new FileReader(path));		
		managers = new Gson().fromJson(reader, listType);		
		
		return managers;
	}
	
	public List<Manager> getFreeManagers() throws FileNotFoundException, ParseException {
		
		boolean freeManager = true;
		List<Manager> managersToSend = new ArrayList<Manager>();
		List<Restaurant> allRestaurants = restaurants.readAllRestaurants();
		List<Manager> managers = new ArrayList<Manager>();
		managers = readAllManagers();
		for(Manager m : managers) {
			for(Restaurant r : allRestaurants) {
				freeManager = true;
				//System.out.println(m.getUserId());
				if(Integer.toString(m.getUserId()).equals(r.getManagerId())) {
					freeManager = false;
					//System.out.println("Manager: " + m.getUserId() + " Restaurant manager: " + r.getManagerId());
					break;
				}
			}
			if(freeManager) {
				managersToSend.add(m);
			}
		}
		//System.out.println(managersToSend);
		return managersToSend;
	}

	public boolean checkIsUsernameAvailable(String username) throws FileNotFoundException {
		List<Manager> allManagers = readAllManagers();
		boolean isAvailable = true;
		for(Manager m : allManagers) {
			if(m.username.equals(username)) {
				isAvailable = false;	
				break;
			}
		}
		
		return isAvailable;
	}
	
	public Manager findManagerOnLogin(String username, String password) throws FileNotFoundException {
		Manager ret = new Manager();
		for (Manager manager : readAllManagers()) {
			if (manager.username.equals(username) && manager.password.equals(password)) { //pronasao je korisnika
				System.out.println("Nasao managera");
				ret = manager;
			}
				
		}
		return ret;		
	}
	
	public Manager findManager(String username) throws FileNotFoundException {
		Manager ret = new Manager();
		for (Manager manager : readAllManagers()) {
			if (manager.username.equals(username)){ //pronasao je korisnika				
				ret = manager;
			}				
		}
		return ret;	
	}
	
	public Manager findManagerById(String id) throws FileNotFoundException {
		Manager ret = new Manager();
		for (Manager manager : readAllManagers()) {
			if (Integer.toString(manager.getUserId()).equals(id)){ //pronasao je korisnika				
				ret = manager;
			}				
		}
		return ret;	
	}

	public void editManager(Manager manager) throws IOException {
		List<Manager> managers = readAllManagers();
		for (Manager m : managers) {
			if (m.userId == manager.userId) {
				m.setFirstName(manager.firstName);
				m.setLastName(manager.lastName);
				m.setPassword(manager.password);
				m.restaurantId = manager.restaurantId;
				break;
			}
		}
		
		saveAllManagers(managers);
		System.out.println("Uspesno izmenio i serijalizovao menadzere!");
	}
		
	public void saveAllManagers(List<Manager> allManagers) throws IOException {
		
		Gson gson = new GsonBuilder().setPrettyPrinting().setDateFormat("yyyy-MM-dd").create();	
		FileWriter writer = new FileWriter("data/managers.json");
		gson.toJson(allManagers, writer);
		writer.flush();
		writer.close();
		
	}
}
