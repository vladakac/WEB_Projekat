package rest;

import static spark.Spark.get;
import static spark.Spark.port;
import static spark.Spark.post;
import static spark.Spark.staticFiles;
import java.io.File;
import com.google.gson.Gson;
import beans.Location;
import beans.Restaurant;
import beans.Customer;

import com.google.gson.GsonBuilder;

import controllers.LocationController;
import controllers.RestaurantController;
import controllers.CustomersController;

import spark.Request;
import spark.Session;

public class SparkMain {

	private static RestaurantController restaurants = new RestaurantController();
	private static LocationController locations = new LocationController();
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
				return g.toJson(restaurants.values());
		});

		get("/rest/restaurants", (req, res) -> {
			res.type("application/json");
			return g.toJson(locations.values());
		});

		post("rest/restaurants/add", (req, res) -> {
			res.type("application/json");
			Restaurant r = g.fromJson(req.body(), Restaurant.class);
			Location l = g.fromJson(req.body(), Location.class);
			locations.addLocation(l);
			restaurants.addRestaurant(r);
			r.setLocation(l.getLocationId());
			System.out.println(locations.getLocationAddress(r.getLocation()));
			return "Restaurant added sucessfully";

		post("/register", (req, res)-> {
			String strReq = req.body();
			Gson gsonReg = new GsonBuilder().create();

			Customer customer = gsonReg.fromJson(strReq, Customer.class);
			customersController.addCustomer(customer);

			return true;

		});
	}
}
