package com.utility;

import java.io.File;
import java.io.IOException;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelData {
	
	public static void readParticularData() throws InvalidFormatException, IOException {
		try {
		File file = new File("C:\\Users\\PAVITHRA\\Downloads\\DataDriven_IPT.xlsx");
		Workbook book = new XSSFWorkbook(file);
		Sheet sheet = book.getSheet("sheet1");
		Row row = sheet.getRow(2);
		Cell cell = row.getCell(0);
		
		//String data = cell.getStringCellValue();
		//System.out.println(data);
		DataFormatter dataformat = new DataFormatter();
		String data = dataformat.formatCellValue(cell);
		System.out.println(data);
		
	}catch (Exception e) {
		e.printStackTrace();
	}

}
	public static void main(String[] args) throws InvalidFormatException, IOException {
		readParticularData();
	}
}