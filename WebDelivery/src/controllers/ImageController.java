package controllers;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;

import beans.Image;

public class ImageController {

	public static ImageController images = new ImageController();
	public static RestaurantController restaurants = new RestaurantController();

	public void addImage(Image img) throws JsonIOException, IOException, ParseException {

		List<Image> allImages = readAllImages();
		//Image imageToWrite = new Image(img.getImageId(), img.getImage64());
		allImages.add(img);

		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		FileWriter writer = new FileWriter("data/images.json");
		gson.toJson(allImages, writer);
		System.out.println(img);
		writer.flush();
		writer.close();
		
		System.out.println("Slika napravljena.");
	}

	public void updateImage(Image novi) throws IOException {

		List<Image> allImages = readAllImages();

		for (Image stari : allImages) {
			if (stari.getImageId() == novi.getImageId()) {
				stari.setImage64(novi.getImage64());
				break;
			}
		}

		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		FileWriter writer = new FileWriter("data/images.json");
		gson.toJson(allImages, writer);
		writer.flush();
		writer.close();
		System.out.println("Article updated");
	}

	public List<Image> readAllImages() throws FileNotFoundException {

		List<Image> images = new ArrayList<Image>();
		String path = "data/images.json";
		Type listType = new TypeToken<ArrayList<Image>>() {
		}.getType();
		BufferedReader reader = new BufferedReader(new FileReader(path));
		images = new Gson().fromJson(reader, listType);

		return images;
	}

//	public void deleteImage(String id) throws IOException {
//		List<Image> allImages = readAllImages();
//		for (Image i : allImages) {
//			if ((Integer.toString(i.getImageId())).equals(id)) {
//				i.setFlagDeleted(true);
//				System.out.println("Image deleted");
//				break;
//			}
//		}
//		Gson gson = new GsonBuilder().setPrettyPrinting().create();
//		FileWriter writer = new FileWriter("data/images.json");
//		gson.toJson(allImages, writer);
//		writer.flush();
//		writer.close();
//	}

	public Image getImageById(String id) throws JsonSyntaxException, IOException {

		Image image = new Image();
		ArrayList<Image> images = (ArrayList<Image>) readAllImages();
		if (images.size() != 0) {
			for (Image i : images) {
				if (Integer.toString(i.getImageId()).equals(id)) {
					image = i;
					break;
				}
			}
		}
		return image;
	}

}
