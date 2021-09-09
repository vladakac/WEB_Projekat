package controllers;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonIOException;
import com.google.gson.reflect.TypeToken;

import beans.Customer;
import beans.User;

public class CustomersController {
	
	public CustomersController() {
		
	}
	
	public void addCustomer(Customer customer) throws JsonIOException, IOException {
		
		List<Customer> allCustomers = readAllCustomers();
		Customer customerToWrite = new Customer(allCustomers.size()+1, customer.username, customer.password, customer.getFirstName(), customer.getLastName(), customer.gender, null, "customer");	
		allCustomers.add(customerToWrite);		
		
		saveAllCustomers(allCustomers);		
		System.out.println("Radi kao");
	}
	
	public List<Customer> readAllCustomers() throws FileNotFoundException{
		
		List<Customer> customers = new ArrayList<Customer>();		
		String path = "data/customers.json";
		Type listType = new TypeToken<ArrayList<Customer>>(){}.getType();
		BufferedReader reader = new BufferedReader(new FileReader(path));		
		customers = new Gson().fromJson(reader, listType);		
		
		System.out.println("Ucitao uspesno");
		return customers;
	}

	public boolean checkIsUsernameAvailable(String username) throws FileNotFoundException {
		List<Customer> allCustomers = readAllCustomers();
		boolean isAvailable = true;
		for(Customer c : allCustomers) {
			if(c.username.equals(username)) {
				isAvailable = false;	
				break;
			}
		}
		
		System.out.println("Username doesn't exist!");
		return isAvailable;
	}
	
	public Customer findCustomerOnLogin(String username, String password) throws FileNotFoundException {
		Customer ret = new Customer();
		for (Customer customer : readAllCustomers()) {
			if (customer.username.equals(username) && customer.password.equals(password)) { //pronasao je korisnika
				System.out.println("Nasao usera");
				ret = customer;
			}
				
		}
		return ret;		
	}
	
	public Customer findCustomer(String username) throws FileNotFoundException {
		Customer ret = new Customer();
		for (Customer customer : readAllCustomers()) {
			if (customer.username.equals(username)){ //pronasao je korisnika				
				ret = customer;
			}				
		}
		return ret;	
	}

	public void editCustomer(Customer customer) throws IOException {
		System.out.println(customer.userId);
		List<Customer> customers = readAllCustomers();
		for (Customer c : customers) {
			if (c.userId == customer.userId) {
				System.out.println("FIRSTNAME: " + customer.getFirstName());
				c.setFirstName(customer.getFirstName());
				c.setLastName(customer.getLastName());
				c.setPassword(customer.getPassword());
				break;
			}
		}
		
		saveAllCustomers(customers);
		System.out.println("Uspesno izmenio i serijalizovao!");
	}
		
	public void saveAllCustomers(List<Customer> allCustomers) throws IOException {
		
		Gson gson = new GsonBuilder().setPrettyPrinting().setDateFormat("yyyy-MM-dd").create();	
		FileWriter writer = new FileWriter("data/customers.json");
		gson.toJson(allCustomers, writer);
		writer.flush();
		writer.close();
		
	}
		
		

}
			

