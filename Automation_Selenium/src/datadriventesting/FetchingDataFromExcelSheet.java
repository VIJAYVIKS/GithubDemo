package datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Date;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchingDataFromExcelSheet {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis=new FileInputStream("./testdata/testscriptdata.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		
		String url = wb.getSheet("sheet1").getRow(1).getCell(0).getStringCellValue();
		System.out.println(url);
		String Email = wb.getSheet("sheet1").getRow(1).getCell(1).getStringCellValue();
		System.out.println(Email);
		String Password = wb.getSheet("sheet1").getRow(1).getCell(2).getStringCellValue();
		System.out.println(Password);
		double price = wb.getSheet("sheet1").getRow(1).getCell(3).getNumericCellValue();
		System.out.println(price);
		boolean status = wb.getSheet("sheet1").getRow(1).getCell(4).getBooleanCellValue();
		System.out.println(status);
		Date date = wb.getSheet("sheet1").getRow(1).getCell(5).getDateCellValue();
		System.out.println(date);
	}

}
