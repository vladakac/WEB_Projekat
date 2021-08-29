package rest;

import static spark.Spark.get;
import static spark.Spark.port;
import static spark.Spark.post;
import static spark.Spark.staticFiles;
import java.io.File;
import com.google.gson.Gson;
import spark.Request;
import spark.Session;

public class SparkWebShopMain {

	private static Gson g = new Gson();

	public static void main(String[] args) throws Exception {
		port(8081);
		
		staticFiles.externalLocation(new File("./static").getCanonicalPath()); 
		
		get("/", (req, res) -> {
			return "Works";
		});
	}
}
