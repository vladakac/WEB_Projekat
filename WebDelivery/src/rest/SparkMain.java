package rest;

import static spark.Spark.get;
import static spark.Spark.port;
import static spark.Spark.post;
import static spark.Spark.staticFiles;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import beans.Customer;
import beans.User;
import controllers.CustomersController;
import spark.Request;
import spark.Session;

public class SparkMain {

	private static Gson g = new Gson();
	private static CustomersController customersController = new CustomersController();

	public static void main(String[] args) throws Exception {
		port(8081);
		
		staticFiles.externalLocation(new File("./static").getCanonicalPath()); 
		
		get("/", (req, res) -> {
			return "Works";
		});
		
		post("/register", (req, res)-> {
			String strReq = req.body();
			Gson gsonReg = new GsonBuilder().create();
			
			Customer customer = gsonReg.fromJson(strReq, Customer.class);
			customersController.addCustomer(customer);
			
			return true;
			
		});
		
		get("/register/checkUsername", (req, res) -> {

			String username = req.queryParams("username");

			boolean isAvailable = customersController.checkIsUsernameAvailable(username);
			return isAvailable;
		});
		
		post("/login", (req, res) -> {
			String username = req.queryParams("username");
			String password = req.queryParams("password");
			ArrayList<String> response = new ArrayList<String>(); //Vraca korisnika i ulogu
			
			System.out.println("Uneti Podaci: "+ username + " " + password);
			Customer customer = customersController.findCustomerOnLogin(username, password);
			if(!customer.username.equals("")) {
				response.add(username);
				response.add(customer.getRole());
			}
			else {
				response.add(" ");
			}
				
			return g.toJson(response);
					
		});
		
		get("/findUser", (req, res) -> {

			String username = req.queryParams("username");
			String role = req.queryParams("role");
			User user = new User();
			
			if(role.equals("customer")) {
				user = customersController.findCustomer(username);
			}
			
			System.out.println("Nasao: " + user.getFirstName() + " " + user.getLastName());
			return g.toJson(user);
		});
		
		post("/profile/update", (req, res)-> {
			String strReq = req.body();
			Gson gsonReg = new GsonBuilder().create();
			String role = req.queryParams("role");
			
			
			if(role.equals("customer")) {
				Customer customer = gsonReg.fromJson(strReq, Customer.class);
				System.out.println("ID:" + customer.userId);
				customersController.editCustomer(customer);
			}
			else if (role.equals("deliverer")) {
				
			}
			else if (role.equals("manager")){
				
			}
			else {
				
			}
			
			
			
			
			return true;
			
		});
	
	}
}
