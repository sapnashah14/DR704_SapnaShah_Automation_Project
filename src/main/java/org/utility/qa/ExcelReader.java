package org.utility.qa;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelReader {

	public Workbook book;
	public Sheet sheet;

	public static Object[][] getTestData(String particularSheet) throws EncryptedDocumentException, IOException {

		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "/src/test/resources/testdata/TestData.xlsx");
		Workbook book = WorkbookFactory.create(fis);
		Sheet sheet = book.getSheet(particularSheet);

		int noOfRow = sheet.getLastRowNum();
		int noOfColumn = sheet.getRow(0).getLastCellNum();

		Object[][] obj = new Object[noOfRow][noOfColumn];

		for (int i = 0; i < noOfRow; i++) {
			for (int j = 0; j < noOfColumn; j++) {

				obj[i][j] = sheet.getRow(i + 1).getCell(j).toString();
			}
		}
		
		book.close();
		fis.close();
		return obj;
	}

}
