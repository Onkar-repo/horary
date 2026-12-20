package info.ogkapps.horary.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Houses(String sign, @JsonProperty("sign_id") Integer signId,  @JsonProperty("degree_cusp") Double degreeCusp) {

}
