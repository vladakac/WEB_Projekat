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
import beans.Order;

public class OrdersController {
	
	public OrdersController() {
		
	}
	
	public void addOrder(Order order) throws JsonIOException, IOException {
		
		List<Order> allOrders = readAllOrders();
		Order orderToWrite = new Order(allOrders.size()+1, order.getArticles(), order.getRestaurantId(), new Date(), order.getPriceOverall(), order.getCustomerId(), order.getStatus());	
		
		allOrders.add(orderToWrite);		
		
		saveAllOrders(allOrders);		
	}
	
	public List<Order> readAllOrders() throws FileNotFoundException{
		
		List<Order> orders = new ArrayList<Order>();		
		String path = "data/orders.json";
		Type listType = new TypeToken<ArrayList<Customer>>(){}.getType();
		BufferedReader reader = new BufferedReader(new FileReader(path));		
		orders = new Gson().fromJson(reader, listType);		
		
		return orders;
	}
	
	public void saveAllOrders(List<Order> allOrders) throws IOException {
		
		Gson gson = new GsonBuilder().setPrettyPrinting().setDateFormat("hh:mm aaa").create();	
		FileWriter writer = new FileWriter("data/orders.json");
		gson.toJson(allOrders, writer);
		writer.flush();
		writer.close();
		
	}
	
	public void changeStatus(Order order, String status) {
		
		order.setStatus(status);
	}

}
