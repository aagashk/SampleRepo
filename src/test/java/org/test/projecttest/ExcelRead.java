package org.test.projecttest;


import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class ExcelRead {

	public static void main(String[] args) throws IOException {
		
		String property = System.getProperty("user.dir");
		System.out.println(property);

		File f = new File(property + "\\src\\test\\resources\\Samplefile.xlsx");
		FileInputStream input = new FileInputStream(f);
		XSSFWorkbook book = new XSSFWorkbook(input);
		XSSFSheet sheet = book.getSheet("Sheet1");
		XSSFRow row = sheet.getRow(3);
		XSSFCell cellname = row.getCell(3);
		
		int physicalNumberofCells = row.getPhysicalNumberOfCells();
		System.out.println(physicalNumberofCells);
		//Get all values from excel 
		for(int i=0; i<sheet.getPhysicalNumberOfRows();i++) {
			XSSFRow row2 = sheet.getRow(i);
			for(int j=0;j<4; j++) {
				System.out.println(row2.getCell(j));
			}
			System.out.println(" ");
		}
		System.out.println(cellname);
		
		//Data Format in EXCEL 
		
		int celltype = cellname.getCellType();
		
		if(celltype==1)
		{
			String stringvalue = cellname.getStringCellValue();
			System.out.println(stringvalue);
		}
		else {
			if(DateUtil.isCellDateFormatted(cellname)) {
		
			Date date = cellname.getDateCellValue();
			SimpleDateFormat simpledateformat = new SimpleDateFormat("dd-MM-yyyy");
			String dateformat = simpledateformat.format(date);
			System.out.println(dateformat);
		}
		else {
			double numeric = cellname.getNumericCellValue();
			long num = (long) numeric ; 
			String longvalue = String.valueOf(num);
			System.out.println(longvalue);
			
		}

	}

	}}
