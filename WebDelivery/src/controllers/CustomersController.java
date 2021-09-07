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
		Customer customerToWrite = new Customer(allCustomers.size()+1, customer.username, customer.password, "", "", "N/A", new Date(), "customer");	
		allCustomers.add(customerToWrite);		
		
		Gson gson = new GsonBuilder().setPrettyPrinting().setDateFormat("yyyy-MM-dd").create();	
		FileWriter writer = new FileWriter("data/customers.json");
		gson.toJson(allCustomers, writer);
		writer.flush();
		writer.close();
		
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

}
