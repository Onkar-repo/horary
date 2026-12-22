package info.ogkapps.horary.dto.report;

import java.time.Instant;

public record Input(String name, String question, Integer number, Instant datetime, String place, Double lat,
		Double lon) {

}
