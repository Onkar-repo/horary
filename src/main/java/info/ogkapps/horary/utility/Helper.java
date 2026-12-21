package info.ogkapps.horary.utility;

public class Helper {
	
	public static int zodiacAddition(int degree, int by) {
		
		int max = 1292400, min = 0;
		degree += by;
		
		if (degree > max) {
			degree-=max;
			return degree;
		}
		if (degree < min) {
			degree+=max;
			return degree;
		}
		return degree;
	}

}
