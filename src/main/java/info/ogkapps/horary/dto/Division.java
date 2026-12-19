package info.ogkapps.horary.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Division(Double start, Double end, String sign, @JsonProperty("sign_lord") String signLord,
		String nakshatra, @JsonProperty("star_lord") String starLord, @JsonProperty("sub_lord") String subLord,
		Integer number, Double midpoint) {

}
