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
import com.google.gson.reflect.TypeToken;

import beans.Deliverer;
import beans.Manager;

public class DeliverersController {
	
	public DeliverersController() {
		
	}
	
public void addDeliverer(Deliverer deliverer) throws JsonIOException, IOException {
		
		List<Deliverer> allDeliverers = readAllDeliverers();
		Deliverer delivererToWrite = new Deliverer(allDeliverers.size()+1, deliverer.username, deliverer.password, deliverer.firstName, deliverer.lastName, deliverer.gender, null, "deliverer", deliverer.ordersToDeliver);	
		allDeliverers.add(delivererToWrite);		
		
		saveAllDeliverers(allDeliverers);		
	}
	
	public List<Deliverer> readAllDeliverers() throws FileNotFoundException{
		
		List<Deliverer> deliverers = new ArrayList<Deliverer>();		
		String path = "data/deliverers.json";
		Type listType = new TypeToken<ArrayList<Deliverer>>(){}.getType();
		BufferedReader reader = new BufferedReader(new FileReader(path));		
		deliverers = new Gson().fromJson(reader, listType);		
		
		return deliverers;
	}

	public boolean checkIsUsernameAvailable(String username) throws FileNotFoundException {
		List<Deliverer> allDeliverers = readAllDeliverers();
		boolean isAvailable = true;
		for(Deliverer d : allDeliverers) {
			if(d.username.equals(username)) {
				isAvailable = false;	
				break;
			}
		}
		
		return isAvailable;
	}
	
	public Deliverer findDelivererOnLogin(String username, String password) throws FileNotFoundException {
		Deliverer ret = new Deliverer();
		for (Deliverer deliverer : readAllDeliverers()) {
			if (deliverer.username.equals(username) && deliverer.password.equals(password)) { //pronasao je korisnika
				System.out.println("Nasao dostavljaca");
				ret = deliverer;
			}
				
		}
		return ret;		
	}
	
	public Deliverer findDeliverer(String username) throws FileNotFoundException {
		Deliverer ret = new Deliverer();
		for (Deliverer deliverer : readAllDeliverers()) {
			if (deliverer.username.equals(username)){ //pronasao je korisnika				
				ret = deliverer;
			}				
		}
		return ret;	
	}

	public void editDeliverer(Deliverer deliverer) throws IOException {
		List<Deliverer> deliverers = readAllDeliverers();
		for (Deliverer d : deliverers) {
			if (d.userId == deliverer.userId) {
				d.setFirstName(deliverer.firstName);
				d.setLastName(deliverer.lastName);
				d.setPassword(deliverer.password);
				break;
			}
		}
		
		saveAllDeliverers(deliverers);
		System.out.println("Uspesno izmenio i serijalizovao dostavljace!");
	}
		
	public void saveAllDeliverers(List<Deliverer> allDeliverers) throws IOException {
		
		Gson gson = new GsonBuilder().setPrettyPrinting().setDateFormat("yyyy-MM-dd").create();	
		FileWriter writer = new FileWriter("data/deliverers.json");
		gson.toJson(allDeliverers, writer);
		writer.flush();
		writer.close();
		
	}

}
