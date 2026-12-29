package info.ogkapps.horary.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import info.ogkapps.horary.dto.AstroLogicsResponseDTO;
import info.ogkapps.horary.dto.FreeAstroResponseDTO;
import info.ogkapps.horary.dto.report.Input;
import info.ogkapps.horary.dto.report.Report;
import info.ogkapps.horary.service.AstroLogicsClientService;
import info.ogkapps.horary.service.ReportService;
import info.ogkapps.horary.service.TimeGuesserService;
import info.ogkapps.horary.service.ValidationService;

@RestController
public class MasterController {

	private final ValidationService validationService;
	private final AstroLogicsClientService astroLogicsClientService;
	private final TimeGuesserService timeGuesserService;
	private final ReportService reportService;

	private static final Logger LOGGER = LoggerFactory.getLogger(MasterController.class);

	public MasterController(ValidationService validationService, AstroLogicsClientService astroLogicsClientService,
			TimeGuesserService timeGuesserService, ReportService reportService) {
		super();
		this.validationService = validationService;
		this.astroLogicsClientService = astroLogicsClientService;
		this.timeGuesserService = timeGuesserService;
		this.reportService = reportService;
	}

	@PostMapping("/input")
	public Report acceptDetails(@RequestBody Input input) {
		LOGGER.info(input.toString());

		validationService.checkValidInput(input);
		LOGGER.info("Passed input validation checks successfully");

		AstroLogicsResponseDTO astroLogicsResponseDTO = astroLogicsClientService.fetchHorary(input.number(), input.datetime(), input.lat(),
				input.lon());
		LOGGER.info("AstroLogicsAPI responded successfully");
		LOGGER.info("Horary ascendent:" + astroLogicsResponseDTO.data().division().start());

		List<FreeAstroResponseDTO> both = timeGuesserService.findChartFromHorary(astroLogicsResponseDTO.data().division().start(), input.datetime());

		return reportService.getReport(both);
	}
}
