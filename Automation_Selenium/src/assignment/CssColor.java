package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssColor {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("https://demo.vtiger.com/vtigercrm/");
	WebElement username = driver.findElement(By.xpath("//input[@id='username']"));
	username.clear();
	username.sendKeys("Selenium");
	
	WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
	password.clear();
	password.sendKeys("test@123",Keys.ENTER);
	
	
	String color = driver.findElement(By.xpath("//span[@id='validationMessage']")).getCssValue("color");
	System.out.println(color);
	
	
}
}
