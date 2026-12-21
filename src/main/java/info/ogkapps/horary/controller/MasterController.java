package info.ogkapps.horary.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import info.ogkapps.horary.dto.AstroLogicsResponseDTO;
import info.ogkapps.horary.service.AstroLogicsClientService;
import info.ogkapps.horary.service.TimeGuesserService;
import info.ogkapps.horary.service.ValidationService;

@RestController
public class MasterController {

	private final ValidationService validationService;
	private final AstroLogicsClientService astroLogicsClientService;
	private final TimeGuesserService timeGuesserService;
	private static final Logger LOGGER = LoggerFactory.getLogger(MasterController.class);

	public MasterController(ValidationService validationService, AstroLogicsClientService astroLogicsClientService, TimeGuesserService timeGuesserService) {
		super();
		this.validationService = validationService;
		this.astroLogicsClientService = astroLogicsClientService;
		this.timeGuesserService = timeGuesserService;
	}

	@GetMapping("/input")
	public String acceptDetails(@RequestParam("number") int number, @RequestParam("datetime") String dateTime,
			@RequestParam("lat") double lat, @RequestParam("lon") double lon) {
		LOGGER.info(
				"Received data under GET /input with parameters (number={},datetime={},lat={},lon={})",
				number, dateTime, lat, lon);
		
		validationService.checkValidParams(number, dateTime, lat, lon);
		LOGGER.info("Passed input validation checks successfully");

		AstroLogicsResponseDTO astroLogicsResponseDTO = astroLogicsClientService.fetchHorary(number, dateTime, lat, lon);
		LOGGER.info("AstroLogicsAPI responded successfully");
		LOGGER.info("Horary ascendent:"+astroLogicsResponseDTO.data().division().start());
		
		timeGuesserService.findTimeFromHoraryAscendant(83.8889,dateTime);
		
		return "Received";
	}

}
