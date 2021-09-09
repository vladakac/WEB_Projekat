package controllers;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.StringTokenizer;

import beans.Location;
import beans.Restaurant;

public class LocationController {
	
//	private static RestaurantController restaurants = new RestaurantController();
//	private HashMap<String, Location> locations = new HashMap<String, Location>();
//	private ArrayList<Location> locationList = new ArrayList<Location>();
//	
//	public LocationController() {
//		this(".");
//	}
//	
//	public LocationController(String path) {
//		BufferedReader in = null;
//		try {
//			File file = new File(path + "/locations.txt");
//			System.out.println(file.getCanonicalPath());
//			in = new BufferedReader(new FileReader(file));
//			readProducts(in);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		finally {
//			if ( in != null ) {
//				try {
//					in.close();
//				}
//				catch (Exception e) { }
//			}
//		}
//	}
//
//	private void readProducts(BufferedReader in) {
//		String line, id = "", address = "", longitude="", latitude = "";
//		StringTokenizer st;
//		try {
//			while ((line = in.readLine()) != null) {
//				line = line.trim();
//				if (line.equals("") || line.indexOf('#') == 0)
//					continue;
//				st = new StringTokenizer(line, ";");
//				while (st.hasMoreTokens()) {
//					id = st.nextToken().trim();
//					address = st.nextToken().trim();
//					longitude = st.nextToken().trim();
//					latitude = st.nextToken().trim();
//				}
//				//Location location = new Location(Integer.parseInt(id), address, Double.parseDouble(latitude), Double.parseDouble(longitude));
//				//System.out.println(location.getLocationId() + ";" + location.getAddress() + ";" + location.getLatitude() + ";" + location.getLongitude());
//				//locations.put(id, location);
//				//locationList.add(location);
//			}
//		} catch (Exception ex) {
//			ex.printStackTrace();
//		}
//	}
//
//	/** Vraca kolekciju proizvoda. */
//	public Collection<Location> values() {
//		System.out.println(locations.values());
//		return locations.values();
//	}
//
//	/** Vraca kolekciju proizvoda. */
//	public Collection<Location> getValues() {
//		return locations.values();
//	}
//
//	/** Vraca proizvod na osnovu njegovog id-a. */
//	public Location getLocation(String id) {
//		return locations.get(id);
//	}
//
//	/** Vraca listu proizvoda. */
//	public ArrayList<Location> getLocationList() {
//		System.out.println(locationList);
//		return locationList;
//	}
//	
//	public void addLocation(Location location) {
//		Integer maxId = -1;
//		for (String id : locations.keySet()) {
//			int idNum =Integer.parseInt(id);
//			if (idNum > maxId) {
//				maxId = idNum;
//			}
//		}
//		maxId++;
//		location.setLocationId(maxId);
//		this.locationList.add(location);
//		this.locations.put(Integer.toString(location.getLocationId()), location);
//	}
//	
//	public String getLocationAddress(int id) {
//		String retVal = "No address found";
//		for(Location l: locationList) {
//			if(l.getLocationId()==id)
//				retVal = l.getAddress();
//		}
//		return retVal;
//	}
}
