package rest;

import static spark.Spark.delete;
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
import beans.Article;
import beans.Comment;
import beans.Customer;
import beans.Deliverer;
import beans.Location;
import beans.Manager;
import beans.Order;
import beans.Restaurant;
import beans.User;
import controllers.AdministratorsController;
import controllers.ArticleController;
import controllers.CommentController;
import controllers.CustomersController;
import controllers.DeliverersController;
import controllers.ManagersController;
import controllers.OrdersController;
import controllers.ImageController;
import controllers.LocationController;
import controllers.ManagersController;
import controllers.RestaurantController;

public class SparkMain {

	private static RestaurantController restaurants = new RestaurantController();
	private static LocationController locations = new LocationController();
	private static ArticleController articles = new ArticleController();
	private static Gson g = new Gson();
	private static CustomersController customersController = new CustomersController();
	private static AdministratorsController administratorsController = new AdministratorsController();
	private static ManagersController managersController = new ManagersController();
	private static DeliverersController deliverersController = new DeliverersController();
	private static ImageController images = new ImageController();
	private static OrdersController ordersController = new OrdersController();
	private static CommentController comments = new CommentController();
	
	public static void main(String[] args) throws Exception {
		port(8081);

		staticFiles.externalLocation(new File("./static").getCanonicalPath());

		get("/", (req, res) -> {
			return "Works";
		});
		
		get("/rest/restaurants", (req, res) -> {
			res.type("application/json");
			return g.toJson(restaurants.readAllRestaurants());
		});
		
		get("/restaurants/restaurant_info/:id", (req, res) -> {
			try {
				res.type("application/json");
				//System.out.println(g.toJson(restaurants.getRestaurantById(req.params("id"))));
				return g.toJson(restaurants.getRestaurantById(req.params("id")));
			} catch (Exception e) {
				e.printStackTrace();
				return "";
			}
			
		});
		
		get("/restaurants/edit_restaurant/:id", (req, res) -> {
			try {
				res.type("application/json");
				//System.out.println(g.toJson(restaurants.getRestaurantById(req.params("id"))));
				return g.toJson(restaurants.getRestaurantById(req.params("id")));
			} catch (Exception e) {
				e.printStackTrace();
				return "";
			}
			
		});
		
		get("/restaurants/edit_article/:id", (req, res) -> {
			try {
				res.type("application/json");
				return g.toJson(articles.getArticleById(req.params("id")));
			} catch (Exception e) {
				e.printStackTrace();
				return "";
			}
			
		});

		post("rest/restaurants/add", (req, res) -> {
			res.type("application/json");
			Restaurant r = g.fromJson(req.body(), Restaurant.class);
			Location l = g.fromJson(req.body(), Location.class);
			System.out.println(req.body());
			r.setLocation(l);
			restaurants.addRestaurant(r);
			return "Restaurant added sucessfully";
		});
		
		post("rest/comments/add", (req, res) -> {
			res.type("application/json");
			Comment c = g.fromJson(req.body(), Comment.class);
			System.out.println(req.body());
			comments.addComment(c);
			return "Restaurant added sucessfully";
		});
		
		get("/restaurants/comments", (req, res) -> {
			res.type("application/json");
			return g.toJson(comments.readAllComments());
		});
		
		post("rest/restaurants/update", (req, res) -> {
			res.type("application/json");
			Restaurant r = g.fromJson(req.body(), Restaurant.class);
			Location l = g.fromJson(req.body(), Location.class);
			System.out.println(req.body());
			System.out.println(l);
			r.setLocation(l);
			restaurants.updateRestaurant(r);
			return "Restaurant updated sucessfully";
		});
		
		post("rest/comments/update", (req, res) -> {
			res.type("application/json");
			Comment c = g.fromJson(req.body(), Comment.class);
			System.out.println(req.body());
			comments.updateComment(c);
			return "Restaurant updated sucessfully";
		});
		
		post("/rest/articles/update", (req, res) -> {
			res.type("application/json");
			Article a = g.fromJson(req.body(), Article.class);
			articles.updateArticle(a);
			return "Article updated sucessfully";
		});
		
		
		
		post("/rest/restaurants/updateArticle", (req, res) -> {
			res.type("application/json");
			Article a = g.fromJson(req.body(), Article.class);
			articles.updateArticle(a);
			return "Article updated sucessfully";
		});
		
		
		delete("restaurants/deleteRestaurant/:id", (req, res) -> {
			res.type("application/json");
			try {
				restaurants.deleteRestaurant(req.params("id"));
				return true;
			} catch (Exception e) {
				e.printStackTrace();
				return false;
			}
		});
		
		post("rest/restaurants/addArticle", (req, res) -> {
			res.type("application/json");
			Article a = g.fromJson(req.body(), Article.class);
			System.out.println(req.body());
			System.out.println("artikal dodat");
			articles.addArticle(a);
			return "Article added sucessfully";
		});
		
		delete("restaurants/deleteArticle/:id", (req, res) -> {
			res.type("application/json");
			try {
				articles.deleteArticle(req.params("id"));
				return true;
			} catch (Exception e) {
				e.printStackTrace();
				return false;
			}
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
						
			boolean isAvailable1 = customersController.checkIsUsernameAvailable(username);	
			boolean isAvailable2 = managersController.checkIsUsernameAvailable(username);			
			boolean isAvailable3 = deliverersController.checkIsUsernameAvailable(username);
			boolean isAvailable4 = administratorsController.checkIsUsernameAvailable(username);
	

			if(!isAvailable1 || !isAvailable2 || !isAvailable3 || !isAvailable4) {
				isAvailable = false;
			}
	
			System.out.println(isAvailable);
			return isAvailable;
		});
		
		get("/articles/checkName", (req, res) -> {
			
			String name = req.queryParams("name");
			String restaurantId = req.queryParams("restaurantId");
			boolean isAvailable = true;
			
			Restaurant r = restaurants.getRestaurantById(restaurantId);
			for(Article a : r.getArticles()) {
				
				if(a.getName().equals(name)) {
					System.out.println(a.getName());
					System.out.println(name);
					isAvailable = false;
					break;
				}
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
		
		get("/findOrdersOfUser", (req, res) -> {

			String username = req.queryParams("username");
			String role = req.queryParams("role");
			User user = new User();
			Manager manager = new Manager();
			List<Order> ordersForFront = new ArrayList<Order>();
			
			System.out.println("ROLE: " + role);
			
			if(role.equals("customer")) {
				user = customersController.findCustomer(username);
				//vratiti ordere kupca
				ordersController.ordersOfCustomer(Integer.toString(user.getUserId()));
				
			}

			else if (role.equals("manager")) {
				System.out.println("Usao sam u findManager...");
				manager = managersController.findManager(username);				
				//vratiti ordere menadzera
				ordersController.ordersOfManagers(Integer.toString(manager.restaurantId));
			}
			else if (role.equals("deliverer")) {
				System.out.println("Usao sam u findDeliverer...");
				//user = deliverersController.findDeliverer(username);
				//vratiti ordere dostavljaca
				ordersController.ordersOfDeliverer(username);
			}
			
			//System.out.println("Nasao: " + user.getFirstName() + " " + user.getLastName());
			return g.toJson(ordersForFront);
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
		
		get("/viewUsers/getcustomers", (req, res) -> {
			res.type("application/json");
			return g.toJson(customersController.readAllCustomers());
		});
		
	
		get("/viewUsers/getmanagers", (req, res) -> {
			res.type("application/json");
			return g.toJson(managersController.readAllManagers());
		});
		
		get("/viewUsers/getdeliverers", (req, res) -> {
			res.type("application/json");
			return g.toJson(deliverersController.readAllDeliverers());
		});
		
		post("/createOrder", (req, res)-> {
			
			String strReq = req.body();
			Gson gsonReg = new GsonBuilder().create();
			Order order = gsonReg.fromJson(strReq, Order.class);
			
			ordersController.addOrder(order);
			
						
			return true;
			
		});
		
				
		get("/ordersCustomers/getOrders", (req, res) -> {
			res.type("application/json");
			return g.toJson(ordersController.readAllOrders());
		});
		
		get("/ordersManagers/getOrders", (req, res) -> {
			res.type("application/json");
			return g.toJson(ordersController.readAllOrders());
		});
	
		
		get("/ordersCustomers/getRestaurant", (req, res) -> {// ID restorana vraca null?
			//System.out.println(req.queryParams("restaurantId"));
			res.type("application/json");
			return g.toJson(restaurants.findRestaurant(3));
		});
		
		get("/ordersManager/getCurrentManager/username", (req, res) -> {
			res.type("application/json");
			return g.toJson(ordersController.readAllOrders());
		});
		
		
		get("/rest/users/managers", (req, res) -> {
			res.type("application/json");
			return g.toJson(managersController.getFreeManagers());
		});
	
	}
}
