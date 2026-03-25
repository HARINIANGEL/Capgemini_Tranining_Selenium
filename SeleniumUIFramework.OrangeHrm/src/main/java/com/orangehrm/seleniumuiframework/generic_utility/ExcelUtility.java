package com.orangehrm.seleniumuiframework.generic_utility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

	Workbook wb;
	Sheet sheet;

	// load Excel File
	public void loadExcelFile(String filepath, String sheetName) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream(filepath);
		wb = WorkbookFactory.create(fis);
		sheet = wb.getSheet(sheetName);
	}

	public String getDataFromSingleCell(int rowNo, int cellNo) {

	    Cell cell = sheet.getRow(rowNo).getCell(cellNo);

	    if (cell.getCellType() == CellType.STRING) {
	        return cell.getStringCellValue();
	    } 
	    else if (cell.getCellType() == CellType.NUMERIC) {

	        double val = cell.getNumericCellValue();

	        // Convert to int (remove .0)
	        return String.valueOf((int) val);
	    }

	    return "";
	}

//		FileInputStream fis=new FileInputStream(filepath);
//	    wb=WorkbookFactory.create(fis);
//		String data=wb.getSheet(sheetName).getRow(rowNo).getCell(cellNo).getStringCellValue();
//		wb.close();
//		return data;

	// Write data
	public void writedataInThecell(String filepath, int rowNo, int cellNo, String data)
			throws EncryptedDocumentException, IOException {

		Row row = sheet.getRow(rowNo);
		if (row == null) {
			row = sheet.createRow(rowNo);
		}
		Cell cell = row.getCell(cellNo);
		if (cell == null) {
			cell = row.createCell(cellNo);
		}
		cell.setCellValue(data);
		FileOutputStream fos = new FileOutputStream(filepath);
		wb.write(fos);
		fos.close();
	}

	// Get entire data Using DataProvider
	public Object[][] getDataFromTheExcelSheet() throws EncryptedDocumentException, IOException {
		int rowNo = sheet.getLastRowNum();
		int columNo = sheet.getRow(0).getLastCellNum();

		Object[][] data = new Object[rowNo][columNo];
		for (int i = 1; i <= rowNo; i++) {
			for (int j = 0; j < columNo; j++) {
				data[i - 1][j] = getDataFromSingleCell(i, j);
			}
		}
		return data;

	}

}
