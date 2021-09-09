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

import beans.Administrator;
import beans.Customer;
import beans.Deliverer;
import beans.Manager;
import beans.User;
import controllers.AdministratorsController;
import controllers.CustomersController;
import controllers.DeliverersController;
import controllers.ManagersController;
import spark.Request;
import spark.Session;

public class SparkMain {

	private static Gson g = new Gson();
	private static CustomersController customersController = new CustomersController();
	private static AdministratorsController administratorsController = new AdministratorsController();
	private static ManagersController managersController = new ManagersController();
	private static DeliverersController deliverersController = new DeliverersController();

	public static void main(String[] args) throws Exception {
		port(8081);
		
		staticFiles.externalLocation(new File("./static").getCanonicalPath()); 
		
		get("/", (req, res) -> {
			return "Works";
		});
		
		post("/register", (req, res)-> {
			String strReq = req.body();
			Gson gsonReg = new GsonBuilder().create();
			User user = gsonReg.fromJson(strReq, User.class);
			
			if(user.role.equals("customer")){
				Customer customer = gsonReg.fromJson(strReq, Customer.class);
				customersController.addCustomer(customer);
			}
			else if (user.role.equals("manager")) {
				Manager manager = gsonReg.fromJson(strReq, Manager.class);
				managersController.addManager(manager);
			}
			else
			{
				Deliverer deliverer = gsonReg.fromJson(strReq, Deliverer.class);
				deliverersController.addDeliverer(deliverer);
			}
						
			return true;
			
		});
		
		get("/register/checkUsername", (req, res) -> {
			
			String username = req.queryParams("username");
			String roleReg = req.queryParams("roleReg");
			boolean isAvailable = true;
			
			if(roleReg.equals("customer")){
				isAvailable = customersController.checkIsUsernameAvailable(username);
			}
			else if (roleReg.equals("manager")) {
				isAvailable = managersController.checkIsUsernameAvailable(username);
				
			}
			else { //Deliverer
				isAvailable = deliverersController.checkIsUsernameAvailable(username);
			}
			
			return isAvailable;
		});
		
		post("/login", (req, res) -> {
			String username = req.queryParams("username");
			String password = req.queryParams("password");
			ArrayList<String> response = new ArrayList<String>(); //Vraca korisnika i ulogu
			
			Customer customer = customersController.findCustomerOnLogin(username, password);	
			Administrator admin = administratorsController.findAdministratorOnLogin(username, password);
			Manager manager = managersController.findManagerOnLogin(username, password);
			Deliverer deliverer = deliverersController.findDelivererOnLogin(username, password);
			
			if(!customer.username.equals("")) {
				System.out.println("Loguje se kupac...");
				response.add(username);
				response.add(customer.role);
			}
			else if(!admin.username.equals("")) {
				System.out.println("Loguje se admin...");
				response.add(username);
				response.add(admin.role);
			}
			else if(!manager.username.equals("")) {
				System.out.println("Loguje se manager...");
				response.add(username);
				response.add(manager.role);
				
			}
			else if(!deliverer.username.equals("")) {
				System.out.println("Loguje se dostavljac...");
				response.add(username);
				response.add(deliverer.role);
				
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
			
			System.out.println("ROLE: " + role);
			
			if(role.equals("customer")) {
				user = customersController.findCustomer(username);
			}
			else if (role.equals("admin")) {
				System.out.println("Usao sam u findAdmin...");
				user = administratorsController.findAdministrator(username);
			}
			else if (role.equals("manager")) {
				System.out.println("Usao sam u findManager...");
				user = managersController.findManager(username);				
			}
			else if (role.equals("deliverer")) {
				System.out.println("Usao sam u findDeliverer...");
				user = deliverersController.findDeliverer(username);
			}
			
			System.out.println("Nasao: " + user.getFirstName() + " " + user.getLastName());
			return g.toJson(user);
		});
		
		post("/profile/update", (req, res)-> {
			String strReq = req.body();
			Gson g = new GsonBuilder().create();
			String role = req.queryParams("role");
			
			
			if(role.equals("customer")) {
				Customer customer = g.fromJson(strReq, Customer.class);
				customersController.editCustomer(customer);
			}
			else if (role.equals("admin")) {
				
				Administrator admin = g.fromJson(strReq, Administrator.class);
				administratorsController.editAdministrator(admin);
				
			}
			else if (role.equals("manager")){
				Manager manager = g.fromJson(strReq, Manager.class);
				managersController.editManager(manager);
				
			}
			else {
				
				Deliverer deliverer = g.fromJson(strReq, Deliverer.class);
				deliverersController.editDeliverer(deliverer);								
			}
						
			return true;
			
		});
	
	}
}
