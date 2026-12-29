package info.ogkapps.horary.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import info.ogkapps.horary.dto.FreeAstroResponseDTO;
import info.ogkapps.horary.dto.Houses;
import info.ogkapps.horary.dto.Planets;
import info.ogkapps.horary.dto.report.Planet;
import info.ogkapps.horary.dto.report.Report;
import info.ogkapps.horary.dto.report.Time;
import info.ogkapps.horary.utility.Helper;

@Service
public class ReportService {

	public Report getReport(List<FreeAstroResponseDTO> both) {

		List<Planet> fplist = new ArrayList<>();
		List<Time> ftlist = new ArrayList<>();
		Map<Integer, String> houseSub = new HashMap<>(12);
		int i=1;
		for (Houses house : both.get(1).houses()) {
			houseSub.put(i++, Helper.subFromHouseDegrees(house.degreeCusp()));
		}
		
		
		

		for (Planets p : both.get(0).planets()) {

			fplist.add(
					new Planet(p.name(), Helper.starOrHashOrBlank(both.get(0).planets(), p.name(), p.nakshatraLord()),
							p.isRetrograde(), Helper.listOfSubs(houseSub, p.name()) , null, null, null, null, null, null));

		}

		ftlist.add(new Time("Dasha", "Current", null, null));

		return new Report(null, null, null, null, null, null, null, null, null, null, null,
				"Sub From Houses Test:" + Helper.subFromHouseDegrees(83.3333));
	}
}
