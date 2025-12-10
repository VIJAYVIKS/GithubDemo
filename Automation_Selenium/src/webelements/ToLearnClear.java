package webelements;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnClear {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("https://demo.vtiger.com/vtigercrm/");
	WebElement username = driver.findElement(By.xpath("//input[@type='text']"));
	username.clear();
	username.sendKeys("Vijay");
	
	WebElement password = driver.findElement(By.xpath("//input[@type='password']"));
	password.clear();
	password.sendKeys("Vj",Keys.ENTER);
}
}
