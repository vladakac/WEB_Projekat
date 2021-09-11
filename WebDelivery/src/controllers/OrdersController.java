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

import beans.Deliverer;
import beans.Order;

public class OrdersController {
	
	public OrdersController() {
		
	}
	
	DeliverersController deliverers = new DeliverersController();
	
	public void addOrder(Order order) throws JsonIOException, IOException {
		
		List<Order> allOrders = readAllOrders();
		Order orderToWrite = new Order(allOrders.size()+1, order.getArticles(), order.getRestaurant(), new Date(), order.getPriceOverall(), order.getCustomerId(), order.getStatus());	
		
		allOrders.add(orderToWrite);		
		
		saveAllOrders(allOrders);		
	}
	
	public List<Order> readAllOrders() throws FileNotFoundException{
		
		List<Order> orders = new ArrayList<Order>();		
		String path = "data/orders.json";
		Type listType = new TypeToken<ArrayList<Order>>(){}.getType();
		BufferedReader reader = new BufferedReader(new FileReader(path));		
		orders = new Gson().fromJson(reader, listType);		
		
		return orders;
	}
	
	public void saveAllOrders(List<Order> allOrders) throws IOException {
		
		Gson gson = new GsonBuilder().setPrettyPrinting().create();	
		FileWriter writer = new FileWriter("data/orders.json");
		gson.toJson(allOrders, writer);
		writer.flush();
		writer.close();
		
	}
	
	public List<Order> ordersOfCustomer(String id) throws FileNotFoundException{
		
		List<Order> allOrders = readAllOrders();
		List<Order> ordersToSend = new ArrayList<Order>();
		for(Order o : allOrders) {
			if(Integer.toString(o.getCustomerId()).equals(id)) {
				ordersToSend.add(o);
			}
		}
		return ordersToSend;
	}
	
	public List<Order> ordersOfManagers(String id) throws FileNotFoundException{
		
		List<Order> allOrders = readAllOrders();
		List<Order> ordersToSend = new ArrayList<Order>();
		for(Order o : allOrders) {
			if(Integer.toString(o.getRestaurant().getRestaurantId()).equals(id)) {
				ordersToSend.add(o);
			}
		}
		
		return ordersToSend;
	}
	
public List<Order> ordersOfDeliverer(String username) throws FileNotFoundException{
		
		List<Order> allOrders = readAllOrders();
		List<Order> ordersToSend = new ArrayList<Order>();
		
		Deliverer d = deliverers.findDeliverer(username);
		List<String> ordersOfDeliverer = new ArrayList<String>();
		ordersOfDeliverer = d.ordersToDeliver;
		for(Order o : allOrders) {
			for(String s : ordersOfDeliverer) {
				if(o.getStatus().equals("WAITING_FOR_DELIVERER") ||
						(o.getStatus().equals("IN_TRANSPORT") && Integer.toString(o.getOrderId()).equals(s))) {
					ordersToSend.add(o);
				}
			
			}
		}
		
		return ordersToSend;
	}
	
	public void changeStatus(Order order, String status) {
		
		order.setStatus(status);
	}

}
