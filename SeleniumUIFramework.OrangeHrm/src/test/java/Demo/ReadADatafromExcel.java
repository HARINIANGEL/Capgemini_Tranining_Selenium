package Demo;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReadADatafromExcel {
	@Test
	public void test() throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("C:\\OrangeHrm\\VacancyAndData.xlsx");
		Workbook workbook = WorkbookFactory.create(fis);
		Sheet sheet = workbook.getSheet("addvacancy");
		
		for (int i = 1; i <= sheet.getLastRowNum(); i++) {
			String vacancyName = sheet.getRow(i).getCell(1).getStringCellValue();
//		Row row = sheet.getRow(i);                
//		Cell cell = row.getCell(1);
//		String vacancyName = cell.getStringCellValue();
			System.out.println(vacancyName);
//		String Description=row.getCell(2).getStringCellValue();
//		System.out.println(Description);
//		double position=row.getCell(3).getNumericCellValue();
//		System.out.println(position);
		}

		workbook.close();
	}
}
