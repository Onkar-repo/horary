package info.ogkapps.horary.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import info.ogkapps.horary.dto.report.Input;


@Service
public class ValidationService {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(ValidationService.class);

	public void checkValidInput(Input input) {
		
		if (input.number() < 1 || input.number() > 249) {
			LOGGER.error("Invalid input : number = " + input.number() + " (It should be an integer number in between 1 to 249)");
			throw new RuntimeException("Invalid input : number = " + input.number() + " (It should be an integer number in between 1 to 249)");
		}
		
		
		if (input.lat() < 0.0 || input.lat() > 90.0) {
			LOGGER.error("Invalid input : lat = " + input.lat() + " (It should be a fractional number in between 1.0 to 90.0)");
			throw new RuntimeException("Invalid input : lat = " + input.lat() + " (It should be a fractional number in between 1.0 to 90.0)");
		}
		if (input.lon() < 0.0 || input.lon() > 180.0) {
			LOGGER.error("Invalid input : lon = " + input.lon() + " (It should be a fractional number in between 1.0 to 180.0)");
			throw new RuntimeException("Invalid input : lon = " + input.lon() + " (It should be a fractional number in between 1.0 to 180.0)");
		}
	}
}
