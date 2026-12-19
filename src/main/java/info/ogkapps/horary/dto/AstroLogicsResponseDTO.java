package info.ogkapps.horary.dto;

import java.util.List;

/*
 * Request format will be HTTP GET with below parameters - 
 * 
 * number=(integer value)
 * datetime=(ISO-8601 UTC format value)
 * lat=(double value)
 * lon=(double value)
 */

public record AstroLogicsResponseDTO(Data data, Meta meta, List<String> warnings) {
}
