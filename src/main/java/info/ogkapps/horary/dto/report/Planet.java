package info.ogkapps.horary.dto.report;

import java.util.List;

public record Planet(String name, String starhash, Boolean retrograde, List<Integer> subof, List<Integer> self,
		List<Integer> star, List<Integer> sub, List<String> conjunction, List<String> aspect, List<String> represents) {

}
