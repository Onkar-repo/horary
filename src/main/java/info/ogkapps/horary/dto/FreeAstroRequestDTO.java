package info.ogkapps.horary.dto;

public record FreeAstroRequestDTO(Integer year, Integer month, Integer day, Integer hour, Integer minute, Integer second, String city, Double lat,
		Double lng, String ayanamsha, String house_system, String node_type) {
}
