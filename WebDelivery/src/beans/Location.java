package beans;

public class Location {

	public Location(String address, String city, String postalCode, String country, String latitude, String longitude) {
		super();
		this.latitude = latitude;
		this.longitude = longitude;
		this.address = address;
		this.city = city;
		this.postalCode = postalCode;
		this.country = country;
	}
	
	public Location(){
		
	}
	
	private String latitude; // geo sirina
	private String longitude; // geo duzina
	private String address; // format <ulica i broj, mesto/grad, poštanski broj> srediti posle
	private String city;
	private String postalCode;
	
	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getPostalCode() {
		return postalCode;
	}

	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	private String country;
	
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
        return String.format(address + " " + city + " " + postalCode + " " + country + latitude + " " + longitude);
    }
	
}
