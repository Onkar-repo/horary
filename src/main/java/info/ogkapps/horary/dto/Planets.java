package info.ogkapps.horary.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Planets(String name, @JsonProperty("absolute_degree") Double absoluteDegree, String sign,
		@JsonProperty("sign_id") Integer signId, @JsonProperty("degree_in_sign") Double degreeInSign, Integer house,
		@JsonProperty("is_retrograde") Boolean isRetrograde, @JsonProperty("nakshatra_lord") String nakshatraLord) {

}
