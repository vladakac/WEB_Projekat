package beans;

public class Location {

	public Location(String address, String latitude, String longitude) {
		super();
		this.latitude = latitude;
		this.longitude = longitude;
		this.address = address;
	}
	
	public Location(){
		
	}
	
	private String latitude; // geo sirina
	private String longitude; // geo duzina
	private String address; // format <ulica i broj, mesto/grad, poštanski broj> srediti posle

//	public int getLocationId() {
//		return locationId;
//	}
//
//	public void setLocationId(int locationId) {
//		this.locationId = locationId;
//	}
	
	public String getLatitude() {
		return latitude;
	}

	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	public String getLongitude() {
		return longitude;
	}

	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}
	@Override
    public String toString() {
        return String.format(address + " " + latitude + " " + longitude);
    }
	
}
