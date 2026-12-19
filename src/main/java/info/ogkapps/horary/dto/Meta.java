package info.ogkapps.horary.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Meta(@JsonProperty("request_id") String requestId, @JsonProperty("api_version") String apiVersion,
		@JsonProperty("engine_version") String engineVersion, String mode,
		@JsonProperty("credits_charged") Integer creditsCharged, String lang, @JsonProperty("text_lang") String textLang) {
}
