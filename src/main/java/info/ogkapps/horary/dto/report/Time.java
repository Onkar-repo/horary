package info.ogkapps.horary.dto.report;

import java.time.Instant;

public record Time(String name, String sequence, Instant start, Instant end) {

}
