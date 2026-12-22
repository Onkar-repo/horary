package info.ogkapps.horary.dto.report;

import java.time.Instant;
import java.util.List;

public record Report(Integer id, String name, String question, Integer number, Instant datetime,
		String place, Double lat, Double lon, List<Planet> planet, List<Time> time, String process, String answer) {

}
