package info.ogkapps.horary.service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import info.ogkapps.horary.dto.FreeAstroRequestDTO;
import info.ogkapps.horary.dto.FreeAstroResponseDTO;
import info.ogkapps.horary.model.ZodiacDMS;

@Service
public class TimeGuesserService {

	private static final Logger LOGGER = LoggerFactory.getLogger(TimeGuesserService.class);

	@Autowired
	private AstroLogicsClientService astroLogicsClientService;

	public List<FreeAstroResponseDTO> findChartFromHorary(Double ascendant, Instant dateTime) {

		List<FreeAstroResponseDTO> both = new ArrayList<>(2);
		LocalDateTime utcDateTime = LocalDateTime.ofInstant(dateTime, ZoneOffset.UTC);
		FreeAstroRequestDTO freeAstroRequestDTO = new FreeAstroRequestDTO(utcDateTime.getYear(),
				utcDateTime.getMonthValue(), utcDateTime.getDayOfMonth(), utcDateTime.getHour(),
				utcDateTime.getMinute(), utcDateTime.getSecond(), "Pune", 18.4755, 73.8148, "KP", "placidus", "mean");
		FreeAstroResponseDTO freeAstroResponseDTO = astroLogicsClientService.fetchNatal(freeAstroRequestDTO);
		System.out.println(freeAstroResponseDTO.planets());
		both.add(freeAstroResponseDTO);

		ZodiacDMS horaryAscendant = new ZodiacDMS("Horary", ascendant);
		ZodiacDMS natalAscendant = new ZodiacDMS("Natal", freeAstroResponseDTO.ascendant().degree());

		int HORARY_ASC_IN_FULL_SECONDS = horaryAscendant.getFullSeconds(),
				NATAL_ASC_IN_FULL_SECONDS = natalAscendant.getFullSeconds();
		int DIFFERENCE = HORARY_ASC_IN_FULL_SECONDS - NATAL_ASC_IN_FULL_SECONDS;
		int MOVE_NATAL_TIME_BY_SECONDS;
		LOGGER.info(horaryAscendant.toString());
		LOGGER.info(natalAscendant.toString());
		//int i = 1;
		do {

			try {
				Thread.sleep(750l);
			} catch (Exception e) {
				System.out.println(e.getMessage());
			}

			freeAstroRequestDTO = new FreeAstroRequestDTO(utcDateTime.getYear(), utcDateTime.getMonthValue(),
					utcDateTime.getDayOfMonth(), utcDateTime.getHour(), utcDateTime.getMinute(),
					utcDateTime.getSecond(), "Pune", 18.4755, 73.8148, "KP", "placidus", "mean");
			freeAstroResponseDTO = astroLogicsClientService.fetchNatal(freeAstroRequestDTO);
			// LOGGER.info("FreeAstroAPI responded successfully");
			// LOGGER.info("Natal ascendent:" + freeAstroResponseDTO.ascendant().degree());
			natalAscendant = new ZodiacDMS("Natal", freeAstroResponseDTO.ascendant().degree());
			NATAL_ASC_IN_FULL_SECONDS = natalAscendant.getFullSeconds();

			// LOGGER.info("Iteration : " + (i++));
			// LOGGER.info("HORARY_ASC_IN_FULL_SECONDS : " + HORARY_ASC_IN_FULL_SECONDS);
			// LOGGER.info("NATAL_ASC_IN_FULL_SECONDS : " + NATAL_ASC_IN_FULL_SECONDS);
			DIFFERENCE = HORARY_ASC_IN_FULL_SECONDS - NATAL_ASC_IN_FULL_SECONDS;
			// LOGGER.info("DIFFERENCE : " + DIFFERENCE);
			// LOGGER.info("Ascendant speed : 15 arc seconds in 1 seconds");
			// LOGGER.info("15 arc seconds : 1 second");
			// LOGGER.info(DIFFERENCE + " arc seconds : ?");
			MOVE_NATAL_TIME_BY_SECONDS = DIFFERENCE / 15;
			// LOGGER.info("MOVE_NATAL_TIME_BY_SECONDS : " + MOVE_NATAL_TIME_BY_SECONDS);
			utcDateTime = utcDateTime.plusSeconds(MOVE_NATAL_TIME_BY_SECONDS);
			// LOGGER.info("New Natal Time : " + utcDateTime.toString());
			// LOGGER.info(horaryAscendant.toString());
			// LOGGER.info(natalAscendant.toString());
		} while (Math.abs(DIFFERENCE) >= 0);
		LOGGER.info(natalAscendant.toString());
		System.out.println(utcDateTime.toString());
		System.out.println(freeAstroResponseDTO.houses());
		both.add(freeAstroResponseDTO);

		return both;
	}
}
