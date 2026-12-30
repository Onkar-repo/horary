package info.ogkapps.horary.utility;

import java.util.ArrayList;

import java.util.List;
import java.util.Map;

import info.ogkapps.horary.config.ExcelImporter;
import info.ogkapps.horary.config.ExcelImporter.RowRecord;
import info.ogkapps.horary.dto.Houses;
import info.ogkapps.horary.dto.Planets;

public class Helper {

	public static int zodiacAddition(int degree, int by) {

		int max = 1292400, min = 0;
		degree += by;

		if (degree > max) {
			degree -= max;
			return degree;
		}
		if (degree < min) {
			degree += max;
			return degree;
		}
		return degree;
	}

	public static String subFromHouseDegrees(Double degrees) {
		for (RowRecord record : ExcelImporter.data) {
			if (degrees >= record.start() && degrees <= record.end()) {
				return record.lord();
			}
		}
		return null;
	}

	public static String starOrHashOrBlank(List<Planets> plist, String thisPlanet, String starlord) {

		if (thisPlanet.equalsIgnoreCase(starlord)) {
			return "#";
		}

		long l = plist.stream().map((p) -> p.nakshatraLord()).filter((nl) -> nl.equalsIgnoreCase(starlord)).count();
		if (l == 0) {
			return "*";
		}
			return "";
	}
	
	public static List<Integer> listOfSubs(Map<Integer, String> map, String name){
		
		List<Integer> hlist = new ArrayList<>();
		
		for (Map.Entry<Integer, String> entry : map.entrySet()) {
			Integer key = entry.getKey();
			String val = entry.getValue();
			
			if (val.equalsIgnoreCase(name)) {
				hlist.add(key);
			}
		}
		return hlist;
	}
	
	public static List<Integer> planetSelfList(List<Houses> list, Planets p){
		
		List<Integer> selfList = new ArrayList<>(3);
		selfList.add(p.house());

		String tplanetname = p.name();
		
		if (p.name().equalsIgnoreCase("Rahu")) {
			if (p.signId()==1 || p.signId()==8) {
				tplanetname = "Mars";
			}
			else if (p.signId()==2 || p.signId()==7) {
				tplanetname = "Venus";
			}
			else if (p.signId()==3 || p.signId()==6) {
				tplanetname = "Mercury";
			}
			else if (p.signId()==4) {
				tplanetname = "Moon";
			}
			else if (p.signId()==5) {
				tplanetname = "Mars";
			}
		}
		
		
		
		switch(tplanetname) {
		
		case "Ketu":
			
			
			
			
			
			break;
		case "Venus":
			for (Houses house : list) {
				if (house.signId() == 2 || house.signId()==7) 
					selfList.add(house.house());
			}
			break;
		case "Sun":
			for (Houses house : list) {
				if (house.signId() == 5) 
					selfList.add(house.house());
			}
			break;
		case "Moon":
			for (Houses house : list) {
				if (house.signId() == 4) 
					selfList.add(house.house());
			}
			break;
		case "Mars":
			for (Houses house : list) {
				if (house.signId() == 1 || house.signId()==8) 
					selfList.add(house.house());
			}
			break;
		case "Rahu":
			
			break;
		case "Jupiter":
			for (Houses house : list) {
				if (house.signId() == 9 || house.signId()==12) 
					selfList.add(house.house());
			}
			break;
		case "Saturn":
			for (Houses house : list) {
				if (house.signId() == 10 || house.signId()==11) 
					selfList.add(house.house());
			}
			break;
		case "Mercury":
			for (Houses house : list) {
				if (house.signId() == 3 || house.signId()==6) 
					selfList.add(house.house());
			}
			break;
			
		}
		return null;
	}
	
}
