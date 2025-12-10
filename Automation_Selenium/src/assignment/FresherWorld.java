package assignment;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FresherWorld {
public static void main(String[] args) throws IOException {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	driver.get("https://www.freshersworld.com/user/register");
	
	FileInputStream fis=new FileInputStream("./testdata/commondata1.properties");
	Properties pro=new Properties();
	pro.load(fis);
	
	String name = pro.getProperty("name");
	System.out.println(name);
	String email = pro.getProperty("email");
	System.out.println(email);
	
	FileInputStream fis1=new FileInputStream("./testdata/TSD.xlsx");
	Workbook wb=WorkbookFactory.create(fis1);
	
	String Url = wb.getSheet("sheet1").getRow(1).getCell(0).getStringCellValue();
	System.out.println(Url);
	double Mobile = wb.getSheet("sheet1").getRow(1).getCell(1).getNumericCellValue();
	System.out.println(Mobile);
	Date DOB = wb.getSheet("sheet1").getRow(1).getCell(2).getDateCellValue();
	System.out.println(DOB);
	
	
}
}
