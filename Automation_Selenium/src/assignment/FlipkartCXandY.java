package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartCXandY {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("https://www.flipkart.com/");
	String text = driver.findElement(By.xpath("//input[@type='text']")).getAttribute("placeholder");
	System.out.println(text);
	
	driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Mobiles",Keys.ENTER);
	String color = driver.findElement(By.xpath("//a[text()='Login']")).getCssValue("color");
	System.out.println(color);
	Rectangle rect = driver.findElement(By.xpath("//a[text()='Login']")).getRect();
	System.out.println(rect.getHeight());
	System.out.println(rect.getWidth());
	System.out.println(rect.getX());
	System.out.println(rect.getY());
}
}
