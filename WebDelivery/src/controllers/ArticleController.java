package controllers;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;

import beans.Article;

public class ArticleController {

	public void addArticle(Article article) throws JsonIOException, IOException {

		List<Article> allArticles = readAllArticles();
		int brojac = allArticles.size() + 1;
		System.out.println(brojac);
		Article articleToWrite = new Article(brojac, article.getName(), article.getPrice(),
				article.getType(), article.getRestaurantId(), article.getQuantity(), article.getDescription());
		allArticles.add(articleToWrite);
		

		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		FileWriter writer = new FileWriter("data/articles.json");
		gson.toJson(allArticles, writer);
		System.out.println(articleToWrite);
		writer.flush();
		writer.close();
		System.out.println("Posle ser: " + articleToWrite);
	}

	public void updateArticle(Article novi) throws IOException {

		List<Article> allArticles = readAllArticles();

		for (Article stari : allArticles) {
			if (stari.getRestaurantId() == novi.getRestaurantId()) {
				stari.setName(novi.getName());

				break;
			}
		}

		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		FileWriter writer = new FileWriter("data/articles.json");
		gson.toJson(allArticles, writer);
		writer.flush();
		writer.close();
		System.out.println("Article updated");
		System.out.println(allArticles.toString());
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

	public boolean deleteArticle(String id) throws IOException {

		boolean retVal = false;
		List<Article> allArticles = readAllArticles();
		for (Article a : allArticles) {
			if (Integer.toString(a.getArticleId()).equals(id)) {
				a.setFlagDeleted(true);
				retVal = true;
				System.out.println("Article deleted");
				break;
			}
		}
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		FileWriter writer = new FileWriter("data/articles.json");
		gson.toJson(allArticles, writer);
		writer.flush();
		writer.close();
		return retVal;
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
