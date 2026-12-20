package info.ogkapps.horary.dto;

import java.util.List;

public record FreeAstroResponseDTO(Ascendant ascendant, List<Planets> planets, List<Houses> houses) {

}
