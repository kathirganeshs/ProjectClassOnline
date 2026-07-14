package org.demo;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelRead {

	public static String excelRead(String sheetName, int rowNo, int cellNo) throws IOException {
		String value = null;
		File file = new File("C:\\Users\\DELL\\eclipse-workspace\\MavenProjectMay2k26\\Excel\\AdactinTestData.xlsx");
		FileInputStream fin = new FileInputStream(file);
		Workbook workbook = new XSSFWorkbook(fin);
		Sheet sheet = workbook.getSheet(sheetName);
		Row row = sheet.getRow(rowNo);
		Cell cell = row.getCell(cellNo);
		CellType type = cell.getCellType();
		switch (type) {
		case STRING:
			value = cell.getStringCellValue();
			break;
		case NUMERIC:
			if (DateUtil.isCellDateFormatted(cell)) {
				Date date = cell.getDateCellValue();
				SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
				value = sdf.format(date);
			} else {
				DataFormatter formatter = new DataFormatter();
				value = formatter.formatCellValue(cell);
			}
			break;
		default:
			break;
		}
		return value;

	}

}
