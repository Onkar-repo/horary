package info.ogkapps.horary.model;

public class ZodiacDMS {

	private String name;
	private int degrees;
	private int minutes;
	private int seconds;
	private double inDegrees;

	public ZodiacDMS() {
		super();
	}

	public ZodiacDMS(String name, int degrees, int minutes, int seconds, double inDegrees) {
		super();
		if (degrees < 0 || minutes < 0 || seconds < 0 || inDegrees < 0) {
			throw new NumberFormatException(
					"ZodiacDMS degrees, minutes, seconds, inDegrees can not be negetive numbers.");
		}
		this.name = name;
		this.degrees = degrees;
		this.minutes = minutes;
		this.seconds = seconds;
		this.inDegrees = inDegrees;
	}

	public ZodiacDMS(String name, double inDegrees) {
		super();
		if (inDegrees < 0) {
			throw new NumberFormatException("ZodiacDMS inDegrees can not be negetive number.");
		}
		this.name = name;
		this.inDegrees = inDegrees;

		double d, m, s;

		d = (int) inDegrees;
		double remainingMinutes = Math.abs(inDegrees - d) * 60;
		m = (int) remainingMinutes;
		s = (remainingMinutes - m) * 60;

		this.degrees = (int) d;
		this.minutes = (int) m;
		this.seconds = (int) s;
	}

	public int getDegrees() {
		return degrees;
	}

	public int getMinutes() {
		return minutes;
	}

	public int getSeconds() {
		return seconds;
	}

	public double getInDegrees() {
		return inDegrees;
	}

	public void setInDegrees(double inDegrees) {
		if (inDegrees < 0) {
			throw new NumberFormatException("ZodiacDMS inDegrees can not be negetive number.");
		}

		this.inDegrees = inDegrees;

		double d, m, s;

		d = (int) inDegrees;
		double remainingMinutes = Math.abs(inDegrees - d) * 60;
		m = (int) remainingMinutes;
		s = (remainingMinutes - m) * 60;

		this.degrees = (int) d;
		this.minutes = (int) m;
		this.seconds = (int) s;

	}

	@Override
	public String toString() {
		return "ZodiacDMS [name=" + name + ", degrees=" + degrees + ", minutes=" + minutes + ", seconds=" + seconds
				+ ", inDegrees=" + inDegrees + "]";
	}

	public int getFullSeconds() {
		return (degrees * 60 + minutes) * 60 + seconds;
	}

	public void setByFullSeconds(int fullSeconds) {

		if (fullSeconds < 0 || fullSeconds >= 1296000) {
			throw new NumberFormatException(
					"ZodiacDMS fullSeconds can not be negetive number or greater than 1296000.");
		}

		int degrees = fullSeconds / 3600;
		int remainingSeconds = fullSeconds % 3600;
		int minutes = remainingSeconds / 60;
		int seconds = remainingSeconds % 60;

		this.degrees = degrees;
		this.minutes = minutes;
		this.seconds = seconds;
		this.inDegrees = fullSeconds / 3600;

	}
}
