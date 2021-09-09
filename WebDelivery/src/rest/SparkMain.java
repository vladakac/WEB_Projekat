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
import beans.Location;
import beans.Restaurant;
import beans.User;
import beans.Article;
import beans.Customer;

import com.google.gson.GsonBuilder;

import controllers.LocationController;
import controllers.RestaurantController;
import controllers.ArticleController;
import controllers.CustomersController;

import spark.Request;
import spark.Session;

public class SparkMain {

	private static RestaurantController restaurants = new RestaurantController();
	private static LocationController locations = new LocationController();
	private static ArticleController articles = new ArticleController();
	private static Gson g = new Gson();
	private static CustomersController customersController = new CustomersController();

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

		post("rest/restaurants/add", (req, res) -> {
			res.type("application/json");
			Restaurant r = g.fromJson(req.body(), Restaurant.class);
			Location l = g.fromJson(req.body(), Location.class);
			System.out.println(req.body());
			System.out.println(l.toString());
			r.setLocation(l);
			//System.out.println(r);
			restaurants.addRestaurant(r);
			return "Restaurant added sucessfully";
		});
		
		post("rest/restaurants/update", (req, res) -> {
			res.type("application/json");
			Restaurant r = g.fromJson(req.body(), Restaurant.class);
			Location l = g.fromJson(req.body(), Location.class);
			r.setLocation(l);
			System.out.println(r);
			//System.out.println(l.toString());
			restaurants.updateRestaurant(r);
			return "Restaurant updated sucessfully";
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
			articles.addArticle(a);
			// IMA NORMALAN ID
			
			
			//NEMA VISE
			Restaurant r = restaurants.getRestaurantById(a.getRestaurantId());
			if(r.getArticles() == null) {
				ArrayList<Article> newArticleList = new ArrayList<Article>();
				newArticleList.add(a);
				r.setArticles(newArticleList);
			} else {
				r.getArticles().add(a);
				System.out.println(a);
			}
			restaurants.updateRestaurant(r);
			return "Article added sucessfully";
		});
		
		delete("restaurants/deleteArticle/:id", (req, res) -> {
			res.type("application/json");
			try {
				articles.deleteArticle(req.params("id"));
				System.out.println(req.params("id"));
				return true;
			} catch (Exception e) {
				e.printStackTrace();
				return false;
			}
		});
		
		post("/register", (req, res)-> {
			String strReq = req.body();
			Gson gsonReg = new GsonBuilder().create();

			Customer customer = gsonReg.fromJson(strReq, Customer.class);
			customersController.addCustomer(customer);

			return true;

		});
	}
}
