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

import beans.Comment;

public class CommentController {

	public static RestaurantController restaurants = new RestaurantController();
	
	public void addComment(Comment comment) throws JsonIOException, IOException, ParseException {

		List<Comment> allComments = readAllComments();
		Comment commentToWrite = new Comment (allComments.size() + 1, comment.getCustomerId(), comment.getRestaurantId(), comment.getComment(), comment.getGrade(), false);
		allComments.add(commentToWrite);
		
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		FileWriter writer = new FileWriter("data/comments.json");
		gson.toJson(allComments, writer);
		System.out.println(commentToWrite);
		writer.flush();
		writer.close();
	
	}

	public void updateComment(Comment novi) throws IOException, JsonSyntaxException, ParseException {

		List<Comment> allComments = readAllComments();
		for (Comment stari : allComments) {
			if (stari.getCommentId() == novi.getCommentId()) {
				stari.setComment(novi.getComment());
				stari.setGrade(novi.getGrade());
				stari.setApproved(novi.isApproved());
				System.out.println("Comment updated");
				break;
			}
		}
		
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		FileWriter writer = new FileWriter("data/comments.json");
		gson.toJson(allComments, writer);
		writer.flush();
		writer.close();
		System.out.println("Comment updated");
	}

	public List<Comment> readAllComments() throws FileNotFoundException {

		List<Comment> comments = new ArrayList<Comment>();
		String path = "data/comments.json";
		Type listType = new TypeToken<ArrayList<Comment>>() {
		}.getType();
		BufferedReader reader = new BufferedReader(new FileReader(path));
		comments = new Gson().fromJson(reader, listType);

		return comments;
	}

	public void deleteComment(String id) throws IOException {
		List<Comment> allComments = readAllComments();
		for (Comment c : allComments) {
			if (c.getCommentId() == Integer.parseInt(id)) {
				c.setFlagDeleted(true);
				System.out.println("Comment deleted");
				break;
			}
		}
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		FileWriter writer = new FileWriter("data/comments.json");
		gson.toJson(allComments, writer);
		writer.flush();
		writer.close();
	}

	public Comment getCommentById(String id) throws JsonSyntaxException, IOException {

		Comment comment = new Comment();
		ArrayList<Comment> comments = (ArrayList<Comment>) readAllComments();
		if (comments.size() != 0) {
			for (Comment c : comments) {
				if (c.getCommentId() == Integer.parseInt(id)) {
					comment = c;
					break;
				}
			}
		}
		return comment;
	}

}
