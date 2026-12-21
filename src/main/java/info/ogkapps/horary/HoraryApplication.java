package info.ogkapps.horary;

import java.nio.file.Path;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import info.ogkapps.horary.config.ExcelImporter;
import info.ogkapps.horary.config.ExcelImporter.RowRecord;

@SpringBootApplication
public class HoraryApplication {

	public static void main(String[] args) {
		
		try {
			List<RowRecord> data = ExcelImporter.importSheet(Path.of("kp_1_to_249_sub_lord_chart-v2.xlsx"), 0);
	        data.forEach(System.out::println);	
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		SpringApplication.run(HoraryApplication.class, args);
	}

}
