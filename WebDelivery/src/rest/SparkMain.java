package rest;

import static spark.Spark.get;
import static spark.Spark.port;
import static spark.Spark.post;
import static spark.Spark.staticFiles;
import java.io.File;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import beans.Customer;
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
	}
}
