package beans;

import java.io.Serializable;
import java.util.Random;

public class Image implements Serializable {

	private static final long serialVersionUID = 4668607003068597065L;
	
	private int imageId;
	private String image64;
	
	public Image(int imageId, String image64) {
		super();
		Random rand = new Random();
		imageId = rand.nextInt();
		System.out.println(imageId);
		this.image64 = image64;
	}
	
	public Image() {
		
	}
	
	public int getImageId() {
		return imageId;
	}
	public void setImageId(int imageId) {
		this.imageId = imageId;
	}
	public String getImage64() {
		return image64;
	}
	
	public void setImage64(String image64) {
		this.image64 = image64;
	}
	
	@Override
	public String toString() {
		return String.format("ID: " + imageId + " Beans: " + image64);
	}
}
