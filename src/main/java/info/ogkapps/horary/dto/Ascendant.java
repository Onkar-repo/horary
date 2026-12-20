package info.ogkapps.horary.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Ascendant(Double degree, String sign, @JsonProperty("sign_id") Integer signId ) {

}
