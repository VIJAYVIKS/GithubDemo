package assignment;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class RedbusTakesScreenShot {
public static void main(String[] args) throws IOException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("https://www.redbus.in/?gad_source=1&gad_campaignid=21766324448&gclid=CjwKCAiAlfvIBhA6EiwAcErpyfkhj3Vk0I_ZGXIIsIdzOJ-KG1VGoFz2J2tSFVmj2nFZE--p-zVuhhoCtnsQAvD_BwE");
	boolean result = driver.findElement(By.xpath("//h1[@data-autoid='headerText']")).isDisplayed();
	System.out.println(result);
	
	driver.findElement(By.xpath("//span[text()='Train tickets']")).click();
	
	TakesScreenshot ts=(TakesScreenshot)driver;
	File temp = ts.getScreenshotAs(OutputType.FILE);
	File dest=new File("./screenshots/ts.png");
	FileHandler.copy(temp, dest);
	
}
}
