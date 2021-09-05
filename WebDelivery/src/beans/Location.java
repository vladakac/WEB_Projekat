package beans;

public class Location {

	public Location(int id, String address, double latitude, double longitude) {
		super();
		this.latitude = latitude;
		this.longitude = longitude;
		this.address = address;
		this.locationId = id;
	}
	
	private double latitude; // geo sirina
	private double longitude; // geo duzina
	private String address; // format <ulica i broj, mesto/grad, poštanski broj> srediti posle
	private int locationId;

	public int getLocationId() {
		return locationId;
	}

	public void setLocationId(int locationId) {
		this.locationId = locationId;
	}
	
	public double getLatitude() {
		return latitude;
	}

	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}

	public double getLongitude() {
		return longitude;
	}

	public void setLongitude(double longitude) {
		this.longitude = longitude;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}
	
	
}
