package com.shopperstack.generic.utility;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileUtility {

	public String getData(String sheet, int row , int cell) throws Throwable {
		
		FileInputStream fis = new FileInputStream("./src/test/resources/Adress.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheet).getRow(row).getCell(cell).toString();
		return data;
	}
	
	public int getRowCount(String sheet) throws Throwable {
		
		FileInputStream fis = new FileInputStream("./src/test/resources/Adress.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int rowCount = wb.getSheet(sheet).getLastRowNum();
		return rowCount;
	}
	
	public void writeDataBacktoExcel(String Sheet,int row,int cell,String data) throws Throwable {
		
		FileInputStream fis = new FileInputStream("./src/test/resources/Adress.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Cell cl = wb.getSheet(Sheet).getRow(row).createCell(cell,CellType.STRING);
		cl.setCellValue(data);
		FileOutputStream fos = new FileOutputStream("./src/test/resources/Adress.xlsx");
		wb.write(fos);
		fos.close();
		fis.close();
		wb.close();
	}
}
