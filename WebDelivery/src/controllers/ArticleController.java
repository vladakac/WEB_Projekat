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

import beans.Article;
import beans.Restaurant;

public class ArticleController {

	public static RestaurantController restaurants = new RestaurantController();
	
	public void addArticle(Article article) throws JsonIOException, IOException, ParseException {

		List<Article> allArticles = readAllArticles();
		Article articleToWrite = new Article(allArticles.size() + 1, article.getName(), article.getPrice(),
				article.getType(), article.getRestaurantId(), article.getQuantity(), article.getDescription(), article.getImageId());
		allArticles.add(articleToWrite);
		
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		FileWriter writer = new FileWriter("data/articles.json");
		gson.toJson(allArticles, writer);
		System.out.println(articleToWrite);
		writer.flush();
		writer.close();
		
		Restaurant r = restaurants.getRestaurantById(articleToWrite.getRestaurantId());
		if(r.getArticles() == null) {
			ArrayList<Article> newArticleList = new ArrayList<Article>();
			newArticleList.add(articleToWrite);
			r.setArticles(newArticleList);
		} else {
			r.getArticles().add(articleToWrite);
		}
		restaurants.updateRestaurant(r);
	}

	public void updateArticle(Article novi) throws IOException, JsonSyntaxException, ParseException {

		List<Article> allArticles = readAllArticles();
		Article updatedArticle = new Article();
		for (Article stari : allArticles) {
			if (stari.getArticleId() == novi.getArticleId()) {
				stari.setName(novi.getName());
				stari.setPrice(novi.getPrice());
				stari.setType(novi.getType());
				stari.setQuantity(novi.getQuantity());
				stari.setDescription(novi.getDescription());
				stari.setImageId(novi.getImageId());
				System.out.println("Article updated");
				updatedArticle = stari;
				break;
			}
		}
		
		Restaurant r = restaurants.getRestaurantById(updatedArticle.getRestaurantId());
		
		List<Article> artikliRestorana = new ArrayList<Article>();
		artikliRestorana = r.getArticles();
		for(Article a : artikliRestorana) {
			if(a.getArticleId()==updatedArticle.getArticleId()) {
				a.setName(updatedArticle.getName());
				a.setPrice(updatedArticle.getPrice());
				a.setType(updatedArticle.getType());
				a.setQuantity(updatedArticle.getQuantity());
				a.setDescription(updatedArticle.getDescription());
				a.setImageId(updatedArticle.getImageId());
			}
		}
		restaurants.updateRestaurant(r);
		
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		FileWriter writer = new FileWriter("data/articles.json");
		gson.toJson(allArticles, writer);
		writer.flush();
		writer.close();
		System.out.println("Article updated");
	}

	public List<Article> readAllArticles() throws FileNotFoundException {

		List<Article> articles = new ArrayList<Article>();
		String path = "data/articles.json";
		Type listType = new TypeToken<ArrayList<Article>>() {
		}.getType();
		BufferedReader reader = new BufferedReader(new FileReader(path));
		articles = new Gson().fromJson(reader, listType);

		return articles;
	}

	public void deleteArticle(String id) throws IOException, JsonSyntaxException, ParseException {
		List<Article> allArticles = readAllArticles();
		System.out.println(id);
		for (Article a : allArticles) {
			System.out.println(a.getArticleId());
			if ((Integer.toString(a.getArticleId())).equals(id)) {
				a.setFlagDeleted(true);
				
				Restaurant r = restaurants.getRestaurantById(a.getRestaurantId());
				List<Article> allRestaurantArticles = r.getArticles();
				for (Article aa : allRestaurantArticles) {
					if (aa.getArticleId() == a.getArticleId()) {
						aa.setFlagDeleted(true);
						System.out.println("Article deleted");
						restaurants.updateRestaurant(r);
						break;
					}
				}
				break;
			}
		}
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		FileWriter writer = new FileWriter("data/articles.json");
		gson.toJson(allArticles, writer);
		writer.flush();
		writer.close();
	}

	public Article getArticleById(String id) throws JsonSyntaxException, IOException {

		Article article = new Article();
		ArrayList<Article> articles = (ArrayList<Article>) readAllArticles();
		if (articles.size() != 0) {
			for (Article a : articles) {
				if (Integer.toString(a.getArticleId()).equals(id)) {
					article = a;
					break;
				}
			}
		}
		return article;
	}

}
