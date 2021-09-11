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
import com.google.gson.reflect.TypeToken;

import beans.Administrator;
import beans.Customer;

public class AdministratorsController {
	
	public List<Administrator> readAllAdministrators() throws FileNotFoundException{
		
		List<Administrator> admins = new ArrayList<Administrator>();		
		String path = "data/admins.json";
		Type listType = new TypeToken<ArrayList<Administrator>>(){}.getType();
		BufferedReader reader = new BufferedReader(new FileReader(path));		
		admins = new Gson().fromJson(reader, listType);		
		
		System.out.println("Ucitao admine uspesno");
		return admins;
	}
	
	public Administrator findAdministratorOnLogin(String username, String password) throws FileNotFoundException {
		Administrator ret = new Administrator();
		for (Administrator admin : readAllAdministrators()) {
			if (admin.username.equals(username) && admin.password.equals(password)) { //pronasao je korisnika
				System.out.println("Nasao admina");
				ret = admin;
			}
				
		}
		return ret;		
	}
	
	public void editAdministrator(Administrator admin) throws IOException {

		List<Administrator> admins = readAllAdministrators();
		for (Administrator a : admins) {
			if (a.userId == admin.userId) {

				a.setFirstName(admin.firstName);
				a.setLastName(admin.lastName);
				a.setPassword(admin.password);
				break;
			}
		}
		
		saveAllAdministrators(admins);
		System.out.println("Uspesno izmenio i serijalizovao admine!");
	}
		
	public void saveAllAdministrators(List<Administrator> allAdministrators) throws IOException {
		
		Gson gson = new GsonBuilder().setPrettyPrinting().setDateFormat("yyyy-MM-dd").create();	
		FileWriter writer = new FileWriter("data/admins.json");
		gson.toJson(allAdministrators, writer);
		writer.flush();
		writer.close();
		
	}
	
	public Administrator findAdministrator(String username) throws FileNotFoundException {
		System.out.println("Trazim admin pod username: " + username);
		Administrator ret = new Administrator();
		for (Administrator admin : readAllAdministrators()) {
			if (admin.username.equals(username)){ //pronasao je korisnika				
				ret = admin;
			}				
		}
		return ret;	
	}
	
	public boolean checkIsUsernameAvailable(String username) throws FileNotFoundException {
		List<Administrator> admins = readAllAdministrators();
		boolean isAvailable = true;
		for(Administrator a : admins) {
			if(a.username.equals(username)) {
				isAvailable = false;	
				break;
			}
		}
		
		return isAvailable;
	}

}
