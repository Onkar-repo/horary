package info.ogkapps.horary.service;

import java.time.Instant;

import java.time.format.DateTimeParseException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;


@Service
public class ValidationService {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(ValidationService.class);

	public void checkValidParams(int number, String dateTime, double lat, double lon) {
		
		if (number < 1 || number > 249) {
			LOGGER.error("Invalid input : number = " + number + " (It should be an integer number in between 1 to 249)");
			throw new RuntimeException("Invalid input : number = " + number + " (It should be an integer number in between 1 to 249)");
		}
		try {
			Instant datetime = Instant.parse(dateTime);
			LOGGER.info(datetime.toString()+" parsed successfully");
		} catch (DateTimeParseException dtpe) {
			LOGGER.error("Unable to parse:" + dateTime + " " + dtpe.getMessage());
			LOGGER.error("Invalid input : datetime = " + dateTime + " (It should be an ISO 8601 date string (e.g. 2026-10-02T06:00:00Z))");
			throw new RuntimeException("Invalid input : datetime = " + dateTime + " (It should be an ISO 8601 date string (e.g. 2026-10-02T06:00:00Z))");
		}
		
		
		if (lat < 0.0 || lat > 90.0) {
			LOGGER.error("Invalid input : lat = " + lat + " (It should be a fractional number in between 1.0 to 90.0)");
			throw new RuntimeException("Invalid input : lat = " + lat + " (It should be a fractional number in between 1.0 to 90.0)");
		}
		if (lon < 0.0 || lon > 180.0) {
			LOGGER.error("Invalid input : lon = " + lon + " (It should be a fractional number in between 1.0 to 180.0)");
			throw new RuntimeException("Invalid input : lon = " + lon + " (It should be a fractional number in between 1.0 to 180.0)");
		}
	}
}
