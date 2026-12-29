package info.ogkapps.horary.config;

import org.apache.poi.ss.usermodel.*;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

@Component
public class ExcelImporter {

	public static List<RowRecord> data; 
	
    public record RowRecord(Integer number, Double start, Double end, String lord) {}

    @PostConstruct
    public void importSheet(){
    	Path excelPath = Path.of("kp_1_to_249_sub_lord_chart-v2.xlsx");
    	int sheetIndex = 0;
    	
    	List<RowRecord> rows = new ArrayList<>();
        DataFormatter formatter = new DataFormatter();

        try (InputStream in = Files.newInputStream(excelPath);
             Workbook workbook = WorkbookFactory.create(in)) {

            Sheet sheet = workbook.getSheetAt(sheetIndex);
            Iterator<Row> rowIterator = sheet.iterator();

            if (!rowIterator.hasNext()) {
                data = rows;
            }
            rowIterator.next(); // Skip header row

            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                if (isRowBlank(row, formatter)) {
                    continue;
                }

                Integer number = Integer.valueOf(formatter.formatCellValue(row.getCell(0)).trim());
                Double start = Double.valueOf(formatter.formatCellValue(row.getCell(1)).trim());
                Double end = Double.valueOf(formatter.formatCellValue(row.getCell(2)).trim());
                String lord = formatter.formatCellValue(row.getCell(3)).trim();

                rows.add(new RowRecord(number, start, end, lord));
            }
        }
        catch (Exception e) {
			System.out.println(e.getMessage());
		}
        data = rows;
    }

    private boolean isRowBlank(Row row, DataFormatter formatter) {
        for (Cell cell : row) {
            if (!formatter.formatCellValue(cell).trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }
}