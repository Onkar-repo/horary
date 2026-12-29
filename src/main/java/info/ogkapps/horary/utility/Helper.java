package info.ogkapps.horary.utility;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import info.ogkapps.horary.config.ExcelImporter;
import info.ogkapps.horary.config.ExcelImporter.RowRecord;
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
}
