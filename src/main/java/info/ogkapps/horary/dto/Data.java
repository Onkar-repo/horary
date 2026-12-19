package info.ogkapps.horary.dto;

import java.time.Instant;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Data(Integer number, Instant at, Division division, @JsonProperty("ruling_planets") Object ruling_planets,
		@JsonProperty("sub_sub_lord") String subSubLord, @JsonProperty("question_groups") List<Object> questionGroups) {

}
