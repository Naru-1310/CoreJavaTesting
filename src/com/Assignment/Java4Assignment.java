package com.Assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Java4Assignment {

	public static void main(String[] args) {
		
		String info = "COUNTRY=INDIA,STATE=UP,CITY=VARANASI@COUNTRY=INDIA,STATE=UP,CITY=KANPUR@COUNTRY=INDIA,"
				+ "STATE=UP,CITY=GORAKHPUR@COUNTRY=INDIA,STATE=MP"
				+ ",CITY=BHOPAL@COUNTRY=INDIA,STATE=MP,CITY=INDORE@COUNTRY=INDIA,STATE=MP, CITY=UJJAIN"
				+ "@COUNTRY=INDIA,STATE=MAHARASHTRA,CITY=MUMBAI@COUNTRY=INDIA,STATE=MAHARASHTRA,CITY=PUNE"
				+ "@COUNTRY=INDIA,STATE=MAHARASHTRA,CITY=NAGPUR"
				+ "@COUNTRY=INDIA,STATE=UP,CITY=KANPUR";

		Map<String, Map<String, List<String>>> countries = new HashMap<>();
		
		String[] records = info.split("@");
		
		for(String record : records){
		    String[] parts = record.split(",");
		    
		    String country = parts[0].split("=")[1];
		    String state   = parts[1].split("=")[1];
		    String city    = parts[2].split("=")[1];
		    
		    // Now insert into nested structure
		    
		    countries.putIfAbsent(country, new HashMap<>());
		    Map<String, List<String>> states = countries.get(country);

		    states.putIfAbsent(state, new ArrayList<>());
		    List<String> cities = states.get(state);

		    if(!cities.contains(city)) { // avoid duplicates like KANPUR repeated
		        cities.add(city);
		    }

		    
		    System.out.println(state);
		    System.out.println(city);
		    
		}

	}

}
